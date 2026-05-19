---
title: Allure Reporting
parent: Reporting
nav_order: 1
---

# Allure Reporting

The framework generates [Allure](https://allurereport.org/) reports with screenshots on failure, step-by-step execution, and Jira ticket linking.

## Setup

Allure is configured in `pom.xml` via:
- `allure-cucumber7-jvm` plugin in `@CucumberOptions`
- AspectJ weaver agent for lifecycle events
- Maven Surefire system property for results directory

No additional installation needed -- Allure results are generated automatically on every test run.

## Viewing Reports

```bash
# Serve report locally (opens browser)
mvn allure:serve

# Generate static HTML report
mvn allure:report
# Output: target/site/allure-maven-plugin/
```

## Screenshots on Failure

The `@AfterStep` and `@After` hooks capture screenshots when a web scenario fails:

1. Takes PNG screenshot via Selenium
2. Converts to JPG (smaller file size)
3. Attaches to Allure report with scenario name

Screenshots appear in the Allure report under each failed step.

## Test ID / Jira Linking

Every test has an ID column in its Examples table that maps to a Jira ticket:

```gherkin
Given the test ID is "<ID>"
```

This calls `Allure.tms(id, id)` which creates a TMS link in the report.

### Configure Jira URL

In `pom.xml`, under `maven-surefire-plugin` > `systemPropertyVariables`:

```xml
<allure.link.tms.pattern>https://your-jira.atlassian.net/browse/{}</allure.link.tms.pattern>
```

The `{}` is replaced by the ID value. For example, `TEST-001` becomes a clickable link to `https://your-jira.atlassian.net/browse/TEST-001`.

## Environment Widget

The `EvidencesHelper.writeAllureEnvironmentFile()` method (called in `@BeforeAll`) creates `environment.properties` that populates the Allure "Environment" widget:

```properties
Hostname=MY-MACHINE
Browsers=[Chrome, Firefox, Edge]
Base.URL=https://www.saucedemo.com/
```

## Allure Results Location

| Path | Content |
|------|---------|
| `target/allure-results/` | Raw JSON results + attachments |
| `target/allure-results/environment.properties` | Environment metadata |

## CI Integration

In GitHub Actions, upload results as artifacts:

```yaml
- name: Upload Allure results
  if: always()
  uses: actions/upload-artifact@v4
  with:
    name: allure-results
    path: target/allure-results/
```
