---
title: CI/CD
nav_order: 9
---

# CI/CD with GitHub Actions

The framework includes a GitHub Actions workflow that runs tests on every push and pull request.

**Location:** `.github/workflows/ci.yml`

## Workflow Structure

```yaml
jobs:
  api-tests:       # Runs all @API tests
  web-tests:       # Runs @Web @Smoke tests per browser (matrix)
```

## API Tests Job

- Runs all `@API` tagged tests
- No browser needed
- Uploads Allure results as artifact

## Web Tests Job (Matrix)

Uses a matrix strategy to run the same test suite on multiple browsers in parallel:

```yaml
strategy:
  matrix:
    browser: [Chrome, Firefox]
```

Each matrix entry:
1. Sets up JDK 17
2. Installs the appropriate browser
3. Runs: `mvn clean test -Dcucumber.filter.tags="@Web and @Smoke" -Dbrowser=${{ matrix.browser }}`
4. Uploads Allure results

## Adding a Browser to CI

Add it to the matrix array:

```yaml
matrix:
  browser: [Chrome, Firefox, Edge]  # Added Edge
```

And add the setup step:

```yaml
- name: Set up Edge
  if: matrix.browser == 'Edge'
  uses: browser-actions/setup-edge@v1
```

## Allure Results in CI

Results are uploaded as artifacts per job:

| Artifact | Content |
|----------|---------|
| `allure-results-api` | API test results |
| `allure-results-Chrome` | Chrome web test results |
| `allure-results-Firefox` | Firefox web test results |

Download these from the Actions run page to view reports locally with `allure serve`.

## Full Workflow

```yaml
name: CI

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  api-tests:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with: { java-version: '17', distribution: 'temurin', cache: maven }
      - run: mvn clean test -Dcucumber.filter.tags="@API"
      - uses: actions/upload-artifact@v4
        if: always()
        with: { name: allure-results-api, path: target/allure-results/ }

  web-tests:
    runs-on: ubuntu-latest
    strategy:
      matrix:
        browser: [Chrome, Firefox]
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with: { java-version: '17', distribution: 'temurin', cache: maven }
      - uses: browser-actions/setup-chrome@v1
        if: matrix.browser == 'Chrome'
      - uses: browser-actions/setup-firefox@v1
        if: matrix.browser == 'Firefox'
      - run: mvn clean test -Dcucumber.filter.tags="@Web and @Smoke" -Dbrowser=${{ matrix.browser }}
      - uses: actions/upload-artifact@v4
        if: always()
        with: { name: allure-results-${{ matrix.browser }}, path: target/allure-results/ }
```
