# ParaBank UI Tests

![CI](https://github.com/podshobosh/parabank-ui-tests/actions/workflows/ci.yml/badge.svg)

A Java UI test automation framework for ParaBank, Parasoft's demo banking application. It uses Selenium WebDriver with Cucumber BDD and TestNG, a Page Object Model, and Maven.

## Tech stack

- Java 21
- Selenium WebDriver
- Cucumber BDD with PicoContainer dependency injection
- TestNG
- Maven
- Allure and Extent reports
- GitHub Actions for CI
- Docker-hosted ParaBank as the application under test

## What this framework demonstrates

- Page Object Model with a `BasePage`. Pages expose actions and questions, never raw `WebElement`s
- ThreadLocal WebDriver factory, one browser per thread, so scenarios run in parallel
- Per-scenario `TestContext` injected into step definitions, so no data leaks between scenarios
- Config reader with Maven/system property overrides
- Config-driven test users and generated test data (unique usernames per scenario)
- Failure screenshots attached to the Allure and Extent reports
- Opt-in debug aids (element highlighting and slow motion), off by default so CI stays fast
- A CI pipeline that starts and seeds ParaBank, runs the suite headless and uploads the reports

## Test coverage

| Feature | Covers |
| --- | --- |
| `homepage/smoke.feature` | The ParaBank home page loads and shows the login panel |
| `auth/auth.feature` | A new customer can register; a registered user can log in |
| `account_services.feature` | A logged-in customer opens a new checking account |
| `e2e_banking_journey.feature` | Login, account overview, then the full open-account journey in the portal |

## Project structure

```text
src/main/java/com/parabank/factory/        ThreadLocal WebDriver management
src/main/java/com/parabank/pages/          Page Object Model (BasePage, HomePage, RegisterPage, AccountPage)
src/main/java/com/parabank/models/         Test data models
src/main/java/com/parabank/utils/          Config reader, waits, logging, screenshots, test data factory
src/test/java/com/parabank/context/        TestContext, the per-scenario state shared between steps
src/test/java/com/parabank/hooks/          Browser start/stop and reporting hooks
src/test/java/com/parabank/runners/        Cucumber TestNG runner (parallel data provider)
src/test/java/com/parabank/stepdefinitions/ Cucumber step definitions
src/test/resources/features/               Cucumber feature files
.github/workflows/ci.yml                   GitHub Actions workflow
```

## Prerequisites

ParaBank should be running locally through Docker:

```bash
docker start parabank
curl -I http://localhost:8080/parabank/index.htm
```

The UI is served at `http://localhost:8080/parabank`. A fresh ParaBank has no demo data, so seed it once if the login scenarios fail:

```bash
curl -X POST http://localhost:8080/parabank/services/bank/initializeDB
```

## Run tests

Headless Chrome (the default):

```bash
mvn clean test
```

Visible Chrome:

```bash
mvn clean test -Dheadless=false -Dbrowser=chrome
```

### Parallel execution

Scenarios run in parallel on 3 threads by default (`<threads>` in `pom.xml`). Override it from the command line:

```bash
mvn clean test -Dthreads=1   # serial, easiest to debug
mvn clean test -Dthreads=5
```

### Debugging a test visibly

Two opt-in flags help while writing a test. Both are off in the committed config, so CI never pays for them:

```bash
mvn test -Dheadless=false -Dhighlight.enabled=true -Dslowmo.ms=2000 -Dthreads=1
```

- `highlight.enabled=true` draws a red outline on the element being used.
- `slowmo.ms=2000` pauses 2 seconds after the typed fields so you can see what happened.

## Reports

After a run:

```text
target/allure-results/          raw Allure results
Reports/SparkReport.html        Extent report
target/cucumber-reports.html    Cucumber HTML report
target/cucumber.json
target/cucumber.xml
target/surefire-reports/
logs/
```

Allure needs a second step to turn the results into HTML. This builds one self-contained `index.html` you can open or send:

```bash
allure generate target/allure-results --clean --single-file -o target/allure-report
open target/allure-report/index.html
```

Or serve it locally during development:

```bash
allure serve target/allure-results
```

A failed scenario carries a screenshot, in both the Allure and the Extent report.

## Continuous integration

`.github/workflows/ci.yml` runs on every push and pull request to `main`, and on manual dispatch. A newer push to the same branch cancels the run that is still going.

1. Starts ParaBank in Docker (a pinned image digest, so a moving `latest` tag cannot break the suite) and waits for it to accept connections.
2. Seeds the demo database, retrying until the data endpoint returns 200.
3. Installs the Allure CLI.
4. Runs `mvn -B test -Dheadless=true -Dthreads=2` on headless Chrome.
5. Builds the Allure single-file report.
6. Uploads the reports (Allure report and results, the Extent report, Cucumber HTML/JSON/XML, surefire reports and `logs/`) as the `ui-test-reports` artifact, kept for 14 days, even when tests fail.

To read a run's report, open the run in the repository's **Actions** tab, download `ui-test-reports` from the **Artifacts** section and open `target/allure-report/index.html`.

The Allure report is not published to GitHub Pages: Pages on a private repository needs a paid plan, so the artifact is the delivery route.
