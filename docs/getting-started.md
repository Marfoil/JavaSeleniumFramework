---
title: Getting Started
nav_order: 2
---

# Getting Started

## Prerequisites

- **Java 17+** -- [Download](https://adoptium.net/)
- **Maven 3.8+** -- [Download](https://maven.apache.org/download.cgi)
- **Chrome** and/or **Firefox** installed for local execution

Verify your setup:

```bash
java -version    # Should show 17+
mvn -version     # Should show 3.8+
```

## Clone and Run

```bash
git clone https://github.com/Marfoil/JavaSeleniumFramework.git
cd Framework
mvn clean test -Dcucumber.filter.tags="@Smoke"
```

This runs all tests tagged `@Smoke` on the default browser (Chrome).

## Running Tests

### By tag

```bash
# All smoke tests
mvn clean test -Dcucumber.filter.tags="@Smoke"

# Only API tests
mvn clean test -Dcucumber.filter.tags="@API"

# Only web tests
mvn clean test -Dcucumber.filter.tags="@Web"

# Specific feature
mvn clean test -Dcucumber.filter.tags="@Login"

# Combine tags
mvn clean test -Dcucumber.filter.tags="@Web and @Smoke"
```

### By browser

```bash
# Run on Firefox instead of default Chrome
mvn clean test -Dcucumber.filter.tags="@Web" -Dbrowser=Firefox

# Run on Edge
mvn clean test -Dcucumber.filter.tags="@Web" -Dbrowser=Edge

# Override resolution
mvn clean test -Dbrowser=Chrome -Dresolution=1280x768
```

### All tests

```bash
mvn clean test
```

## Understanding the Output

After a test run, you'll find:

| Path | Content |
|------|---------|
| `target/allure-results/` | Allure raw results (JSON) |
| `target/generated-report/` | Cluecumber HTML report |
| `target/cucumber-report/` | Cucumber messages (NDJSON) |
| `target/evidences/` | Screenshots and execution logs |

### Viewing Allure Reports

```bash
mvn allure:serve
```

This opens the Allure report in your browser with test results, screenshots, and Jira links.

## Next Steps

- [Configuration](configuration) -- Customize URLs, browsers, and paths
- [Test Structure](test-structure) -- Learn how to write tests
- [Browser Configuration](browser-config) -- Set up multi-browser and Selenoid
