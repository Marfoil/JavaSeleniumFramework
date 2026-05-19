---
title: Home
nav_order: 1
---

# Selenium BDD Automation Framework

A production-ready test automation framework built with **Java 17**, **Selenium 4**, **Cucumber**, and **TestNG**. Designed as a reusable template for web UI and REST API testing with built-in multi-browser support, Allure reporting, and a rich set of utilities.

---

## Key Features

- **Multi-Browser Support** -- Chrome, Firefox, and Edge, locally or via Selenoid
- **BDD with Cucumber** -- Write tests in Gherkin, execute with TestNG in parallel
- **Page Object Model** -- `PageBase` with 50+ built-in methods for element interaction, waits, scrolling, and assertions
- **Custom Selenium Extensions** -- `@FindByExtended(dataTestId = "...")` for cleaner locators
- **REST API Testing** -- `ResourceBase` with full HTTP verb support and SSL handling
- **Allure Reporting** -- Screenshots on failure, Jira ticket linking via test IDs
- **Browser Filtering** -- Run the same suite on different browsers with `-Dbrowser=Firefox`
- **Visual Regression** -- Baseline screenshot comparison with AShot
- **Utility Helpers** -- PDF parsing, CSV comparison, JSON schema validation, retry policies, data generation, file hashing

---

## Tech Stack

| Component | Version |
|-----------|---------|
| Java | 17 |
| Selenium | 4.23 |
| Cucumber | 7.17 |
| TestNG | 7.8 |
| Allure | 2.29 |
| Apache HttpClient | 5.3 |
| PDFBox | 2.0 |
| AShot | 1.5 |

---

## Quick Navigation

| Section | Description |
|---------|-------------|
| [Getting Started](getting-started) | Prerequisites, installation, running your first test |
| [Configuration](configuration) | Configuration.json reference and system property overrides |
| [Browser Configuration](browser-config) | Multi-browser setup, Selenoid, filtering |
| [Test Structure](test-structure) | Feature files, Scenario Outlines, test IDs, tags |
| [Core Components](core/page-base) | PageBase, ResourceBase, WebDriverManager, Extensions |
| [Helpers](helpers/retry-policies) | RetryPolicies, DataGenerator, PDF, CSV, Image, and more |
| [Reporting](reporting/allure) | Allure and Cluecumber report setup |
| [CI/CD](ci-cd) | GitHub Actions workflow |
