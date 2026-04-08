## Functional Requirements

| **Requirement**                    | **Description**                                                                                                      |
|-------------------------------------|----------------------------------------------------------------------------------------------------------------------|
| **User Registration and Login**     | Users can register with name, email, and password. They can log in with email/password for authentication.           |
| **Payment Method Management**       | Users can add/remove payment methods (credit cards, bank accounts) securely.                                         |
| **Fund Transfers**                  | Users can transfer funds to their own accounts or to other users. Supports currency conversion.                      |
| **Transaction History**             | Users can view the history of transactions (amount, date, status, etc.). Notifications will be sent on transaction status.|
| **Multi-Currency Support**          | System supports multiple currencies (USD, INR, EUR) and handles currency conversion.                                |
| **Security**                        | User data (credentials, payment info) is encrypted, and multi-factor authentication is used for verification.        |
| **Concurrency**                     | System handles concurrent transactions and ensures data consistency.                                                 |
| **Scalability**                     | The system should scale with growing users and transaction volume.                                                   |

---

## Non-Functional Requirements

| **Requirement**                    | **Description**                                                                                                      |
|-------------------------------------|----------------------------------------------------------------------------------------------------------------------|
| **Security**                        | Encryption for sensitive data (e.g., passwords, payment info), HTTPS for secure communication, multi-factor authentication. |
| **Performance**                     | Fund transfers processed in under 300ms, transaction history queries under 2 seconds.                                 |
| **Scalability**                     | System supports millions of users and billions of transactions. Horizontal scaling to manage increasing load.        |
| **Availability**                    | 99.9% uptime for the wallet system. Automatic failover for service continuity.                                      |
| **Reliability**                     | Correct transaction processing with rollback mechanisms for failure recovery.                                        |
| **Maintainability**                 | Modular design for easy maintenance and future extensions.                                                          |
| **Usability**                       | User-friendly interface with easy navigation. Clear error messages for issues.                                       |
| **Compliance**                      | Compliance with PCI DSS for payment data security and privacy regulations like GDPR.                                |

---

## Entity & Classes

| Class             | Attributes                                                                 | Methods                                                                 |
|------------------|-----------------------------------------------------------------------------|-------------------------------------------------------------------------|
| User             | id, name, email, password, List<PaymentMethod>, List<Account>              | register(), login(), updateInfo(), getAccounts()                        |
| Account          | id, userId, currency, balance, List<Transaction>                           | deposit(amount), withdraw(amount), hasSufficientBalance(), getBalance()|
| PaymentMethod    | id, userId, methodType (enum), details (abstract)                          | validate(), processPayment(), refund()                                 |
| CreditCard       | inherits PaymentMethod                                                     | validate(), processPayment(), refund()                                 |
| BankAccount      | inherits PaymentMethod                                                     | validate(), processPayment(), refund()                                 |
| Transaction      | id, fromAccount, toAccount, amount, currency, timestamp, status            | execute(), rollback()                                                  |
| Currency         | enum: USD, INR, EUR, GBP                                                   | -                                                                       |
| CurrencyConverter| exchangeRates (map)                                                        | convert(fromCurrency, toCurrency, amount)                              |
| DigitalWallet    | Singleton instance, userRepo, accountRepo, transactionRepo                 | createUser(), addAccount(), transferFunds(), getStatement()            |

---

## Sequence Diagram
```|
|---> DigitalWallet.transferFunds(fromUserId, toUserId, amount, currency)
        |
        |---> UserRepository.getUser(fromUserId)
        |         |
        |         --> returns null
        |         --> Error: Sender does not exist
        |
        |---> UserRepository.getUser(toUserId)
        |         |
        |         --> returns null
        |         --> Error: Receiver does not exist
        |
        |---> AccountService.getAccount(fromUserId, currency)
        |         |
        |         --> returns null
        |         --> Error: Sender account not found
        |
        |---> AccountService.getAccount(toUserId, currency)
        |         |
        |         --> returns null
        |         --> Error: Receiver account not found
        |
        |---> CurrencyConverter.convert(amount, fromCurrency, toCurrency)
        |         |
        |         --> returns error
        |         --> Error: Unsupported Currency Conversion
        |
        |---> fromAccount.hasSufficientBalance(amount)
        |         |
        |         --> returns false
        |         --> Error: Insufficient Funds
        |
        |---> fromAccount.debit(amount)
        |
        |---> toAccount.credit(convertedAmount)
        |
        |---> TransactionService.createTransaction(fromAccount, toAccount, amount, currency)
        |
        |---> TransactionRepository.save(transaction)
        |
        --> Success: Funds transferred successfully
```

---

## UML Diagram

```+----------------+         +----------------+         +--------------+
|     User       |<>------>|   Account      |<>------>| Transaction  |
+----------------+         +----------------+         +--------------+
| - id           |         | - id           |         | - id         |
| - name         |         | - currency     |         | - amount     |
| - email        |         | - balance      |         | - timestamp  |
| - password     |         +----------------+         | - status     |
+----------------+                                   +--------------+
        |
        | 1..*                                
        v                                    
+------------------+
|  PaymentMethod   |<-- (abstract)
+------------------+
| - id             |
| - userId         |
| - methodType     |
+------------------+
       / \
      /   \
+-------------+   +-------------+
| CreditCard  |   | BankAccount |
+-------------+   +-------------+

+------------------------+
|   CurrencyConverter    |
+------------------------+
| +convert(from, to, amt)|
+------------------------+

+-----------------+
|  DigitalWallet  |
+-----------------+
| +transferFunds()|
| +createAccount()|
+-----------------+

```