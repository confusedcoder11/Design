| Type               | Requirement                                                            |
| ------------------ | ---------------------------------------------------------------------- |
| **Functional**     | Users must authenticate using card + PIN.                              |
|                    | Users can check account balance.                                       |
|                    | Users can withdraw and deposit cash.                                   |
|                    | System processes and logs transactions.                                |
|                    | System manages ATM cash inventory.                                     |
|                    | ATM interacts with banking backend for account validation and updates. |
| **Non-Functional** | System must be thread-safe for concurrent users.                       |
|                    | System must ensure data consistency and atomicity of transactions.     |
|                    | Extensible for features like mini-statements, fund transfers, etc.     |
|                    | Quick response time for all operations (<2 sec).                       |
|                    | Secure access to account and transaction details.                      |

## Sequence Diagram
```User
 |
 |---> ATM.withdrawCash(accountNumber, amount)
         |
         |---> BankingService.processTransaction(transaction)
         |         |
         |         |---> WithdrawalTransaction.process()
         |                   |
         |                   |---> Account.debit(amount)
         |
         |---> CashDispenser.dispenseCash(amount)
         |
         --> Cash Withdrawn Successfully
```

## UML Diagram

```+----------------+
|     ATM        |
+----------------+
| - bankingService: BankingService
| - cashDispenser: CashDispenser
+----------------+
| + authenticateUser(card: Card): boolean
| + checkBalance(accountNumber: String): double
| + withdrawCash(accountNumber: String, amount: double): void
| + depositCash(accountNumber: String, amount: double): void
+----------------+

           |
           | uses
           v

+-----------------------+
|   BankingService      |
+-----------------------+
| - accounts: Map<String, Account>
+-----------------------+
| + createAccount(accountNumber: String, balance: double): void
| + getAccount(accountNumber: String): Account
| + processTransaction(transaction: Transaction): void
+-----------------------+

           |
           | manages
           v

+----------------+
|    Account     |
+----------------+
| - accountNumber: String
| - balance: double
+----------------+
| + debit(amount: double): void
| + credit(amount: double): void
| + getBalance(): double
+----------------+

+----------------+
|     Card       |
+----------------+
| - cardNumber: String
| - pin: String
+----------------+

+-------------------------+
|     Transaction (abstract)   |
+-------------------------+
| - accountNumber: String
| - amount: double
| - date: Date
+-------------------------+
| + process(bankingService): void
+-------------------------+
             ^
             |
    ----------------------
    |                    |
    v                    v
+---------------------+   +--------------------+
| WithdrawalTransaction |   | DepositTransaction |
+---------------------+   +--------------------+
| + process()         |   | + process()         |
+---------------------+   +--------------------+

+-----------------------+
|    CashDispenser      |
+-----------------------+
| - cashAvailable: double
+-----------------------+
| + dispenseCash(amount: double): void
| + addCash(amount: double): void
| + getCashAvailable(): double
+-----------------------+
```

