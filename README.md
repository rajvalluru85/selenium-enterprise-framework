# Selenium Enterprise Framework

[![CI](https://github.com/rajvalluru85/selenium-enterprise-framework/actions/workflows/ci.yml/badge.svg)](https://github.com/rajvalluru85/selenium-enterprise-framework/actions/workflows/ci.yml)

A reference Selenium 4 + Java + TestNG test architecture, built from 13+ years of designing automation for regulated banking and payments platforms. It targets the public [SauceDemo](https://www.saucedemo.com) site so the focus stays on **structure**, not the app under test.

The companion [Playwright framework](https://github.com/rajvalluru85/playwright-enterprise-framework) implements the same scenarios, so the two approaches can be compared directly.

## Architecture

```mermaid
flowchart LR
  Tests[TestNG tests] --> Base[BaseTest]
  Base --> Factory[DriverFactory<br/>ThreadLocal WebDriver]
  Tests --> Pages[Page objects]
  Pages --> BasePage[BasePage<br/>explicit waits]
  Factory --> Local[Local browser]
  Factory --> Grid[Selenium Grid]
  Config[Config<br/>-D props / env] --> Factory
```

| Layer | Location | Responsibility |
|---|---|---|
| Tests | `src/test/java/.../tests` | Intent only: no locators, no waits |
| Test base and listener | `src/test/java/.../base`, `.../listeners` | Driver lifecycle, screenshot on failure |
| Page objects | `src/main/java/.../pages` | Locators and user actions; actions return the next page |
| Driver factory | `src/main/java/.../driver` | Thread-safe driver creation, local or Grid |
| Config | `src/main/java/.../config` | Browser, headless, base URL, grid URL, timeout |
| Test data | `src/main/java/.../data` | Immutable records for credentials and customers |

Design decisions are recorded in [`docs/adr/`](docs/adr) and summarized in [`docs/ARCHITECTURE.md`](docs/ARCHITECTURE.md).

## What it demonstrates

- **Thread-safe parallel runs**: one `ThreadLocal<WebDriver>` per test thread, TestNG `parallel="methods"`
- **Explicit, condition-based waits** in one place (`BasePage`), no `Thread.sleep`
- **Fluent page objects** whose actions return the page the user lands on
- **Local or Grid execution** from the same code, switched by `-DgridUrl`
- **Selenium Grid in Docker** via `docker-compose.yml` (Chrome and Firefox nodes)
- **Failure evidence**: a TestNG listener saves a screenshot for every failed test
- **CI**: GitHub Actions browser matrix, plus a parameterized `Jenkinsfile`

## Getting started

Requires JDK 17+ and Maven. Selenium Manager downloads the matching browser driver automatically.

```bash
mvn test                                      # Chrome, headed
mvn test -Dbrowser=firefox -Dheadless=true    # Firefox, headless

docker compose up -d                          # start a local Grid
mvn test -DgridUrl=http://localhost:4444      # run against the Grid
```

| Property | Default | Meaning |
|---|---|---|
| `browser` | `chrome` | `chrome`, `firefox` or `edge` |
| `headless` | `false` | Run without a visible window |
| `baseUrl` | `https://www.saucedemo.com` | Application under test |
| `gridUrl` | empty | Remote Grid endpoint; empty runs a local browser |
| `timeoutSeconds` | `10` | Explicit wait timeout |

## Roadmap

- Allure reporting
- Cucumber BDD layer
- Grid-based job in CI
- Retry analyzer with flaky-test reporting

## License

MIT
