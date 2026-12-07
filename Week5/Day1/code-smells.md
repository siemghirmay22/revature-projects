![alt text](image-1.png)

Ranked Code Smells

	1. High: Static `BankOperations` coupled directly to `BankingOperations`
	2. Main uses private static final BankOperations bank = new BankingOperations();.
	3. This hides the concrete implementation inside the UI and makes testing or changing the data-access implementation difficult.
	4. High: Menu logic and database/exception handling are concentrated in `Main`
	5. Main mixes console interaction, control flow, validation, and presentation.
	6. A change to the menu, input behavior, or business operation requires modifying a presentation class.
	7. High: Missing transaction boundaries for money operations
	8. Deposit, withdrawal, and future transfer operations can leave database changes inconsistent if JDBC operations fail halfway through.
	9. Transfers should be a single atomic transaction with both debit and credit performed together.
	10. High: Interface design may be unintentionally exposing overloaded operations
	11. deposit(accountNumber, amount) and deposit(accountNumber, amount, reference) represent two variants of the same operation.
	12. The reference-based overload implies transaction logging or metadata behavior that should be explicit and consistently implemented.
	13. Medium: Currency uses `BigDecimal`, but precision and validation are unclear
	14. BigDecimal is appropriate, but the implementation must enforce:
		•  Positive values
		•  Scale, for example two decimal places
		•  Rejection of NaN or negative values
		•  No floating-point conversion

	15. readAmount() should validate and normalize values before reaching the domain/operations layer.
	16. Medium: Database exceptions leak through the interface
	17. Every banking method declares SQLException.
	18. This couples application-level code to JDBC and leaks infrastructure concerns into the public API.
	19. It would be better to convert JDBC failures into application or repository exceptions.
	20. Medium: Validation is inconsistent across layers
	21. Account type validation exists in Main, while account and amount validation may occur elsewhere.
	22. Rules should be enforced in the business/domain layer rather than solely in console code.
	23. Medium: `getBalance()` is repeated after a successful write
	24. Deposit and withdrawal call the write operation and then another database query for getBalance().
	25. This extra query is unnecessary if the write operation returns the updated balance, and it can expose a stale or inconsistent result.
	26. Medium: Return codes and domain objects use inconsistent models
	27. createCustomer() returns an integer ID.
	28. createAccount() returns an Account.
	29. Other operations use void plus exceptions.
	30. A clear operation/result model would improve consistency and API understanding.
	31. Medium: “Coming soon” features are placeholders in the main menu
		•  Transfer and transaction history are not implemented.
		•  Their menu entries create dead/unfinished functionality and may confuse users or tests.

	32. Low–Medium: Generic `IllegalArgumentException` may obscure domain violations
		•  Illegal account type and invalid values may be represented by generic runtime exceptions.
		•  Domain-specific exceptions would communicate validation failures more clearly.

	33. Low: Database configuration is resolved only at runtime
		•  DBConnection requires /db.properties to exist on the classpath.
		•  Missing configuration causes a runtime SQLException rather than a startup/configuration error.

	34. Low: Console I/O may be reusable but has no abstraction
		•  Main depends directly on InputUtility static methods.
		•  This makes menu behavior difficult to test independently.

	35. Low: Catching exceptions at the switch level allows local recovery
		•  The loop continues after errors, but each operation can leave it unclear where input ends and database exceptions begin.
		•  Centralized error handling can improve consistency, but this is not currently a serious architectural problem.

	36. Low: `findCustomer()` may return `null`
		•  If the implementation represents missing customers as null, viewCustomer() dereferences it and can throw NullPointerException.
		•  A not-found exception or Optional<Customer> would make this behavior explicit.

	37. Low: Resource handling is likely to be inconsistent outside `DBConnection`
		•  DBConnection closes only the property stream correctly.
		•  JDBC Connection, Statement, PreparedStatement, and ResultSet usage in implementations must use try-with-resources and avoid connection leaks.

	38. Low: Public static `display()` in `Main` context is unrelated
		•  It does not appear to affect the banking flow, but it may indicate a leftover or mixed responsibility if present in the implementation.