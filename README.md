# Revature Training Projects

My coursework from Revature's AI-enabled Java full stack program, which I started in November 2026. The main project is a **Banking Management System** in Java and MySQL. The rest are weekly labs in Java, JavaScript, TypeScript, MongoDB and prompt engineering.

## Banking Management System

[`Project1/BankingManagementSystem`](Project1/BankingManagementSystem) is a console application for managing customers, accounts and money transfers, with all data stored in MySQL.

**Built with:** Java 17, JDBC, MySQL, Maven, JUnit 5, JaCoCo

### What it does

- Creates customers, and opens savings or current accounts with unique 12-digit numbers
- Handles deposits, withdrawals and transfers between accounts
- Shows balances and transaction history, with totals for each transaction type

### How it is built

- **Transfers are all or nothing.** Both balance changes and both history records are saved in one database transaction. If any step fails, everything is rolled back.
- **Balances are protected from simultaneous changes.** Account rows are locked with `SELECT ... FOR UPDATE` while money is moving.
- **SQL values are parameterized.** Every value goes through a `PreparedStatement`, which guards against SQL injection.
- **Money uses `BigDecimal`**, with matching `DECIMAL(12,2)` columns, to avoid rounding errors.
- **Errors are specific.** Custom exceptions cover invalid accounts and insufficient balances, and activity is written to a log file.

The [schema](Project1/BankingManagementSystem/schema.sql) has three related tables: `customers`, `accounts` and `transactions`.

### Run it

You need Java 17 or later, Maven and a running MySQL server.

1. Open a terminal in `Project1/BankingManagementSystem`.
2. Create the database by running `schema.sql` in MySQL.
3. Create a folder named `resources`, and in it a file named `db.properties` with your own MySQL login:

   ```
   db.url=jdbc:mysql://localhost:3306/banking_db
   db.username=your-username
   db.password=your-password
   ```

4. Start the application:

   ```bash
   mvn compile exec:java -Dexec.mainClass=com.banking.Main
   ```

### Tests

```bash
mvn test
```

The 27 JUnit tests cover input validation, the model classes and account number generation, and they need no database. JaCoCo writes a coverage report to `target/site/jacoco/index.html`. The database operations are not covered by automated tests yet.

## Weekly labs

| Topic | Work | What it practices |
|---|---|---|
| Prompt engineering | [Week 1](Week1), [Week 2, Day 1](Week2/Day1) | Prompt types, prompt injection, redacting personal data |
| Java | [Vehicle Rental](Week2/Day3/Vehicle-Rental) | Inheritance, polymorphism, console input |
| Java | [Student Result Portal](Week2/Day4/Student-Result-Portal) | Exception handling, custom exceptions |
| MongoDB | [Online Store Database](mongodb) | Queries, updates, aggregation |
| Code review | [Code smells](Week5/Day1/code-smells.md) | Ranked review of the banking project's design |
| HTML and CSS | [Employee form](Week5/Day2/Employee-Form) | Form structure and styling |
| JavaScript | [Basics](Week5/Day3/js-assignment1), [to-do app](Week5/Day4/todo-app.html) | Functions, arrays, DOM events |
| JavaScript | [Async assignment](Week5/Day%205/Assignment2) | Promises, `async`/`await`, parallel API requests |
| TypeScript | [Classes and enums](Week6/Day1), [types and generics](Week6/Day2) | Classes, generics, utility types |
| Problem solving | [Coding challenge log](Week6/coding-challenge-log.md) | 27 HackerRank problems solved in Java as of December 18, 2026 |
