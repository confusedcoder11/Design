# Flipkart Buy Now Pay Later (BNPL) — HLD & LLD

## Requirements Mapping (Assignment)

| Requirement | Implementation |
|-------------|----------------|
| **Credit Score Management** | `User.creditScore` (300–850); `CreditScoreService`: initial score, update on on-time/late/overdue payment, recompute from history; used for eligibility and spending limit. |
| **Transaction Persistence** | Repositories (`OrderRepository`, `InstallmentRepository`, `UserRepository`, `EMIPlanRepository`) persist orders, installments, users, and EMI plans (in-memory; swappable to DB). Each BNPL order and its installments are stored; repayment updates installment status and user's used credit. |
| **Eligibility Check** | `BNPLService.checkEligibility(userId, amount)` returns `EligibilityResult`: checks (1) credit score ≥ 600, (2) no excessive overdue installments, (3) available credit ≥ amount. Used before allowing BNPL. |
| **Spending Limit Calculation** | `SpendingLimitCalculator` (strategy): `CreditScoreBasedLimitCalculator` derives limit from score (e.g. 300–549 → ₹10k, 550–649 → ₹25k, 650–749 → ₹50k, 750+ → ₹100k). User's limit set at registration or recomputed. |
| **Payment Schedule** | Each order creates N installments with `dueDate` and `amount`. `BNPLService.getPaymentSchedule(orderId)` returns `PaymentSchedule` (list of `PaymentScheduleEntry`: installment number, amount, due date, status). |
| **Bonus: Real-time credit score** | `CreditScoreService.recordOnTimePayment(user)` called after each successful repayment; score increases on time, decreases on late/overdue. |
| **Bonus: Upcoming payment reminders** | `ReminderService.getUpcomingDue(userId, withinDays)` and `getReminderMessages(userId, withinDays)` for installments due in the next N days (e.g. for notifications). |

---

## 60-Minute Interview: HLD Discussion

### 1. Requirements Clarification (5–7 min)

**Core question:** *Design Flipkart’s Buy Now Pay Later (BNPL).*

**Clarify:**

- **Actors:** Customers (place orders on credit, repay in EMIs); Risk/Lending partner (optional — who provides the limit); Platform (Flipkart — order, catalog, payments).
- **Scope:** Credit limit per user; place order with BNPL; repay in installments (EMI); eligibility check (e.g. on product page); installment schedule and reminders.
- **Scale:** Millions of users; hundreds of thousands of BNPL orders/day; eligibility checks at cart/product-page QPS; repayment events; in-memory vs DB.
- **EMI:** Tenures (3/6/12 months); 0% or low interest; who sets limit (platform vs bank partner).
- **Edge cases:** Refund/cancel order (release credit); late payment (fee, reminder); limit increase/decrease.

**Assumptions (if not specified):**

- Single platform (Flipkart); limit assigned per user (revolving).
- In-memory storage for LLD; no real-time risk/credit-score API.
- EMI = flat or simple interest; installments fixed at order time.
- No partial repayment of a single installment (pay full EMI or nothing for that slot).

---

### 2. High-Level Components (10–12 min)

**Core components:**

1. **User & limit management** — Register user; assign/update credit limit; expose available credit (limit − used).
2. **EMI plans** — Catalog of plans (e.g. 3/6/12 months, 0% or interest); used to compute EMI per order.
3. **BNPL order flow** — On checkout with “Pay in EMIs”: check eligibility (available limit ≥ order amount); reserve credit; create order and N installments (N = tenure); return confirmation and schedule.
4. **Repayment** — User pays one or more installments (UPI/card); mark PAID; release that amount from user’s used credit.
5. **Eligibility & reporting** — Eligibility API (e.g. for product page); pending installments per user; order/installment history.

**HLD diagram (describe verbally):**

```
[User] ---(limit, usedCredit)---> [User Service]
    |                                    |
    v                                    v
[Checkout] --> [BNPL Service] --> [Eligibility?] --> [Reserve credit] --> [Order + Installments]
    |                  |                    |
    |                  v                    v
    |           [EMI Calculator]      [Order Repo / Installment Repo]
    |
    v
[Repayment] --> [Repayment Service] --> [Mark installment PAID] --> [Release credit]
```

---

### 3. Data Model (8–10 min)

**Entities:** User (userId, name, email, creditLimit, usedCredit); BNPLOrder (orderId, userId, orderAmount, paymentType, emiPlanId, tenureMonths, emiAmount, createdAt); EMIPlan (planId, tenureMonths, interestRatePercent, description); Installment (installmentId, orderId, installmentNumber, amount, dueDate, status, paidAt).

**Relations:** User 1 → N BNPLOrders; BNPLOrder N → 1 EMIPlan; BNPLOrder 1 → N Installments. Eligibility = f(User.availableCredit); repayment = update Installment.status and User.usedCredit.

---

### 4. Eligibility & EMI Strategy (8–10 min)

**Eligibility:** User has limit; usedCredit = sum of outstanding BNPL principal (order amount for orders not fully repaid). availableCredit = creditLimit − usedCredit. Eligible for amount A iff availableCredit ≥ A.

**EMI calculation (pluggable):** Flat: Total = P + P×R×T/12, EMI = Total/T. Reducing: standard amortization. Different partners (Flipkart 0% vs bank) may use different formulas.

**Design:** Strategy pattern — `EMICalculator` interface; implementations (`FlatEMICalculator`, later `ReducingBalanceEMICalculator`); BNPLService depends on interface; swap per partner or product.

---

### 5. APIs / Flows (5–7 min)

**Management:** Register user (with limit); create EMI plans; (optional) update user limit.

**Place BNPL order:** `POST /orders/bnpl` (userId, orderId, amount, emiPlanId) → check eligibility → reserve credit → create order + installments → return order and schedule.

**Repayment:** `POST /repay` (installmentId or orderId + installmentNumber) → validate → mark PAID → release credit.

**Read:** `GET /eligibility?userId=...&amount=...`; `GET /users/{userId}/pending-installments`; `GET /orders/{orderId}/installments`.

---

### 6. Edge Cases & Scale (5–7 min)

- **Insufficient limit:** Reject order; return clear error (available vs required).
- **Double payment / idempotency:** Same installment paid twice — idempotent by installmentId; second request returns “already paid” and does not release credit again.
- **Concurrency:** Place order: check limit and add to usedCredit atomically (DB row lock or optimistic lock on user). Repay: mark installment and subtract from usedCredit in one transaction.
- **Scale:** Eligibility checks at cart/product QPS; place order and repay at lower but significant QPS. *For Flipkart-level detail (eligibility cache, credit reservation, repayment idempotency, reminders, warehouse), see section **Scale: How Would This Work at Flipkart-Level?** below.*
- **Refund/cancel:** Release order amount from usedCredit; cancel or waive future installments; idempotent on order state.
- **Late payment:** Installment status LATE/OVERDUE; batch job for late fee and reminders (out of scope for minimal LLD).

---

### 7. LLD Scope (Remaining time)

**Classes:** User, BNPLOrder, EMIPlan, Installment; Repos (User, Order, EMIPlan, Installment); UserService, BNPLService, RepaymentService; EMICalculator + FlatEMICalculator.

**Key flows:** `BNPLService.placeBNPLOrder(...)` → eligibility → reserve credit → create order + installments; `RepaymentService.payInstallment(...)` → mark PAID → release credit.

**Patterns:** Strategy (EMI calculation), Repository (in-memory), Service layer.

---

## Scale: How Would This Work at Flipkart-Level?

*(Interview Q: “How would you handle BNPL at Flipkart scale?” — Use this as a ready checklist.)*

**Rough scale (Flipkart-style):** Tens of millions of users with BNPL limit; hundreds of thousands of BNPL orders per day; millions of eligibility checks per day (product page + cart); hundreds of thousands of repayment events per day; strict consistency for limit (no over-lending) and idempotent repayments.

---

### 1. Eligibility check (high read QPS, low latency)

**Problem:** Product page and cart need “Can I pay in 3/6/12 EMIs?” and “Your limit: ₹X”. We can’t hit DB or risk service on every view.

**Handling:**

- **Cache available credit (or at least “eligible up to amount”) per user in Redis.** Key e.g. `bnpl:limit:{userId}` → `{ creditLimit, usedCredit }` or `availableCredit`. TTL e.g. 1–5 min. On place order and repay, invalidate or update this key (or publish event so a consumer updates it).
- **Eligibility for amount A:** Read from cache; if `availableCredit >= A` return true (with optional EMI plans). If cache miss, load from DB, warm cache, then answer.
- **Risk/limit service:** If limit is decided by an external risk engine, call it asynchronously on signup or periodically; cache the result (limit) in Redis and in DB. Eligibility check then only needs cached limit and usedCredit.
- **Example:** “At high QPS we’d cache user’s available credit in Redis with short TTL. Place order and repay would invalidate or update that key so next eligibility check is correct. No DB in hot path for ‘can I pay ₹X’.”

---

### 2. Place order — credit reservation (no over-lending, consistency)

**Problem:** Many servers handle checkout; we must not allow total usedCredit to exceed creditLimit (no double reservation, no race).

**Handling:**

- **Atomic reserve:** User row (or document) has `creditLimit`, `usedCredit`, and optionally `version`. Place order: in one transaction, read user, check `usedCredit + orderAmount <= creditLimit`, set `usedCredit += orderAmount`, (and bump version if optimistic lock). Then create order and installments. If two requests race, one fails (version conflict or check fails).
- **Distributed counter option:** If user is sharded or in Redis, use atomic `INCRBY` on a “usedCredit” key and compare to limit; if over, `DECRBY` to roll back and return “insufficient limit”.
- **Example:** “We’d use DB transaction with row lock on user (or optimistic locking). Reserve credit first, then create order and installments. On failure, no order is created and credit is not reserved.”

---

### 3. Repayment (idempotency, consistency, audit)

**Problem:** User may retry payment; we must not double-release credit or double-mark PAID. Repayment must be consistent with ledger/banking.

**Handling:**

- **Idempotency by installment (or payment id):** Each repayment request carries `installmentId` (and optionally idempotency key from payment gateway). If installment is already PAID, return success and do nothing (no second credit release). Implement: read installment → if PAID return; else in one transaction mark PAID and user.usedCredit -= amount.
- **Single transaction:** Mark installment PAID and decrement user.usedCredit in the same DB transaction so we never “paid but didn’t release” or “released but didn’t mark paid”.
- **Event to ledger:** After persisting, publish “RepaymentCompleted” (orderId, installmentId, amount, userId) to Kafka; downstream (ledger, analytics, reminders) consume. No need to block response on ledger.
- **Example:** “Repayment is idempotent on installmentId. We run a single transaction: mark installment PAID and subtract from user’s usedCredit. We then publish an event for ledger and reporting; no double release even on retries.”

---

### 4. Installment reminders and collections

**Problem:** Millions of installments with due dates; need to send reminders (e.g. 3 days before, on due date) and later collections for overdue.

**Handling:**

- **Not in request path:** Reminders are batch or event-driven. Don’t compute “who is due” during place order or repay.
- **Materialised “pending installments per user” or “installments by due date”:** Either a scheduled job that scans installments (status = PENDING, dueDate in range) or a stream: when order is created, emit events “InstallmentDue(userId, installmentId, dueDate)”; a worker indexes by due date (e.g. in Redis or table). Reminder service runs daily (or hourly): query “due in next 3 days” / “due today” / “overdue”, send notification (push/email/SMS).
- **Example:** “We’d have a ReminderService that runs on schedule, queries installments by due date and status, and sends notifications. Optionally we publish installment-created events and maintain a due-date index for faster lookups.”

---

### 5. Database (users, orders, installments, reporting)

**Problem:** Millions of users and orders; billions of installment rows over time; reporting (outstanding per user, delinquency) must not block checkout or repay.

**Handling:**

- **Transactional store:** User, Order, Installment in DB (e.g. PostgreSQL/MySQL). Shard by `userId` so all data for a user is in one shard (or same partition); place order and repay for one user hit one shard. Indexes: user_id, order_id, (order_id, installment_number), status, due_date for reminder jobs.
- **Reporting / analytics:** Don’t run heavy aggregates on transactional DB. Stream order and repayment events to data warehouse (Kafka → S3/Parquet or BigQuery). Build materialised views (e.g. “outstanding per user”, “delinquency bucket”) via batch or stream jobs. Dashboards and risk reports read from warehouse or from a read replica with materialised views.
- **Example:** “Users and orders sharded by userId. Installments stored with order. We stream events to warehouse for reporting; real-time eligibility and repayment use the transactional DB and Redis cache.”

---

### 6. Late fees and delinquency

**Problem:** Installments past due need late fee (business rule) and possibly status update (LATE/OVERDUE); regulators/reporting need delinquency buckets.

**Handling:**

- **Batch job:** Daily (or hourly) job: find installments with dueDate < today and status = PENDING; update status to LATE/OVERDUE; compute late fee (rule engine); create “late fee” ledger entry and optionally an extra “fee installment” or add to next EMI. Not in repay or place-order path.
- **Reporting:** Delinquency = % of users with any overdue installment; or bucket by days past due. Compute from warehouse or materialised view, not by scanning main DB at query time.
- **Example:** “A nightly job finds overdue installments, applies late fee logic, and updates status. Delinquency metrics are computed in the warehouse from event stream.”

---

### 7. Fraud and abuse

**Problem:** Gaming limit (multiple accounts); stolen cards used for repay; chargebacks.

**Handling:**

- **Limit gaming:** Risk engine and KYC; limit per identity (phone/pan), not just per account. Rate limit “new BNPL orders” per user/device. Anomaly detection (e.g. many orders in short time).
- **Repayment fraud:** Idempotent repayment; reconcile with payment gateway (webhook + idempotency key). On chargeback, reverse repayment (add back to usedCredit, mark installment unpaid) and trigger collections.
- **Example:** “We’d rely on risk service for limit and KYC. Repayments are idempotent and reconciled with gateway. Chargebacks trigger a reversal flow and collections.”

---

### 8. Quick recap (what to say in interview)

| Area | Flipkart-scale handling |
|------|-------------------------|
| **Eligibility QPS** | Cache available credit (or limit) per user in Redis; invalidate on place order / repay; short TTL. |
| **Credit reservation** | Atomic update on user (row lock or optimistic lock); reserve then create order + installments. |
| **Repayment** | Idempotent by installmentId; single transaction (mark PAID + release credit); event to Kafka for ledger. |
| **Reminders** | Batch/scheduled job or due-date index from events; not in request path. |
| **DB** | Shard by userId; stream to warehouse for reporting; no heavy aggregates on primary. |
| **Late fee / delinquency** | Batch job for overdue; delinquency metrics from warehouse. |
| **Fraud** | Risk/KYC, idempotent repay, gateway reconciliation, chargeback reversal. |

---

## Design Decisions & Why (Think — Don’t Just Use Abstraction)

This section explains **why** we chose each abstraction, with **concrete examples**. In an interview, state the decision, the reason, and give a short example.

---

### 1. Why Strategy Pattern for EMI Calculation?

**Decision:** `EMICalculator` interface with `FlatEMICalculator` (and later e.g. `ReducingBalanceEMICalculator`).

**Why:**

- **Different formulas:** Flipkart 0% vs bank partner reducing balance; same “place order” flow, different EMI number. Strategy keeps “how to compute EMI” out of BNPLService.
- **Open/Closed:** New partner or new product (e.g. “no-cost on 6 months only”) = new calculator or new plan; no change in BNPLService.
- **Testability:** Stub calculator returns fixed EMI; test reservation and installment creation without caring about formula.

**Example:**

- **“How would you add reducing balance for a bank partner?”**  
  → Implement `EMICalculator`: use standard formula P×r×(1+r)^n / ((1+r)^n − 1). Inject `ReducingBalanceEMICalculator` when order is from that partner. BNPLService still calls `emiCalculator.calculateEMI(principal, plan)`.
- **“What if we want 0% for 3 months and then 12% for remaining 9 months?”**  
  → Either a new plan type (e.g. “3+9”) and a dedicated calculator that returns first 3 EMIs and next 9 EMIs, or keep it simple with one “effective” rate and one calculator. Strategy still isolates “how we compute” from “we reserve credit and create installments.”

---

### 2. Why Credit Limit (and usedCredit) on User?

**Decision:** User has `creditLimit` and `usedCredit`; `availableCredit = creditLimit − usedCredit`. All BNPL orders for that user consume from the same pool.

**Why:**

- **Revolving limit:** Real BNPL is one limit per customer; multiple orders share it. “Used” = sum of outstanding principal (we don’t reduce used until user repays). So it’s a user-level concept, not per order.
- **Eligibility in one place:** “Can user take ₹X?” = one read (user) and one check. If limit were per order, we’d need to define “max order limit” and still track total exposure across orders.
- **Repayment:** When user pays an installment, we release that amount from usedCredit; available goes up; they can place more BNPL orders. Natural with user-level usedCredit.

**Example:**

- **“What if we want a per-order cap (e.g. max ₹50k per order)?”**  
  → Keep limit on user. Add a check in BNPLService: `orderAmount <= MAX_ORDER_CAP`. Eligibility still uses user.availableCredit; we just cap single order size.
- **“What if we want to increase limit after good repayment history?”**  
  → We only change user.creditLimit (and optionally refresh cache). usedCredit and installments stay; availableCredit goes up. No change to order or installment model.

---

### 3. Why Separate Repository Layer?

**Decision:** UserRepository, OrderRepository, EMIPlanRepository, InstallmentRepository — in-memory maps in LLD; services use repos, not maps directly.

**Why:**

- **Single responsibility:** Repos do “save/get/list”; services do eligibility, reservation, EMI calculation, and “create order + installments”.
- **Swap storage:** Replace with DB implementation (same contract); services unchanged. Easy to discuss sharding (e.g. by userId) and indexes (order_id, user_id, status, due_date).
- **Testability:** Mock repos in unit tests; no shared in-memory state across tests.

**Example:**

- **“How would you migrate to MySQL?”**  
  → Implement UserRepository with JDBC/JPA; same save/getById. BNPLService and RepaymentService keep taking UserRepository; only wiring changes.
- **“What indexes for ‘pending installments for user’?”**  
  → Either query installments by orderId (index on order_id) and filter by status, with orders filtered by user_id; or a materialised view / table “user_pending_installments” with index on user_id. Repo hides that; service still calls something like `installmentRepo.getPendingByUserId(userId)`.

---

### 4. Why Installments as First-Class Entity?

**Decision:** Each EMI slice is an `Installment` (id, orderId, number, amount, dueDate, status); we don’t just store “order + tenure + EMI amount” and derive schedule on the fly.

**Why:**

- **Repayment and reminders:** User pays “installment 3”; we need a record to mark PAID and to avoid double payment. Reminders and late fees are “per installment” (due date, status). So each slice must be a row/entity.
- **Audit and reporting:** “How much is due this month?” = sum of installments with status PENDING and dueDate in range. “Has user paid installment 2?” = read one installment. Clear and queryable.
- **Flexibility:** Future: partial pay, or “pay all remaining”; still one or more installments updated. Refund: cancel or waive installments. All easier when installments are first-class.

**Example:**

- **“What if we only stored order and tenure and computed schedule when needed?”**  
  → We could derive “installment 3 due on D, amount A”. But then “mark installment 3 paid” has no row to update; we’d have to store “paidInstallments” list or a separate payment log. That’s equivalent to having installment rows; having Installment as first-class is clearer and matches “one payment per installment” and reminders.
- **“How would you support ‘pay next N installments’?”**  
  → Query installments by orderId, sort by number, take next N with status PENDING; for each call payInstallment. Same design.

---

### 5. Why Record Payment and Release Credit in Same Transaction?

**Decision:** In `payInstallment()`, we mark installment PAID and do `user.releaseCredit(amount)` (i.e. usedCredit −= amount) inside one logical transaction (and in LLD, same service call so we can later make it one DB transaction).

**Why:**

- **Consistency:** We must never “mark paid but not release” (user’s limit stays blocked) or “release but not mark paid” (user gets extra limit, we lose track of repayment). Single transaction guarantees both or neither.
- **Idempotency:** If we mark paid first and then release, a crash between the two could leave duplicate release on retry. If we do both in one transaction and then return success, retries see “already paid” and do nothing.
- **Audit:** Ledger and reporting can treat “RepaymentCompleted” as one event (one installment, one amount); no split state.

**Example:**

- **“What if we release credit first and then mark paid?”**  
  → If we crash after release and before mark paid, on retry we might release again (double release). Doing “mark paid + release” in one transaction avoids that; idempotency on “already paid” handles duplicate requests.
- **“What if repayment comes from payment gateway webhook and we want to be eventually consistent?”**  
  → We still persist “installment PAID + credit released” in one transaction when we process the webhook. Idempotency key (e.g. gateway payment id) ensures we process once. “Eventually consistent” can mean “we process webhook after a short delay”; the invariant “paid iff credit released” is still maintained in our DB.

---

## LLD Overview (This Codebase)

### Package structure

```
bnpl/
├── dto/           EligibilityResult, PaymentSchedule, PaymentScheduleEntry
├── enums/         PaymentType, InstallmentStatus
├── exception/     InsufficientCreditLimitException, IneligibleUserException, OrderNotFoundException, InstallmentNotFoundException
├── model/         User (creditScore, creditLimit, usedCredit), BNPLOrder, EMIPlan, Installment
├── repository/    UserRepository, OrderRepository, EMIPlanRepository, InstallmentRepository
├── service/       UserService, CreditScoreService, BNPLService, RepaymentService, ReminderService
├── strategy/      EMICalculator, FlatEMICalculator, SpendingLimitCalculator, CreditScoreBasedLimitCalculator
├── Simulation.java
└── README.md
```

### Design decisions (summary)

| Decision | Choice | Reason |
|----------|--------|--------|
| EMI calculation | Strategy pattern (EMICalculator) | Pluggable (flat vs reducing) per partner; Open/Closed; testable. |
| Spending limit | Strategy (SpendingLimitCalculator) | Limit derived from credit score; pluggable tiers per risk policy. |
| Credit score | CreditScoreService + User.creditScore | Single place for scoring logic; updates on payment/late/overdue; used in eligibility. |
| Limit | On User (creditLimit, usedCredit) | Revolving limit across orders; single place for eligibility. |
| Eligibility | EligibilityResult (eligible, reason, limits, score) | Rich response for UI; combines score, overdue count, available credit. |
| Repositories | In-memory maps | Easy to replace with DB; clear indexes discussion; transaction persistence via repos. |
| Installments | First-class entity | Repayment, reminders, late fee, payment schedule, audit all per installment. |
| Repayment | Mark PAID + release credit + recordOnTimePayment in one flow | Consistency; idempotency; real-time credit score update. |
| Payment schedule | PaymentSchedule DTO + getPaymentSchedule(orderId) | Clear API for “due date and amount per installment”. |
| Reminders | ReminderService (upcoming due, reminder messages) | Bonus: user-friendly reminders for upcoming payments. |

### How to run

From project root (e.g. `design-patterns`):

```bash
mvn compile exec:java -Dexec.mainClass="org.bhupendra.year26.fromAI.bnpl.Simulation"
```

Or run `Simulation.java` from your IDE.  
*(If full project compile fails due to other modules, run only the `org.bhupendra.year26.fromAI.bnpl` package from the IDE.)*

### Simulation flow

1. **User registration (credit score → spending limit)** — Register with initial credit score (e.g. 680); spending limit computed from score; print limit and available credit.
2. **Eligibility check** — `checkEligibility(userId, amount)` returns `EligibilityResult` (eligible, reason, requested, available, limit, score).
3. **BNPL order placed** — Place order; transaction persisted (order + installments); print order and EMI; show available credit after reservation.
4. **Payment schedule** — `getPaymentSchedule(orderId)` returns due date and amount per installment.
5. **Installments** — List installments (number, amount, due date, status).
6. **Pay installments** — Pay first two; credit score updated on time; print score before/after and available credit.
7. **Upcoming payment reminders** — `ReminderService.getReminderMessages(userId, 30)` for installments due in next 30 days.
8. **Second order** — Eligibility for another amount; place or show reason.
9. **Pending installments** — List pending installments for user.

---

## Checklist (Requirements + Interview)

- [x] **Credit score management**: User.creditScore, CreditScoreService (initial, on-time/late/overdue, recompute from history).
- [x] **Transaction persistence**: Repositories store orders, installments, users; place order and repay update state persistently.
- [x] **Eligibility check**: Based on credit score (≥ 600), no excessive overdue, and available credit ≥ amount; returns EligibilityResult.
- [x] **Spending limit calculation**: SpendingLimitCalculator (e.g. CreditScoreBasedLimitCalculator) from credit score.
- [x] **Payment schedule**: Installments with due date and amount; getPaymentSchedule(orderId) returns schedule DTO.
- [x] Bonus: Real-time credit score update on repayment.
- [x] Bonus: ReminderService for upcoming payments (upcoming due, reminder messages).
- [x] Clear entities: User, BNPLOrder, EMIPlan, Installment.
- [x] Place BNPL order: eligibility → reserve credit → create order + installments.
- [x] Repayment: mark PAID + release credit + recordOnTimePayment (one flow).
- [x] Strategy pattern for EMI and spending limit; repositories and services; README with HLD and design reasoning.

---

## Discussion (30 min): What to Explain

- **Design decisions:** Credit score on User; spending limit from score (strategy); eligibility = score + overdue + available credit; installments as first-class; mark PAID + release credit + recordOnTimePayment in one flow.
- **Technology stack:** Java 21, Lombok; in-memory repositories (ConcurrentHashMap); no DB/framework for simplicity; easy to swap repos for JPA/JDBC.
- **Data storage:** Repositories persist User, BNPLOrder, EMIPlan, Installment; place order and repay update state; for production, use DB with transactions and indexes (user_id, order_id, status, due_date).
- **Trade-offs:** In-memory vs DB (simplicity vs durability); flat EMI only (extensible via strategy); reminder as API only (no cron in this codebase).
