# ParaBank UI Tests

A Java UI test automation framework for ParaBank, Parasoft's demo banking application. It uses Selenium WebDriver with Cucumber BDD and TestNG, a Page Object Model, and Maven.

## Tech stack

- Java 21
- Selenium WebDriver
- Cucumber BDD
- TestNG
- Maven
- Docker-hosted ParaBank as the application under test

## What this framework demonstrates

- Page Object Model for reusable UI automation
- ThreadLocal WebDriver factory for future parallel execution support
- Config reader with Maven/system property overrides
- Config-driven test users and generated data helpers
- Scenario context for sharing runtime data between Cucumber steps
- Cucumber, Surefire, and JUnit XML reporting

## Test coverage

| Feature | Covers |
| --- | --- |
| `homepage/smoke.feature` | The ParaBank home page loads and shows the login panel |
| `auth/auth.feature` | A new customer can register; a registered user can log in |
| `account_services.feature` | A logged-in customer opens a new checking account |
| `e2e_banking_journey.feature` | Login, account overview, then the full open-account journey in the portal |

## Project structure

```text
src/main/java/factory/DriverFactory.java       ThreadLocal WebDriver management
src/main/java/pages/                           Page Object Model classes
src/main/java/models/Customer.java             Customer test data model
src/main/java/utils/ConfigReader.java          Configuration and system property reader
src/main/java/utils/ScenarioContext.java       Scenario-level runtime state
src/main/java/utils/TestDataFactory.java       Test data generation
src/test/java/com/parabank/Runner/             Cucumber TestNG runner
src/test/java/com/parabank/stepdefinitions/    Cucumber step definitions
src/test/resources/features/                   Cucumber feature files
```

## Prerequisites

ParaBank should be running locally through Docker:

```bash
docker start parabank
curl -I http://localhost:8080/parabank/index.htm
```

The UI is served at `http://localhost:8080/parabank`.

## Run tests

Headless Chrome:

```bash
mvn clean test -Dheadless=true -Dbrowser=chrome
```

Visible Chrome:

```bash
mvn clean test -Dheadless=false -Dbrowser=chrome
```

## Reports

After execution:

```text
target/cucumber-reports.html
target/cucumber.json
target/cucumber.xml
target/surefire-reports/
logs/
```
