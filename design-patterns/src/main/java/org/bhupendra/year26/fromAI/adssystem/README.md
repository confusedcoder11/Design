# Ads System for a Website — HLD & LLD

## 60-Minute Interview: HLD Discussion

### 1. Requirements Clarification (5–7 min)

**Core question:** *Design an ads system for a website.*

**Clarify:**

- **Actors:** Advertisers (create campaigns/ads), Publishers (website owners), End users (see ads).
- **Scope:** Ad creation, campaign management, ad serving (which ad to show), billing (CPM/CPC), reporting (impressions/clicks).
- **Scale:** Single website vs multi-tenant; QPS for ad requests; budget (in-memory vs DB).
- **Billing:** CPM (cost per 1000 impressions), CPC (cost per click), or both.
- **Targeting:** None / simple (slot, device) / advanced (demographics, geography) — decide for interview.

**Assumptions (if not specified):**

- Single publisher (one website).
- CPM-based billing.
- In-memory storage; no DB.
- No real-time targeting (e.g. no user segments); slot-based only.

---

### 2. High-Level Components (10–12 min)

**Core components:**

1. **Advertiser / Campaign / Ad management** — Advertisers register; create campaigns (name, budget, bid/CPM, status); create ads under a campaign (creative, type: banner/native/video).
2. **Ad inventory (slots)** — Publisher defines slots: sidebar, header, footer (id, dimensions, page).
3. **Ad serving** — On page load, system returns one ad for that slot; input: slot id, optional user id; output: ad creative or null (no fill).
4. **Tracking** — Record impression (and optionally click); use for billing and reporting.
5. **Budget & billing** — Each impression consumes campaign budget; stop serving when budget exhausted.

**HLD diagram (describe verbally):**

```
[Advertiser] --> [Campaign] --> [Ad]
                    |
                    v (budget, bid)
[Publisher] --> [Ad Slot] <-- [Ad Serving Service] --> [Select Ad] --> [Impression Log]
```

---

### 3. Data Model (8–10 min)

**Entities:** Advertiser (id, name); Campaign (id, advertiserId, name, budget, spent, bidPerImpression, status); Ad (id, campaignId, creativeContent, adType, status); AdSlot (id, pageId, slotType, width, height); Impression (id, adId, slotId, userId, timestamp).

**Relations:** Advertiser 1 → N Campaigns; Campaign 1 → N Ads; Impression N → 1 Ad, N → 1 AdSlot.

---

### 4. Ad Selection & Strategy (8–10 min)

**Eligibility:** Campaign status = ACTIVE, spent < budget; Ad status = ACTIVE.

**Selection strategies (pluggable):** Highest bid (CPM/CPC); Random (fairness/demo); Round-robin / weighted.

**Design:** Strategy pattern — `AdSelectionStrategy` interface; implementations (`HighestBidAdStrategy`, `RandomAdStrategy`); Ad serving service depends on interface; strategy can be swapped.

---

### 5. APIs / Flows (5–7 min)

**Management:** Register advertiser; create / pause / activate campaign; create / pause / activate ad; define ad slots.

**Serving:** `GET /serve?slotId=...&userId=...` → returns ad or 204 no fill. Backend: get eligible ads → select one (strategy) → deduct budget → log impression → return ad.

**Reporting:** Impressions/clicks per ad or campaign; spend per campaign.

---

### 6. Edge Cases & Scale (5–7 min)

- **No eligible ads:** Return no fill; don’t charge.
- **Budget race:** Concurrent requests — atomic decrement or lock per campaign (LLD: single-threaded demo ok).
- **Scale:** Read-heavy serving; cache eligible ads per slot; async impression logging (queue + worker). *For Flipkart-level detail (QPS, budget, Redis, Kafka, warehouse), see section **Scale: How Would This Work at Flipkart-Level?** below.*
- **Fraud:** Idempotency, rate limits, anomaly detection (no implementation for interview).

---

### 7. LLD Scope (Remaining time)

**Classes:** Advertiser, Campaign, Ad, AdSlot, Impression; Repos; AdvertiserService, CampaignService, AdService, AdServingService; AdSelectionStrategy + implementations.

**Key flow:** `AdServingService.serveAd(slotId, userId)` → get eligible ads → strategy.selectAd() → deduct budget → save impression → return ad.

**Patterns:** Strategy (ad selection), Repository (in-memory), Service layer.

---

## Scale: How Would This Work at Flipkart-Level?

*(Interview Q: “How would you handle this at Flipkart scale?” — Use this as a ready checklist.)*

**Rough scale (Flipkart-style):** Millions of DAU; 100K–500K+ ad serve QPS at peak; billions of impressions/day; millions of campaigns/ads; strict budget accuracy and reporting.

---

### 1. Ad serving (high QPS, low latency)

**Problem:** Every page view can trigger one or more ad requests. We can’t hit DB or do heavy work per request.

**Handling:**

- **Don’t hit DB on every serve.** Precompute “eligible ads per slot” (or per slot + segment) and cache in **Redis/Memcached**. Invalidate or refresh when: campaign goes active/paused, budget exhausted, new ad added. TTL e.g. 1–5 min as safety.
- **Ad selection in cache:** Keep eligible ad ids (and bid/weight if needed) in cache; selection (highest bid, random) is in-memory on that list. No DB read in hot path.
- **Multi-tier:** Edge CDN for static creative URLs; ad-serving API in region; cache in same DC as API to keep p99 low (e.g. &lt; 50–100 ms).
- **Example:** “At 200K QPS we’d have N ad-serving pods behind LB; each pod has local cache (or Redis nearby). Serve = read from cache → pick ad → async log impression → return. DB is only for cache refresh and reporting.”

---

### 2. Budget (no over-spend, consistency at scale)

**Problem:** Same campaign’s budget is deducted by many servers; we must not exceed budget and must be consistent.

**Handling:**

- **Option A — Centralised budget:** Redis (or DB) holds “spent” per campaign; every serve does `INCRBY` (or atomic add) and check `spent <= budget`. Becomes a hot key for big campaigns → shard by campaignId or use Redis Cluster; or reserve budget in chunks (e.g. “reserve $10, deduct from reserve, refill when low”).
- **Option B — Async / eventual:** Serve first (using cached “eligible” that includes approximate budget); log impression to queue; worker deducts budget in batch. Risk: short burst can overshoot; mitigate with per-campaign rate limits or “soft cap” in cache (e.g. stop serving when cached spent &gt; 0.95 * budget, then sync from DB).
- **Interview answer:** “We’d use a distributed counter (Redis/DynamoDB) with atomic increment and check. For very hot campaigns, we might reserve budget in chunks to reduce contention, or use eventual consistency with a reconciliation job and soft cap in cache.”

---

### 3. Impression logging (billions of events)

**Problem:** We can’t write every impression to DB in the request path; it would kill DB and add latency.

**Handling:**

- **Async pipeline:** In the serve path, publish “impression event” (adId, campaignId, slotId, userId, timestamp) to a **message queue (Kafka/Kinesis)**. Return ad immediately. Workers consume and: (1) batch-write to data warehouse / OLAP (e.g. S3 + Athena, Redshift, BigQuery) for reporting; (2) optionally update “spent” and aggregates in DB/Redis for near–real-time budget and dashboards.
- **Idempotency:** Use a deterministic impressionId (e.g. hash of adId + slotId + userId + timeWindow) so duplicate events (retries, duplicate clicks) are deduped at write or in analytics.
- **Example:** “Impressions go to Kafka; Flink/Spark or consumers batch-insert into warehouse; billing and reporting run on that. Real-time spend can be a separate stream that updates Redis/DB in small windows.”

---

### 4. Campaign/Ad metadata and eligibility cache

**Problem:** Eligibility depends on campaign (active, budget), ad (active), and maybe targeting. This data can’t be read from DB per request.

**Handling:**

- **Materialised view of “eligible ads”:** A job or service (triggered on campaign/ad change or on schedule) computes “which ads are eligible for which slots” and writes to **Redis** (or similar). Key e.g. `eligible:slotId:{id}` or `eligible:slotId:{id}:segment:{segmentId}`; value = list of (adId, bid). Serve path only reads this cache.
- **Invalidation:** On campaign pause/budget exhausted/new ad: publish event → cache-updater service updates or invalidates the right keys. Use TTL (e.g. 2–5 min) so even if an event is missed, cache refreshes soon.
- **Example:** “We’d have an EligibilityCacheService that listens to campaign/ad events and updates Redis. Ad serve only reads from Redis and picks from the list; no DB in hot path.”

---

### 5. Database (campaigns, ads, reporting)

**Problem:** Millions of campaigns/ads; huge impression/click tables; reporting queries must not block serving.

**Handling:**

- **Serving metadata (campaigns, ads, slots):** Normalised DB (e.g. PostgreSQL/MySQL). Shard by `advertiser_id` or `campaign_id` if one DB isn’t enough. Read replicas for dashboard and reporting; primary for writes (create/update campaign, ad).
- **Impressions/clicks:** Don’t store in transactional DB at scale. Stream to **data lake / warehouse** (S3 + Parquet, BigQuery, etc.); aggregate tables (daily spend per campaign, impressions per ad) built by batch or stream jobs. Reporting = query warehouse, not main DB.
- **Example:** “Campaigns/ads in sharded DB with replicas. Impressions go to Kafka then warehouse. Spend and impression counts are materialised by jobs; API for advertiser dashboard reads from these aggregates, not raw events.”

---

### 6. Fraud and abuse

**Problem:** Fake clicks/impressions; bots; one user hammering to exhaust a competitor’s budget.

**Handling:**

- **Rate limiting:** Per user/session/IP: max N impressions per minute per slot (or per campaign). Use Redis counters or API gateway.
- **Anomaly detection:** Offline/streaming jobs detect spikes (e.g. one IP sending huge traffic, or CTR too high). Auto-pause or flag for review.
- **Idempotency and dedupe:** Same (user, slot, time window) = one impression; dedupe in pipeline so we don’t double-count or double-charge.
- **Example:** “We’d rate-limit at gateway and in ad server; impressions are deduped by (user, ad, slot, window) before billing; we run daily jobs to flag anomalous campaigns for review.”

---

### 7. Quick recap (what to say in interview)

| Area | Flipkart-scale handling |
|------|-------------------------|
| **Ad serve latency & QPS** | Eligible ads in Redis; no DB in hot path; selection in-memory on cached list. |
| **Budget** | Distributed atomic counter (Redis/DB) or reserved chunks; optional eventual consistency with reconciliation. |
| **Impressions** | Async to Kafka → workers → warehouse; no DB write in request path. |
| **Eligibility** | Precomputed “eligible ads per slot” in cache; invalidate on campaign/ad changes + TTL. |
| **Reporting** | Warehouse (S3/BigQuery etc.) + aggregated tables; not raw events in main DB. |
| **Fraud** | Rate limits, dedupe, anomaly detection, idempotent impressionId. |

---

## Design Decisions & Why (Think — Don’t Just Use Abstraction)

This section explains **why** we chose each abstraction, with **concrete examples**. In an interview, say the decision, the reason, and give a short example so the interviewer sees you’re thinking, not just pattern-matching.

---

### 1. Why Strategy Pattern for Ad Selection?

**Decision:** `AdSelectionStrategy` interface with `HighestBidAdStrategy` and `RandomAdStrategy`.

**Why:**

- **Open/Closed:** We can add new ways to pick an ad (e.g. “lowest bid for fairness”, “round-robin”, “ML-based relevance”) without changing `AdServingService`.
- **Single responsibility:** Ad serving logic (eligibility, budget deduction, impression logging) stays in one place; “which ad to pick” is delegated to the strategy.
- **Testability:** You can test serving with a stub strategy that always returns a fixed ad.

**Example:**

- **“How would you add a ‘lowest bid’ strategy for fairness?”**  
  → Implement `AdSelectionStrategy`: among eligible ads, sort by campaign bid ascending and pick the first. Inject this strategy into `AdServingService` instead of `HighestBidAdStrategy`. No change to `serveAd()` or eligibility logic.
- **“What if we want A/B test: 50% highest bid, 50% random?”**  
  → New strategy class that wraps two strategies and a random number: if < 0.5 call highest-bid, else call random. Again, no change to the rest of the system.

---

### 2. Why Budget and Spent on Campaign (not on Ad)?

**Decision:** Campaign has `budget`, `spent`, and `addSpent(amount)`; each impression deducts from the campaign that owns the ad.

**Why:**

- **Real-world mapping:** Advertisers set budget per campaign (“$100 for Summer Sale”), not per creative. One campaign has many ads; all of them share the same budget.
- **Eligibility in one place:** “Can we show any ad from this campaign?” = campaign is ACTIVE and `spent < budget`. If budget were per-ad, we’d have to aggregate or check multiple places.
- **Billing:** Reporting “how much did campaign X spend?” is a single field; no need to sum over ads.

**Example:**

- **“What if we want daily budget?”**  
  → Add a `dailyBudget` and `spentToday` (or a small “daily spend” aggregate). Each impression: add to `spent` and `spentToday`; reset `spentToday` at day boundary. Eligibility: `spentToday < dailyBudget` and `spent < budget`. The “budget lives on campaign” idea stays; we only extend the contract (e.g. “hasBudgetRemaining()” considers both total and daily).

---

### 3. Why Separate Repository Layer?

**Decision:** AdvertiserRepo, CampaignRepo, AdRepo, AdSlotRepo, ImpressionRepo — in-memory maps; services use repos, not maps directly.

**Why:**

- **Single responsibility:** Repos only do “save/get/list”; services contain business rules (e.g. “only active campaigns with budget”).
- **Swap storage:** Tomorrow we use MySQL: implement same repo interface (or new class) that talks to DB; service code stays the same.
- **Testability:** In tests, inject a fake repo that returns predefined entities; no need for a real DB or global state.

**Example:**

- **“How would you migrate to MySQL?”**  
  → Create `CampaignRepoMySQL` that implements the same save/get/getByAdvertiserId/getAll contract. In production wiring, use `CampaignRepoMySQL` instead of in-memory `CampaignRepo`. No change in `CampaignService` or `AdServingService`.
- **“What indexes would you add?”**  
  → For “get campaigns by advertiser” and “get all campaigns for eligibility”, index on `advertiser_id` and maybe a covering index for active campaigns; for impressions by ad, index on `ad_id`.

---

### 4. Why Eligibility in AdServingService (getEligibleAds)?

**Decision:** `AdServingService` has a private method that builds the list of ads that can be shown: campaign ACTIVE, has budget, ad ACTIVE.

**Why:**

- **One place for rules:** “What can we show?” is a business rule. If we scattered it (e.g. in repo, in strategy), we’d duplicate or forget conditions (e.g. “paused campaign” still getting traffic).
- **Strategy stays dumb:** Strategy only chooses **among** eligible ads; it doesn’t decide what “eligible” means. So we can change eligibility (e.g. add “slot type must match”) without touching strategy implementations.
- **Easier to extend:** e.g. “exclude ads this user has seen in last 24h” → add a filter in `getEligibleAds()` that takes `userId` and impression repo; strategy unchanged.

**Example:**

- **“What if we want to exclude ads user already saw today?”**  
  → In `getEligibleAds(slotId, userId)`, after collecting ads from active campaigns with budget, filter out ads that have an impression for this `userId` today (query impression repo by userId and date). Return the filtered list to the strategy. Strategy still just picks one from the list.

---

### 5. Why Record Impression Before Returning Ad?

**Decision:** In `serveAd()`, we: select ad → deduct campaign spent → **save impression** → return ad.

**Why:**

- **Audit and billing:** Every “win” is logged (adId, slotId, userId, timestamp). We can reconcile spend with impressions and detect discrepancies.
- **Analytics:** Impressions per ad/campaign, per slot, per user — all from the same log. No need to infer from “we returned this ad” in some other system.
- **Idempotency later:** If we add a “click” event, we can link it to an impression by impressionId. If we ever dedupe (same user, same slot, same second), we have a clear record to dedupe on.

**Example:**

- **“What if the client never renders the ad (e.g. closed tab)?”**  
  → We still charged and logged (industry standard: “served” = we sent the ad). To handle “viewability,” we’d add a separate “ad viewed” event from the client (e.g. 50% in viewport for 1 second) and bill or report on that instead; that’s a second pipeline, not a change to “we log when we serve.”

---

## LLD Overview (This Codebase)

### Package structure

```
adssystem/
├── enums/       AdType, AdStatus, CampaignStatus, SlotType
├── model/       Advertiser, Campaign, Ad, AdSlot, Impression (Lombok @Getter, @Setter where needed)
├── repository/  AdvertiserRepo, CampaignRepo, AdRepo, AdSlotRepo, ImpressionRepo
├── service/     AdvertiserService, CampaignService, AdService, AdServingService
├── strategy/    AdSelectionStrategy, HighestBidAdStrategy, RandomAdStrategy
├── exception/   AdvertiserNotFoundException, CampaignNotFoundException, AdNotFoundException
├── Simulation.java   (driver/demo — sectioned like orderNotification)
└── README.md
```

### Design decisions (summary)

| Decision | Choice | Reason |
|----------|--------|--------|
| Ad selection | Strategy pattern | Pluggable (highest bid, random, etc.) without changing serving logic. |
| Budget | On Campaign, updated on impression | Matches real campaigns; single place for eligibility and billing. |
| Eligibility | In AdServingService.getEligibleAds() | One place for “who can be shown”; strategy only picks among them. |
| Repositories | In-memory maps | Good for 3 YOE interview; easy to replace with DB later. |
| Models | Lombok @Getter / @Setter / @AllArgsConstructor | Less boilerplate; focus on behavior (e.g. addSpent, hasBudgetRemaining). |

### How to run

From project root (e.g. `design-patterns`):

```bash
mvn compile exec:java -Dexec.mainClass="org.bhupendra.year26.fromAI.adssystem.Simulation"
```

Or run `Simulation.java` from your IDE.

### Simulation flow (like orderNotification)

The driver is split into clear sections with `System.out.println` headers:

1. **Register Advertisers** — TechCorp, FashionHub, TravelNow.
2. **Create Campaigns** — Each with budget and CPM (e.g. Summer Sale $100 @ $5 CPM, New Collection $50 @ $8 CPM, Weekend Getaway $30 @ $4 CPM).
3. **Create Ads** — Multiple ads per campaign (banner/native, creative text or URL).
4. **Register Ad Slots** — Sidebar and header slots with dimensions.
5. **Ad Serving (Highest Bid)** — Multiple `serveAd(slotId, userId)` calls; print which ad was served (or no fill).
6. **Campaign Spend & Impression Report** — Print spent vs budget per campaign and impression count per ad.
7. **Pause Campaign** — Pause one campaign; serve again and show that only remaining eligible campaigns can win.
8. **Random Strategy** — Same flow with `RandomAdStrategy` on header slot to show strategy is swappable.

This mirrors the orderNotification style: setup → core flow → reporting → state change (pause) → alternate path (different strategy).

---

## Checklist for 3 YOE Interview

- [x] Clear entities: Advertiser, Campaign, Ad, AdSlot, Impression.
- [x] Campaign budget and spend; stop when budget exhausted.
- [x] Ad serving: eligibility + selection strategy + impression logging.
- [x] Strategy pattern for ad selection (extensible).
- [x] Repositories and services; no business logic in models.
- [x] Lombok on models where it reduces boilerplate.
- [x] Driver (Simulation) with sectioned flow like orderNotification.
- [x] README with HLD discussion and **design reasoning + examples** (think, don’t just list abstractions).
