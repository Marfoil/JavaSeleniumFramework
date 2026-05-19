# JavaSeleniumFramework

A Java 17 test automation template with Selenium 4, Cucumber BDD, and TestNG. Multi-browser support, REST API testing, Allure reporting with Jira linking, visual regression, and parallel execution out of the box.

**[Full Documentation](https://Marfoil.github.io/JavaSeleniumFramework/)**

## Features

- **Multi-Browser** - Chrome, Firefox, Edge (local or Selenoid)
- **BDD** - Cucumber Gherkin + TestNG parallel execution
- **Page Object Model** - `PageBase` with 50+ built-in methods
- **Custom Locators** - `@FindByExtended(dataTestId = "...")`
- **REST API Testing** - `ResourceBase` with full HTTP verb support
- **Allure Reporting** - Screenshots on failure, Jira linking via test IDs
- **Browser Filtering** - `-Dbrowser=Firefox` to run on a specific browser
- **Visual Regression** - Baseline screenshot comparison with AShot
- **Helpers** - PDF, CSV, JSON schema validation, retry policies, data generation, file hashing

## Quick Start

```bash
git clone https://github.com/Marfoil/JavaSeleniumFramework.git
cd JavaSeleniumFramework
mvn clean test -Dcucumber.filter.tags="@Smoke"
```

See the **[Getting Started](https://Marfoil.github.io/JavaSeleniumFramework/getting-started)** guide for details.

## Running Tests

```bash
mvn clean test -Dcucumber.filter.tags="@Smoke"           # Smoke tests
mvn clean test -Dcucumber.filter.tags="@API"              # API tests only
mvn clean test -Dcucumber.filter.tags="@Web" -Dbrowser=Chrome   # Chrome only
mvn clean test -Dcucumber.filter.tags="@Web" -Dbrowser=Firefox  # Firefox only
mvn clean test                                            # Everything
```

## Documentation

Full documentation is available at **[Marfoil.github.io/JavaSeleniumFramework](https://Marfoil.github.io/JavaSeleniumFramework/)**:

- [Getting Started](https://Marfoil.github.io/JavaSeleniumFramework/getting-started) - Prerequisites, setup, first test
- [Configuration](https://Marfoil.github.io/JavaSeleniumFramework/configuration) - Configuration.json reference
- [Browser Configuration](https://Marfoil.github.io/JavaSeleniumFramework/browser-config) - Multi-browser, Selenoid, filtering
- [Test Structure](https://Marfoil.github.io/JavaSeleniumFramework/test-structure) - Feature files, outlines, IDs, tags
- [Core Components](https://Marfoil.github.io/JavaSeleniumFramework/core/) - PageBase, ResourceBase, WebDriverManager, Extensions
- [Helpers](https://Marfoil.github.io/JavaSeleniumFramework/helpers/) - RetryPolicies, DataGenerator, PDF, CSV, ImageComparison, and more
- [Reporting](https://Marfoil.github.io/JavaSeleniumFramework/reporting/) - Allure and Cluecumber reports
- [CI/CD](https://Marfoil.github.io/JavaSeleniumFramework/ci-cd) - GitHub Actions workflow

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

Licensed under Apache 2.0 - see [LICENSE](LICENSE).
