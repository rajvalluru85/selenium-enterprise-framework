# Architecture

## Principles

1. **Tests state intent.** A test reads as a user journey. Locators and waits live in page objects.
2. **One place for synchronization.** `BasePage` owns every wait, so tests stay free of timing logic.
3. **Isolation per test.** Each test method gets a fresh browser, owned by the current thread.
4. **Same code, any target.** Local browser or Selenium Grid is a configuration choice, not a code change.
5. **Evidence on failure.** A listener captures a screenshot for every failed test.

## Test lifecycle

```mermaid
sequenceDiagram
  participant T as TestNG thread
  participant B as BaseTest
  participant F as DriverFactory
  participant D as WebDriver
  T->>B: @BeforeMethod
  B->>F: start()
  F->>D: create local or remote driver
  F-->>B: stored in ThreadLocal
  T->>D: test steps via page objects
  T->>B: @AfterMethod
  B->>F: quit()
  F->>D: quit and remove from ThreadLocal
```

## Conventions

- Page actions return the page the user lands on, so tests chain naturally.
- Assertions stay in tests, not in page objects.
- Locators use `data-test` attributes through one helper, `testId`.
- Test data are immutable records; nothing mutable is shared between threads.

## Extending

Add a page class in `src/main/java/.../pages` extending `BasePage`, return it from the action that navigates to it, and use it from a test class extending `BaseTest`.
