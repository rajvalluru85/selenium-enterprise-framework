# ADR 0001: Thread-safe driver management with a ThreadLocal factory

**Status:** Accepted

## Context

A WebDriver instance is not thread-safe. Sharing one driver, or storing it in a static field, breaks as soon as tests run in parallel.

## Decision

`DriverFactory` keeps one WebDriver per thread in a `ThreadLocal`. `BaseTest` starts a driver before each test method and always quits it afterwards. Page objects receive the driver through their constructors.

## Consequences

- TestNG can run methods in parallel with no shared browser state.
- Quitting in an always-run teardown prevents leaked browser processes after failures.
- Page objects stay free of static access, so they are easy to read and reuse.
- Each test pays browser start-up cost. That is the price of full isolation; Selenium Grid and parallelism offset it.
