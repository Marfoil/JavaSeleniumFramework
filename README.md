# JavaSeleniumFramework

A production-ready test automation framework built with Java, Selenium 4, Cucumber, and TestNG. Supports multi-browser testing, REST API testing, and Allure reporting out of the box.

## Features

- **Multi-Browser Support** - Chrome, Firefox, and Edge (local or via Selenoid)
- **BDD with Cucumber** - Write tests in Gherkin, execute with TestNG
- **Page Object Model** - `PageBase` with built-in waits, retries, scrolling, and assertions
- **Custom Selenium Extensions** - `@FindByExtended(dataTestId = "...")` for cleaner locators
- **REST API Testing** - `ResourceBase` with GET/POST/PUT/PATCH/DELETE and SSL support
- **Allure Reporting** - Screenshots on failure, Jira linking via test IDs, step-by-step reporting
- **Parallel Execution** - Run scenarios in parallel via TestNG DataProvider
- **Browser Filtering** - Filter test runs by browser with `-Dbrowser=Chrome`
- **Utility Helpers** - PDF parsing, CSV handling, image comparison, JSON schema validation, retry policies, data generation

## Prerequisites

- Java 17+
- Maven 3.8+
- Chrome and/or Firefox installed (for local execution)

## Quick Start

```bash
# Run all smoke tests (all browsers)
mvn clean test -Dcucumber.filter.tags="@Smoke"

# Run only API tests
mvn clean test -Dcucumber.filter.tags="@API"

# Run only web tests
mvn clean test -Dcucumber.filter.tags="@Web"

# Run only Chrome web tests
mvn clean test -Dcucumber.filter.tags="@Web" -Dbrowser=Chrome

# Run only Firefox web tests
mvn clean test -Dcucumber.filter.tags="@Web" -Dbrowser=Firefox

# Run login feature tests
mvn clean test -Dcucumber.filter.tags="@Login"

# Run all tests
mvn clean test
```

## Project Structure

```
src/
  main/java/
    core/
      TestContext.java              # Shared test state
      apiresources/
        ResourceBase.java           # Base REST client
        examples/                   # Example API resources
      drivermanager/
        WebDriverManager.java       # Browser session management
      extensions/                   # Custom @FindByExtended annotations
      pageobjectmodel/
        PageBase.java               # Base page object with utilities
        examples/                   # Example page objects
    data/
      enums/drivers/                # Browser, API, driver type enums
      models/                       # Configuration models
    helpers/                        # Utility classes
  configurations/
    Configuration.json              # Framework configuration
  test/
    java/StepDefinitions/
      CommonSteps.java              # Shared steps (test ID linking)
      Hooks.java                    # Cucumber lifecycle hooks
      RunCucumberTests.java         # TestNG runner with browser filtering
      Web/                          # Web UI step definitions
      API/                          # API step definitions
    resources/features/
      Web/                          # Web UI feature files
      API/                          # API feature files
```

## Configuration

Edit `src/configurations/Configuration.json` to configure:

- **Web base URL** - The application under test
- **Browser defaults** - Default browser, version, and resolution
- **Selenoid URI** - Remote WebDriver grid URL
- **WebDriver type** - `local` or `selenoid`
- **API endpoints** - Base URLs for API testing
- **File paths** - Downloads, output, and evidences folders

## Test ID and Jira Linking

Every test scenario has an `ID` column in its Examples table that maps to a Jira ticket. The framework links it to Allure via `Allure.tms()`, so the Allure report shows clickable links to Jira.

Configure the Jira URL pattern in `pom.xml`:
```xml
<allure.link.tms.pattern>https://your-jira.atlassian.net/browse/{}</allure.link.tms.pattern>
```

## Browser Configuration

Web tests use Scenario Outlines with browser, version, and resolution as Examples table columns. Adding a browser or resolution to any test is just adding a row:

```gherkin
@Web @Smoke
Scenario Outline: User can log in [<Browser>-<Version>-<Resolution>]
  Given the test ID is "<ID>"
  And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
  And the user navigates to the login page
  When the user logs in with username "standard_user" and password "secret_sauce"
  Then the user is redirected to the products page
  Examples:
    | ID       | Browser | Version | Resolution |
    | TEST-001 | Chrome  | Latest  | 1920x1080  |
    | TEST-001 | Firefox | Latest  | 1920x1080  |
    | TEST-001 | Chrome  | Latest  | 1280x768   |
```

Filter by browser at runtime with `-Dbrowser`:

```bash
mvn clean test -Dbrowser=Chrome
mvn clean test -Dcucumber.filter.tags="@Smoke" -Dbrowser=Firefox
```

## API Test Configuration

API tests use the same Scenario Outline pattern with parametrized values, response codes, and a description column. This lets you test success and error cases in the same outline:

```gherkin
@API
Scenario Outline: GET single user - <Description>
  Given the test ID is "<ID>"
  When the user sends a GET request to user with id "<UserId>"
  Then the response status code is <StatusCode>
  Examples:
    | ID       | UserId | StatusCode | Description       |
    | TEST-011 | 2      | 200        | existing user     |
    | TEST-011 | 9999   | 404        | non-existing user |
```

## Adding New Tests

### 1. Create a Page Object

```java
public class MyPage extends PageBase {
    @FindByExtended(dataTestId = "my-element")
    private List<WebElement> myElement;

    public MyPage(WebDriver driver) {
        super(driver);
    }

    public void clickMyElement() {
        checkElementExists(myElement);
        clickElement(myElement.get(0));
    }
}
```

### 2. Create Step Definitions

```java
public class MySteps {
    private final TestContext testContext;

    public MySteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @When("the user clicks my element")
    public void userClicksMyElement() {
        MyPage page = new MyPage(testContext.webDriverManager.getDriver());
        page.clickMyElement();
    }
}
```

### 3. Write a Web Feature File

```gherkin
@Web @MyFeature
Feature: My Feature

  Scenario Outline: My test scenario [<Browser>-<Version>-<Resolution>]
    Given the test ID is "<ID>"
    And the test runs on "<Browser>" version "<Version>" at "<Resolution>"
    And the user is logged in as "standard_user"
    When the user clicks my element
    Then something happens
    Examples:
      | ID       | Browser | Version | Resolution |
      | PROJ-100 | Chrome  | Latest  | 1920x1080  |
      | PROJ-100 | Firefox | Latest  | 1920x1080  |
```

### 4. Write an API Feature File

```gherkin
@API @MyApi
Feature: My API

  Scenario Outline: GET my resource - <Description>
    Given the test ID is "<ID>"
    When the user sends a GET request to "/my-resource/<ResourceId>"
    Then the response status code is <StatusCode>
    Examples:
      | ID       | ResourceId | StatusCode | Description    |
      | PROJ-200 | 1          | 200        | existing       |
      | PROJ-200 | 9999       | 404        | not found      |
```

## Selenoid Setup (Optional)

For running tests via Selenoid (remote browser grid):

1. Install and start [Selenoid](https://aerokube.com/selenoid/)
2. Update `Configuration.json`:
   - Set `webDriverType` to `selenoid`
   - Set `selenoidUri` to your Selenoid hub URL

## Allure Reports

After running tests, generate the Allure report:

```bash
mvn allure:serve
```

## Tech Stack

| Component | Version |
|-----------|---------|
| Java | 17 |
| Selenium | 4.23 |
| Cucumber | 7.17 |
| TestNG | 7.8 |
| Allure | 2.29 |
| Apache HttpClient | 5.3 |

## License

This project is licensed under the Apache License 2.0 - see the [LICENSE](LICENSE) file for details.
