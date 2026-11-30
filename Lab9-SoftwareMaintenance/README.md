# Lab 08 – Software Maintenance (Software Construction, Fall 2026)

University of Engineering and Technology, Abbottabad Campus  
Class: 5th Semester Software Engineering

Maven project (Java 17, JUnit 5). Open in NetBeans via **File → Open Project**.

## Tasks

| Task | Package | Description |
|------|---------|-------------|
| 1 | `com.uet.lab.task1` | Refactor legacy `ReportManager`: `String.join`, null-safe type check, `ReportFormatter` strategy interface, constructor-injected `Notifier`. Original kept in `LegacyReportManager`. |
| 2 | `com.uet.lab.task2` | `BankTransfer` record with fail-fast guard clauses (`Objects.requireNonNull`, amount > 0). |
| 3 | `com.uet.lab.task3` | `PaymentProcessor` simulating SLF4J MDC trace IDs with a `try-finally` that clears the context. |
| 4 | `com.uet.lab.task4` | `OrderService` + JUnit 5 test `calculateTotal_appliesVipDiscount_withoutTouchingDatabase()` (Arrange-Act-Assert). |

## How to run

Each task has its own `Main`. In NetBeans: right-click `Main.java` → **Run File** (Shift+F6).

Or from a terminal:

```bash
mvn compile
java -cp target/classes com.uet.lab.task1.Main
java -cp target/classes com.uet.lab.task2.Main
java -cp target/classes com.uet.lab.task3.Main
java -cp target/classes com.uet.lab.task4.Main
```

## Run the tests

NetBeans: right-click the project → **Test** (Alt+F6), or `mvn test`.
