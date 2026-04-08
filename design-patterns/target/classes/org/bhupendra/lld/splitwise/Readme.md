# Expense Splitter App Design

## 1. Requirements

### Functional Requirements

**User Management:**
- Create account, update profile.

**Group Management:**
- Create groups.
- Add/remove users in groups.

**Expense Management:**
- Add expense: amount, description, participants.
- Split expense: equal, percentage, exact amounts.

**Balance Management:**
- Track who owes whom.
- Settle balances (e.g., user pays another).

**Transaction History:**
- View personal transactions.
- View group expense history.

### Non-Functional Requirements

- **Concurrency Handling:** Multiple users can add expenses simultaneously.
- **Data Consistency:** Balance updates must be accurate.
- **Scalability:** Should support large groups and many expenses.
- **Extensibility:** New split methods (e.g., by time spent) can be added easily.

---

## 2. Design Patterns to Use

| Feature                     | Design Pattern              | Why                                                |
|------------------------------|------------------------------|----------------------------------------------------|
| Different Split Methods     | Strategy Pattern             | Different splitting strategies like Equal, Percentage, Exact. |
| Object Creation (Expense, Group) | Factory Pattern         | To create different types of expenses or groups easily. |
| Transaction Management      | Observer Pattern (Optional)  | To notify users of updates (future enhancement).   |
| Concurrency and Data Consistency | Synchronized blocks / Locks | To avoid race conditions during balance updates. |

---

## 3. Entities / Classes

| Class/Interface | Description |
|:----------------|:------------|
| **User** | Represents an individual user, maintaining their identity and a running balance sheet with other users. |
| **Group** | Represents a collection of users who can record shared expenses together and view group expenses. |
| **Expense** | Represents a financial transaction where one user pays and the cost is split among multiple users using a specific strategy. |
| **Split (Abstract)** | Represents a user's share in an expense, serving as a base class for different splitting mechanisms. |
| **EqualSplit** | Models an equal division of an expense among all involved users. |
| **ExactSplit** | Models an expense division where specific, exact amounts are assigned to each user. |
| **PercentageSplit** | Models an expense division based on assigned percentages of the total amount for each user. |
| **SplitStrategy (Interface)** | Defines a contract for validating different types of expense splitting strategies. |
| **EqualSplitStrategy** | Validates that an expense is split equally among all participants. |
| **ExactSplitStrategy** | Validates that an expense is split exactly according to user-specified amounts. |
| **PercentageSplitStrategy** | Validates that an expense is split based on user-specified percentages summing to 100%. |
| **ExpenseManager** | Manages users, groups, and expenses while maintaining accurate user balances in a thread-safe manner. |
| **SplitwiseDemo** | Demonstrates the functionality of the Splitwise system by simulating user interactions and expense flows. |


---

## 4. Notes

- Each user has a balance sheet mapping user -> net amount owed.
- Groups maintain a list of users and associated expenses.
- Expenses use a splitting strategy to determine individual shares.
- ExpenseManager will ensure that adding an expense properly updates all balances.
- Locks and thread safety mechanisms will be employed in ExpenseManager to ensure consistency.

---

### 5. Thread Safey

# Why `synchronized` is needed in `ExpenseManager`

## ⚡ Why `synchronized` is needed?

### `ExpenseManager` mutates shared data:
- **Users map:** `Map<String, User> users`
- **Groups map:** `Map<String, Group> groups`
- **Balances inside users:** `user.getBalanceSheet()`

### 🚨 Potential issues:
If multiple threads (e.g., multiple users updating at the same time) call methods that modify these structures:
- It can corrupt shared state.
- Two threads might overlap, causing inconsistent balances or missing users.

**🔊 That's why we must use `synchronized` on critical methods!**

---

## 🔥 Where to use `synchronized` in `ExpenseManager`

| Method                      | Why Synchronize?                                  | Example |
|------------------------------|---------------------------------------------------|---------|
| `addUser(User user)`         | Adding a user into the shared `users` map.         | Two admins adding users at the same time. |
| `createGroup(Group group)`   | Adding group into `groups` map.                    | Two users creating groups simultaneously. |
| `addExpense(String groupId, Expense expense)` | Updating user balances and group expenses. | Multiple expenses being added at the same time. |
| `showBalances(User user)`    | Reading balance sheet (optional lock for consistency). | Users viewing balances during updates. |

---

## 📦 Quick Use Case Example

**Scenario:**
- Alice and Bob are both entering expenses simultaneously.
- Alice adds expense for "Dinner."
- Bob adds expense for "Movie."

**Without `synchronized`, race condition happens:**

| Time | Thread 1 (Alice) | Thread 2 (Bob) |
|------|------------------|----------------|
| T1   | reads old balance |                |
| T2   |                  | reads old balance |
| T3   | updates balance (Dinner) |         |
| T4   |                  | updates balance (Movie) |
| T5   | **Result: only Bob's update saved, Alice's update lost!** |

**💥 Problem:** Race condition, money lost!

---

## ✅ With `synchronized`
- Only **one thread** can enter a synchronized method at a time.
- Alice finishes updating first.
- Then Bob starts updating.
- **Result:** Balances are correct and consistent!

---

## ⚡ Key Points
- `synchronized` blocks method access for other threads until the current thread finishes.
- Helps in multi-threaded systems like a real Splitwise app backend (thousands of users updating).
- Prevents data inconsistency and corruption.

---

## 🎯 Summary: When to use `synchronized`
- **Whenever shared mutable data** (like user balances, users map, groups map) is being read/written.
- **Especially critical** in `addExpense()` because it updates users' balance sheets.



### 6. UML Diagram

```angular2html
+-----------------+
|    User         |
+-----------------+
| - id            |
| - name          |
| - email         |
| - balanceSheet  |<-- Map<User, Double>
+-----------------+
| +updateProfile()|
+-----------------+

+-----------------+
|    Group        |
+-----------------+
| - id            |
| - name          |
| - members       |<-- List<User>
| - expenses      |<-- List<Expense>
+-----------------+
| +addExpense()   |
| +addUser()      |
+-----------------+

+-----------------+
|   Expense       |
+-----------------+
| - id            |
| - amount        |
| - payer         |<-- User
| - splits        |<-- List<Split>
| - splitStrategy |<-- SplitStrategy
| - description   |
+-----------------+
| +validate()     |
+-----------------+

+-----------------+
|   Split         | (Abstract)
+-----------------+
| - user          |
| - amount        |
+-----------------+

+-----------------+
| SplitType (Enum)|
+-----------------+
| EQUAL           |
| EXACT           |
| PERCENTAGE      |
+-----------------+

+-----------------+
| SplitStrategy   | (Interface)
+-----------------+
| +calculateSplits()|
+-----------------+

Concrete classes:
- EqualSplitStrategy
- ExactSplitStrategy
- PercentageSplitStrategy

+-----------------+
| ExpenseManager  |
+-----------------+
| - users         |<-- Map<String, User>
| - groups        |<-- Map<String, Group>
+-----------------+
| +addUser()      |
| +createGroup()  |
| +addExpense()   |
| +showBalances() |
+-----------------+

```
