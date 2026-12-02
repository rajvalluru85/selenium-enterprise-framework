# ADR 0002: Run against a local browser or Selenium Grid from the same code

**Status:** Accepted

## Context

Developers want fast local runs. CI and teams with many browser and OS combinations need a scalable, shared execution layer.

## Decision

`DriverFactory` builds browser options once. If `gridUrl` is empty it starts a local driver; otherwise it creates a `RemoteWebDriver` against that URL. A `docker-compose.yml` provides a local Grid with Chrome and Firefox nodes.

## Consequences

- No code change is needed to move a suite from a laptop to a Grid.
- Teams that already run a central Grid can reuse it by passing its URL.
- This is the Selenium counterpart of Playwright's built-in projects; the trade-offs are compared in the [Playwright framework's ADR 0001](https://github.com/rajvalluru85/playwright-enterprise-framework/blob/main/docs/adr/0001-playwright-for-web-ui-automation.md).
