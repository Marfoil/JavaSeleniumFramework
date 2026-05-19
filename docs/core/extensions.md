---
title: Custom Extensions
parent: Core
nav_order: 5
---

# Custom Selenium Extensions

The framework provides custom locator annotations and `By` classes that extend Selenium's built-in element location strategies.

**Location:** `src/main/java/core/extensions/`

## @FindByExtended

Custom annotation that supports `data-testid` and partial matching locators alongside standard Selenium locators.

### Usage

```java
// Exact data-testid match
@FindByExtended(dataTestId = "login-button")
private List<WebElement> loginButton;

// Partial data-testid match
@FindByExtended(partialDataTestId = "item-")
private List<WebElement> allItems;

// Partial class name match
@FindByExtended(partialClassName = "btn-primary")
private List<WebElement> primaryButtons;

// Standard locators still work
@FindByExtended(css = ".my-class")
private List<WebElement> myElements;
```

### Supported Attributes

| Attribute | XPath Generated | Example |
|-----------|----------------|---------|
| `dataTestId` | `//*[@data-testid='value']` | `@FindByExtended(dataTestId = "submit")` |
| `partialDataTestId` | `//*[contains(@data-testid, 'value')]` | `@FindByExtended(partialDataTestId = "btn-")` |
| `partialClassName` | `//*[contains(@class, 'value')]` | `@FindByExtended(partialClassName = "active")` |

Plus all standard Selenium `@FindBy` attributes: `id`, `name`, `className`, `css`, `xpath`, `tagName`, `linkText`, `partialLinkText`.

## @FindAllExtended

Combine multiple locator strategies (OR logic) -- element is found if it matches **any** of the locators:

```java
@FindAllExtended({
    @FindByExtended(dataTestId = "notification-message"),
    @FindByExtended(partialClassName = "tooltip-container")
})
private List<WebElement> messages;
```

## Custom By Classes

Use these directly in code (outside PageFactory annotations):

### ByDataTestId

```java
// Find by exact data-testid
WebElement element = driver.findElement(new ByDataTestId("login-button"));
List<WebElement> elements = driver.findElements(new ByDataTestId("list-item"));
```

XPath: `//*[@data-testid='login-button']`

### ByPartialDataTestId

```java
// Find by partial data-testid
List<WebElement> items = driver.findElements(new ByPartialDataTestId("product-"));
```

XPath: `//*[contains(@data-testid, 'product-')]`

### ByPartialClassName

```java
// Find by partial class name
List<WebElement> active = driver.findElements(new ByPartialClassName("is-active"));
```

XPath: `//*[contains(@class, 'is-active')]`

### ByExtended

Wraps standard Selenium `By` methods for use with other custom components:

```java
WebElement row = table.findElement(ByExtended.xpath(".//tbody//tr[1]"));
```

## CustomFieldDecorator

Registered automatically in `PageBase` constructor. Handles the resolution of `@FindByExtended` and `@FindAllExtended` annotations during `PageFactory.initElements()`.

No manual configuration needed -- just extend `PageBase` and use the annotations.

## When to Use Each

| Need | Use |
|------|-----|
| Locate by `data-testid` attribute | `@FindByExtended(dataTestId = "...")` |
| Locate elements sharing a `data-testid` prefix | `@FindByExtended(partialDataTestId = "...")` |
| Locate by partial CSS class | `@FindByExtended(partialClassName = "...")` |
| Multiple possible locators for same element | `@FindAllExtended({...})` |
| Dynamic locator in code (not annotation) | `new ByDataTestId("...")` |
| Standard CSS or XPath | `@FindByExtended(css = "...")` or `@FindByExtended(xpath = "...")` |
