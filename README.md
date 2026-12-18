# ParaBank Test Automation

[![ParaBank UI tests](https://github.com/IndranilPalit24/ParabankTestAutomation/actions/workflows/ci.yml/badge.svg)](https://github.com/IndranilPalit24/ParabankTestAutomation/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17-blue)
![Playwright](https://img.shields.io/badge/Playwright-1.65.1-2EAD33)
![Cucumber](https://img.shields.io/badge/Cucumber-7.34.9-23D96C)
![TestNG](https://img.shields.io/badge/TestNG-7.12.0-orange)

End-to-end UI test automation for the [ParaBank](https://parabank.parasoft.com/parabank/index.htm) demo banking application, built with **Playwright for Java**, **Cucumber (BDD)** and **TestNG**, run on **GitHub Actions**, and extended with an **AI-assisted test generation pipeline** (Claude Code agents + Playwright MCP) that writes new tests in the framework's own coding standards.

---

## Table of contents

- [Highlights](#highlights)
- [Tech stack](#tech-stack)
- [How a test runs](#how-a-test-runs)
- [Project structure](#project-structure)
- [Test coverage](#test-coverage)
- [Getting started](#getting-started)
- [Running the tests](#running-the-tests)
- [Reports and traces](#reports-and-traces)
- [Continuous integration](#continuous-integration)
- [AI-assisted test generation](#ai-assisted-test-generation)
- [Code quality and conventions](#code-quality-and-conventions)
- [Known issues](#known-issues)
- [Roadmap](#roadmap)

---

## Highlights

- **BDD with Cucumber**: business-readable feature files, one per module, tagged by type (`@smoke`, `@sanity`, `@regression`), outcome (`@positive`, `@negative`) and test-case ID.
- **Page Object Model**: one page class per screen; locators live only in page classes, assertions only in `@Then` steps.
- **Thread-safe Playwright**: `ThreadLocal` browser, context and page management.
- **No hard waits**: only condition-based Playwright waits (`waitFor`, `waitForURL`, auto-wait); `Thread.sleep` is blocked by Checkstyle.
- **Configurable runs**: browser, headless mode, timeout and tracing come from `config.properties` and can be overridden from the command line.
- **Batched execution**: scenarios split into TestNG batches of at most four, selectable at run time.
- **Playwright traces** per scenario for step-by-step debugging.
- **CI on GitHub Actions**: Checkstyle gate, batch matrix, nightly schedule, manual runs with browser choice, and uploaded evidence.
- **AI pipeline**: plain-English steps in, a reviewed feature + step definitions + page class out, following the project's rules.

## Tech stack

| Area | Tools |
|---|---|
| Language / build | Java 17, Maven |
| Browser automation | Playwright for Java 1.65.1 |
| BDD | Cucumber 7.34.9 (Gherkin) |
| Test runner | TestNG 7.12.0, Maven Surefire |
| API (in progress) | REST Assured 5.5.6 |
| Test data (in progress) | Apache POI 5.4.1 (Excel) |
| Code quality | Checkstyle (custom rules matching the project style) |
| CI/CD | GitHub Actions |
| AI tooling | Claude Code (sub-agents, skills), Playwright MCP |

## How a test runs

```
testngN.xml  ─►  BatchNRunner (Cucumber options: features, glue, tags)
                    │
                    ▼
            *.feature (Gherkin scenario)
                    │
                    ▼
            Hooks @Before  ─►  PlaywrightManager starts browser / context / page (+ trace)
                    │
                    ▼
            Step definitions  ─►  Page classes  ─►  Playwright  ─►  ParaBank
                    │
                    ▼
            Hooks @After   ─►  save trace, close browser
```

1. Maven Surefire starts the TestNG suite chosen with `-DsuiteXmlFile` (default `testng.xml`).
2. The runner selects scenarios by feature path and tag.
3. `Hooks` opens the browser using `ConfigurationManager` settings and starts tracing if enabled.
4. Each Gherkin line maps to one step-definition method, which calls page-class methods.
5. Page classes hold the locators and waits; step definitions hold the assertions.
6. After each scenario the trace is saved to `traces/` and the browser is closed.

## Project structure

```
ParaBankTestAutomation/
├── src/main/java/
│   ├── ConfigManager/ConfigurationManager.java   # reads config.properties, -D overrides
│   ├── DriverManager/PlaywrightManager.java      # ThreadLocal Playwright/Browser/Context/Page
│   ├── Hooks/Hooks.java                          # browser setup, tracing, teardown
│   └── Utils/                                    # navigation helper, Excel reader
├── src/test/java/
│   ├── Pages/<Name>Page/                         # page objects (locators + actions)
│   ├── StepDefn/<Name>PageStepDefn/              # step definitions per feature
│   ├── StepDefn/CommonSteps/                     # shared Background and cross-feature steps
│   ├── Runners/<Name>PageRunner/                 # one runner per feature
│   ├── Runners/Batch<N>Runner/                   # one runner per TestNG batch
│   └── APIManager/                               # REST Assured base specification
├── src/test/resources/features/                  # Gherkin feature files
├── testng.xml                                    # default suite: runs testng1..11.xml
├── testng1.xml … testng11.xml, testng-all.xml     # batch suites
├── config/checkstyle.xml                         # coding-style rules
├── .github/workflows/ci.yml                      # CI pipeline
├── requirements/  docs/app-map/  reports/review/ # AI pipeline inputs and outputs
├── .claude/  AGENTS.md  CLAUDE.md  .mcp.json     # AI agent configuration
└── ParaBank UI test cases.xlsx                   # manual test-case catalogue
```

## Test coverage

10 feature files, 18 automated scenarios.

| Module | Feature file |
|---|---|
| Login | `login.feature` |
| Accounts Overview | `accounts-overview.feature` |
| Account Activity | `account-activity.feature` |
| Open New Account | `open-account.feature` |
| Transfer Funds | `transfer-funds.feature` |
| Bill Pay | `bill-pay.feature` |
| Find Transactions | `find-transactions.feature` |
| Request Loan | `request-loan.feature` |
| Update Contact Info | `update-contact-info.feature` |
| Navigation | `navigation.feature` |

**Tags**

| Tag | Meaning |
|---|---|
| `@smoke` / `@sanity` / `@regression` | Test type |
| `@positive` / `@negative` | Expected outcome |
| `@TC<nn>` | Test-case ID in `ParaBank UI test cases.xlsx` |
| `@testng<N>` | TestNG batch (max 4 scenarios per batch) |
| `@knownDefect` | Asserts correct behaviour for a known ParaBank bug; excluded from CI by default |

The full manual catalogue (30 detailed test cases, an 80-scenario backlog and the defects found during exploratory testing) is in `ParaBank UI test cases.xlsx`.

## Getting started

### Prerequisites

- JDK 17+
- Maven 3.9+
- A ParaBank test user, registered at <https://parabank.parasoft.com/parabank/register.htm>

> ParaBank is a shared public demo whose database is reset from time to time. If login starts failing, register the test user again.

### Setup

```bash
git clone https://github.com/IndranilPalit24/ParabankTestAutomation.git
cd ParabankTestAutomation
```

Create `config.properties` in the project root (it is git-ignored and must never be committed):

```properties
browser=chrome
headless=false
QAURL=https://parabank.parasoft.com/parabank/index.htm
APIURL=https://parabank.parasoft.com/parabank/services/bank
username=<your ParaBank test username>
password=<your ParaBank test password>
timeout=30000
trace=false
```

Install the Playwright browser once:

```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chrome"
```

## Running the tests

| Goal | Command |
|---|---|
| All feature runners | `mvn test` |
| One batch | `mvn test -DsuiteXmlFile=testng1.xml` |
| All batches | `mvn test -DsuiteXmlFile=testng-all.xml` |
| One feature | `mvn test -Dtest=TransferFundsPageRunner` |
| Smoke only | `mvn test -Dcucumber.filter.tags="@smoke"` |
| Skip known defects | `mvn test -Dcucumber.filter.tags="not @knownDefect"` |
| Headless / other browser | `mvn test -Dheadless=true -Dbrowser=firefox` |
| Check step binding (no browser) | `mvn test -Dtest=LoginPageRunner -Dcucumber.execution.dry-run=true` |
| Style check | `mvn -q validate` |

Any key in `config.properties` can be overridden with `-D<key>=<value>`.

## Reports and traces

- **Surefire / TestNG reports**: `target/surefire-reports/`
- **Playwright traces** (when `trace=true`): `traces/<Scenario_name>.zip`. Open one with

  ```bash
  mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="show-trace traces/<file>.zip"
  ```

  or drag the zip onto <https://trace.playwright.dev>.

## Continuous integration

`.github/workflows/ci.yml` runs on every pull request and push to `main`, on a weekday nightly schedule (one batch per slot), and manually from the **Actions** tab.

1. **Prepare**: runs Checkstyle and works out which batches contain scenarios.
2. **UI tests**: one matrix job per batch, run one at a time because all batches share one ParaBank account. Each job installs the browser, writes `config.properties` from repository settings, runs its `testngN.xml` headless with tracing on, fails if zero tests ran, uploads reports and traces as artifacts, and deletes the config file.
3. **Gate**: passes only if every batch passed.

Manual runs let you choose the browser (`chrome`, `firefox`, `msedge`), a single batch or all, and whether to include `@knownDefect` scenarios.

**Required repository settings**

| Type | Name |
|---|---|
| Variable | `QA_URL`, `API_URL` |
| Secret | `PARABANK_USERNAME`, `PARABANK_PASSWORD` |

## AI-assisted test generation

New tests can be generated from plain-English steps with Claude Code, using rules and agents stored in this repository.

| Piece | File(s) | Role |
|---|---|---|
| Rulebook | `AGENTS.md`, `CLAUDE.md` | Build order, coding style, page/step rules, waits, locator priority, login and reuse rules, forbidden patterns |
| Browser access | `.mcp.json`, `playwright-mcp.config.json` | Playwright MCP, isolated profile, restricted to ParaBank |
| Explorer agent | `.claude/agents/AppExplorer.md` | Opens the real app, logs in, records locators, interactions and waits in `docs/app-map/` |
| Coder agent | `.claude/agents/BDDCoder.md` | Writes feature → step definitions → page class → runner, copying the Login reference implementation |
| Reviewer agent | `.claude/agents/CodeReviewer.md` | Read-only review against the rules; writes `reports/review/<feature>.md` ending in `VERDICT: PASS/FAIL` |
| Orchestrators | `.claude/skills/bddpipeline`, `.claude/skills/bdddiscover` | Run the pipeline: check steps → explore → generate → Checkstyle + compile → dry-run → run once → review |
| Prompt templates | `docs/prompts.md` | Standard formats for new features, discovery and corrections |
| Guardrails | `.claude/settings.json` | Maven allowed; `git commit` / `git push` blocked for the AI |

**Usage (in Claude Code, from the project root)**

```text
/bddpipeline
Feature: <name>
Page: <menu path>
@positive
Scenario: <title>
1. <one action per line>
Expect: <exact visible result>
```

or let the explorer propose scenarios for a page:

```text
/bdddiscover Transfer Funds
```

Generated code is checked by Checkstyle, a Cucumber dry-run, one real run and the reviewer agent before it is committed by a person.

## Code quality and conventions

- **Checkstyle** (`config/checkstyle.xml`) runs in the Maven `validate` phase and enforces the project style (`if(`, `){`, `x==null`, no unused imports, no tabs) and forbids hard waits.
- **Design rules** (`AGENTS.md`): no constructors in page classes, inline `private final Locator` fields, no assertions in pages, no locators or waits in step definitions, one Gherkin line = one action, no DI containers or base-page / page-manager classes.
- **Locator priority**: `getByRole` → `getByLabel` → `getByPlaceholder` → `getByText` → id → name → short scoped CSS; never XPath.
- **Formatting**: `.editorconfig` keeps IntelliJ formatting consistent with the style rules.

## Known issues

Found during exploratory testing of the ParaBank demo (not framework defects):

| Area | Behaviour |
|---|---|
| Transfer Funds | Empty or non-numeric amount shows a generic internal error instead of validation |
| Transfer Funds | Transfer above the available balance is accepted |
| Request Loan | Empty fields show a generic internal error |
| Session | Opening an account page after logout returns HTTP 500 |

These are covered by `@knownDefect` scenarios, which assert the correct behaviour and are excluded from CI runs by default.

## Roadmap

- [ ] API layer with REST Assured for test-data setup and balance verification (`ParaBankApi`)
- [ ] Excel-driven test data via Apache POI
- [ ] Remaining scenarios from the test-case catalogue (registration, forgot login, contact form, session)
- [ ] Pre-push hook that blocks pushes without a passing review
- [ ] HTML reporting (e.g. Allure)

---

*ParaBank is a demo application provided by Parasoft for testing purposes. This project is not affiliated with Parasoft.*
