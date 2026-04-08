Saga vs Two-Phase Commit (2PC) — Deep Dive for Transfers + Currency Conversion

This is not theory here — we’ll anchor everything to money transfers with FX.

1. The Core Problem Both Try to Solve

A cross-currency transfer touches multiple systems:

Account Service (debit)

FX Service (conversion)

Ledger Service

Account Service (credit)

Possibly External Bank / Wallet

You need:

Atomicity (no partial money movement)

Consistency (same FX rate everywhere)

Failure handling

2. Two-Phase Commit (2PC)
   What it is (simple words)

A central coordinator asks all services:
“Can you commit?” → if yes → “Now commit”

How 2PC Works (Steps)

Phase 1 – Prepare

Debit service: I can debit

Credit service: I can credit

Ledger service: I can write

All lock resources

Phase 2 – Commit

If all say YES → commit everywhere

If any say NO → rollback everywhere

2PC in a Transfer Example
Coordinator
├── Prepare Debit (lock USD 100)
├── Prepare Credit (lock INR account)
├── Prepare Ledger
└── Commit all

❌ Why 2PC is BAD for Money Transfers (Important!)
Problem	Why it hurts
Blocking	Locks held for long time
Coordinator failure	System stuck
Poor scalability	High latency
Microservices hostile	Tight coupling
Cloud-unfriendly	Doesn’t survive restarts

🚨 Most modern payment systems DO NOT use 2PC

When 2PC might be acceptable

Single database

Monolith

Internal tools

Very low scale

3. Saga Pattern (What Modern Systems Use)
   What Saga Is

A sequence of local transactions, each with a compensating action.

No global lock.
Failures are handled by undoing completed steps.

4. Saga Applied to Currency Transfer (This Is Key)
   Forward Steps

Lock FX rate

Debit source account

Credit destination account

Write ledger

Mark transfer SUCCESS

Compensation Steps (Reverse)

Credit fails → refund debit

Ledger fails → reverse credit + refund debit

5. Choreography vs Orchestration (Interview Favorite)
   A) Choreography (Event-Driven)

Services listen to events

No central controller

Harder to reason

B) Orchestration (Recommended for Transfers)

Transfer Service controls the flow

Knows current step

Triggers compensations

✅ Most payment systems use orchestration

6. Why Saga is PERFECT for FX Transfers
   Requirement	Saga
   Rate locking	Store rate in saga state
   Partial failure	Compensate
   High throughput	No global locks
   Distributed	Natural fit
   Auditable	Explicit steps
7. Direct Comparison (Interview Table)
   Aspect	Saga	2PC
   Atomicity	Eventual	Strong
   Blocking	❌ No	✅ Yes
   Scalability	✅ High	❌ Low
   Cloud-ready	✅ Yes	❌ No
   Failure handling	Compensations	Rollback
   Used in payments	✅ Yes	❌ Rare
8. Golden Interview Line (Memorize This)

“For money transfers involving multiple services and FX conversion, I prefer Saga orchestration over 2PC because it avoids global locks, scales better, and allows explicit compensation logic, which is critical for financial correctness and auditability.”