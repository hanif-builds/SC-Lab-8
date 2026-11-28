# SC-Lab-8: Software Maintenance

**Course:** Software Construction (Fall 2026), UET Abbottabad Campus
**Instructor:** Engr. Rizwan Shah
**Author:** Hanif Ullah

This lab practises removing code smells, building a defensive (fail-fast) domain model, adding
diagnostic tracing, and writing an automated JUnit 5 test.

## Project structure (Maven)

```
pom.xml
src/main/java/
├── task1/                  Lab Task 1 - Refactoring legacy code
│   ├── legacy/             The provided ReportManager and an EmailClient stand-in (the "before")
│   ├── ReportManager.java  Refactored class (the "after")
│   ├── ReportFormatter.java, PdfFormatter.java, CsvFormatter.java
│   ├── Notifier.java, EmailNotifier.java
│   └── Main.java
├── task2/                  Lab Task 2 - Fail-fast and immutable boundaries
│   ├── BankTransfer.java   (a Java record)
│   └── Main.java
├── task3/                  Lab Task 3 - Structured tracing (simulated SLF4J MDC)
│   ├── TraceContext.java, PaymentProcessor.java
│   └── Main.java
└── task4/                  Lab Task 3 (second) - Automated quality gate
    ├── DiscountPolicy.java, VipDiscount.java
    ├── OrderRepository.java, OrderService.java
    └── Main.java
src/test/java/task4/
└── OrderServiceTest.java   JUnit 5 test
```

## Task descriptions

### Lab Task 1 - Refactoring Legacy Code (Smell Removal)
The legacy `ReportManager` has four smells. Each one is fixed in the refactored class:

| # | Smell | Fix |
|---|-------|-----|
| 1 | `output += ...` inside a loop | `String.join(",", data)` |
| 2 | `type.equals(...)` throws `NullPointerException` when `type` is null | Null-safe map lookup of the formatter |
| 3 | Hard-coded `PDF` / `CSV` if-else chain | `ReportFormatter` interface with `PdfFormatter` and `CsvFormatter` |
| 4 | Static `EmailClient.sendStatic(...)` that cannot be tested | `Notifier` interface injected through the constructor |

### Lab Task 2 - Fail-Fast and Immutable Boundaries
`BankTransfer` is a record with `fromAccount`, `toAccount` and `amount` (`BigDecimal`). Its constructor uses
`Objects.requireNonNull` and rejects an amount that is not strictly positive, so an invalid transfer can never exist.
`Main` shows a valid transfer and three invalid ones, printing the stack trace of each.

### Lab Task 3 - Structured Tracing (SLF4J MDC)
`PaymentProcessor.charge(txId, amount)` puts the transaction id into a `TraceContext` (a `ThreadLocal`, imitating
SLF4J's MDC), prints `[TraceID: ...] Processing payment...`, and clears the context in a `finally` block,
printing `Context Cleared`, even when the payment fails.

### Lab Task 3 (second) - The Automated Quality Gate (JUnit 5)
`OrderServiceTest` contains `calculateTotal_appliesVipDiscount_withoutTouchingDatabase()` written in
Arrange-Act-Assert style. It uses a fake `OrderRepository` to prove that `calculateTotal` applies the VIP
discount and never touches the database.

## How to run

### In NetBeans
1. File -> Open Project -> select the folder that contains `pom.xml`.
2. To run a task: expand **Source Packages**, right-click `Main.java` in `task1`, `task2`, `task3` or `task4`, and choose **Run File**.
3. To run the JUnit tests: right-click the project and choose **Test** (or open `OrderServiceTest.java`, right-click and choose **Test File**).

### From the command line (JDK 17+ and Maven)
```
mvn test
mvn compile
java -cp target/classes task1.Main
java -cp target/classes task2.Main
java -cp target/classes task3.Main
java -cp target/classes task4.Main
```
