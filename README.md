# Lab Task 08 – Software Maintenance

**Course:** Software Construction  
**Class:** 5th Semester, Software Engineering  
**University:** University of Engineering and Technology, Abbottabad Campus  
**Semester:** Fall 2026  
**Instructor:** Engr. Rizwan Shah  
**Student:** Mudassar

---

## Objective

Practice identifying code smells, refactoring legacy logic into maintainable patterns, and implementing diagnostic observability features.

## Tech Stack

- Java 17
- Maven
- JUnit 5 (Jupiter)
- NetBeans IDE

## Project Structure

```
Lab9-SoftwareMaintenance/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/uet/lab/
    │   ├── task1/    Refactoring legacy code
    │   ├── task2/    Fail-fast immutable BankTransfer
    │   ├── task3/    Part A: Structured tracing (MDC simulation)
    │   └── task3b/   Part B: OrderService (JUnit target)
    └── test/java/com/uet/lab/task3b/
        └── OrderServiceTest.java
```

---

## Task Descriptions

### Task 1 – Refactoring Legacy Code (Smell Removal)

Refactored the legacy `ReportManager` to remove four maintainability anti-patterns:

| # | Smell | Fix |
|---|-------|-----|
| 1 | String concatenation inside a loop | Replaced with `String.join(",", data)` |
| 2 | `NullPointerException` risk on `type.equals(...)` | Null/blank validation, throws a clear `IllegalArgumentException` |
| 3 | Hardcoded PDF/CSV `if / else if` chain | Extracted a `ReportFormatter` interface with `PdfReportFormatter` and `CsvReportFormatter` |
| 4 | Static, untestable `EmailClient` dependency | Injected a `Notifier` interface through the constructor |

The original code is kept in `LegacyReportManager.java` for comparison.

### Task 2 – Fail-Fast and Immutable Boundaries

`BankTransfer` is a Java `record` with `fromAccount`, `toAccount` and `amount` (`BigDecimal`). The compact constructor uses `Objects.requireNonNull` and rejects any amount that is not strictly positive. `Main` demonstrates a valid transfer, a negative amount, a null account and a zero amount, printing the immediate exception stack traces.

### Task 3 – Structured Tracing and the Automated Quality Gate

**Part A – Structured Tracing (SLF4J MDC)**  
`PaymentProcessor.charge(String txId, double amount)` simulates MDC trace tracking by printing `[TraceID: <txId>] Processing payment...`. A `try-finally` block always prints `Context Cleared`, even when the payment fails, so the trace context never leaks to the next request on the same thread.

**Part B – The Automated Quality Gate (JUnit 5)**  
`OrderService` calculates an order total and applies a VIP discount through the `VipDiscount` interface. `OrderServiceTest` contains the Arrange-Act-Assert test:

```
calculateTotal_appliesVipDiscount_withoutTouchingDatabase()
```

A fake `OrderRepository` throws an error if the database is touched, which proves the calculation is isolated. A second test checks that non-VIP customers pay full price.

---

## How to Run

### In NetBeans

1. **File → Open Project**, then select the `Lab9-SoftwareMaintenance` folder.
2. To run a task, open its `Main.java` and press **Shift + F6** (Run File):
   - `com.uet.lab.task1.Main`
   - `com.uet.lab.task2.Main`
   - `com.uet.lab.task3.Main` (Part A)
   - `com.uet.lab.task3b.Main` (Part B)
3. To run the JUnit tests, right-click the project and choose **Test** (Alt + F6).

### From the terminal

```bash
mvn compile
java -cp target/classes com.uet.lab.task1.Main
java -cp target/classes com.uet.lab.task2.Main
java -cp target/classes com.uet.lab.task3.Main
java -cp target/classes com.uet.lab.task3b.Main

mvn test
```

## Expected Output (summary)

- **Task 1:** PDF and CSV reports are printed, an email is sent for PDF, and null and unsupported types are caught cleanly.
- **Task 2:** The valid transfer is created; the invalid ones throw `IllegalArgumentException` or `NullPointerException` immediately.
- **Task 3 Part A:** All lines are tagged with `[TraceID: ...]` and end with `Context Cleared`.
- **Task 3 Part B:** `Tests run: 2, Failures: 0, Errors: 0`.
