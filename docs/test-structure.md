---
title: Test Structure
nav_order: 5
---

# Test Structure

## Feature File Pattern

Every web test follows this structure:

```gherkin
@Web @FeatureName
Feature: Description of the feature

  @Smoke
  Scenario Outline: What is being tested [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And some precondition
    When some action
    Then some expected result
    Examples:
      | ID       | Browser | Version | Resolution |
      | PROJ-001 | Chrome  | Latest  | 1920x1080  |
      | PROJ-001 | Firefox | Latest  | 1920x1080  |
```

## Examples Table Columns

| Column | Purpose |
|--------|---------|
| `ID` | Jira ticket ID -- linked to Allure TMS for traceability |
| `Browser` | Browser to use: Chrome, Firefox, Edge |
| `Version` | Browser version: `Latest` or specific (e.g., `120`) |
| `Resolution` | Screen resolution (e.g., `1920x1080`) |

## API Test Pattern

API tests don't need browser columns, but parametrize inputs and expected outputs:

```gherkin
@API @Users
Feature: Users API

  Scenario Outline: GET single user - <Description>
    Given the test ID is "<ID>"
    When the user sends a GET request to user with id "<UserId>"
    Then the response status code is <StatusCode>
    Examples:
      | ID       | UserId | StatusCode | Description       |
      | PROJ-010 | 2      | 200        | existing user     |
      | PROJ-010 | 9999   | 404        | non-existing user |
```

## Test ID and Jira Linking

The `Given the test ID is "<ID>"` step calls `Allure.tms(id, id)` which creates a clickable link in the Allure report.

Configure the URL pattern in `pom.xml`:

```xml
<allure.link.tms.pattern>https://your-jira.atlassian.net/browse/{}</allure.link.tms.pattern>
```

The `{}` placeholder is replaced by the ID value (e.g., `PROJ-001`).

## Tags

Tags control test selection and hook behavior:

| Tag | Purpose |
|-----|---------|
| `@Web` | Triggers WebDriver teardown in `@After` hook |
| `@API` | Triggers token reset in `@After` hook |
| `@Smoke` | Marks smoke test subset |
| `@Login`, `@Cart`, etc. | Feature categorization |

### Running by tag

```bash
mvn clean test -Dcucumber.filter.tags="@Smoke"
mvn clean test -Dcucumber.filter.tags="@API and @Smoke"
mvn clean test -Dcucumber.filter.tags="@Login or @Cart"
mvn clean test -Dcucumber.filter.tags="not @Smoke"
```

## Adding a New Web Test

1. Create a feature file in `src/test/resources/features/Web/`:

   ```gherkin
   @Web @MyFeature
   Feature: My new feature

     Scenario Outline: Test something [<Browser>-<Version>-<Resolution>]
       Given the test ID is "<ID>"
       And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
       And some precondition
       When I do something
       Then I see the result
       Examples:
         | ID       | Browser | Version | Resolution |
         | PROJ-050 | Chrome  | Latest  | 1920x1080  |
   ```

2. Create page objects in `src/main/java/core/pageobjectmodel/`
3. Create step definitions in `src/test/java/StepDefinitions/Web/`
4. Run: `mvn clean test -Dcucumber.filter.tags="@MyFeature"`

## Adding a New API Test

1. Create a feature file in `src/test/resources/features/API/`:

   ```gherkin
   @API @MyApi
   Feature: My API

     Scenario Outline: GET resource - <Description>
       Given the test ID is "<ID>"
       When the user sends a GET to "/resource/<ResourceId>"
       Then the response status code is <StatusCode>
       Examples:
         | ID       | ResourceId | StatusCode | Description |
         | PROJ-060 | 1          | 200        | exists      |
         | PROJ-060 | 9999       | 404        | not found   |
   ```

2. Create a resource class extending `ResourceBase` in `src/main/java/core/apiresources/`
3. Create step definitions in `src/test/java/StepDefinitions/API/`
