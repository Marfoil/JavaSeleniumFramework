---
title: PageBase
parent: Core
nav_order: 1
---

# PageBase

Base class for all page objects. Provides 50+ methods for element interaction, validation, scrolling, and waiting. Every page object in the framework extends `PageBase`.

**Location:** `src/main/java/core/pageobjectmodel/PageBase.java`

## Creating a Page Object

```java
public class LoginPage extends PageBase {

    @FindByExtended(dataTestId = "username")
    private List<WebElement> usernameInput;

    @FindByExtended(dataTestId = "login-button")
    private List<WebElement> loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        checkElementExists(usernameInput);
        sendKeysElement(usernameInput.get(0), username);
        clickElement(loginButton.get(0));
    }
}
```

The constructor initializes `PageFactory` with the custom `CustomFieldDecorator` that supports `@FindByExtended` annotations.

---

## Click Operations

| Method | Description |
|--------|-------------|
| `clickElement(WebElement)` | Click with retry (scroll + retry on failure) |
| `clickElement(WebElement, Exception)` | Click with custom exception on null |
| `clickElement(List<WebElement>)` | Click single element from list (fails if not unique) |
| `clickInnerElement(WebElement)` | Move to element center, then click |
| `rightClickElement(WebElement)` | Context click |
| `rightClickInnerElement(WebElement)` | Move + context click |
| `doubleClickElement(WebElement)` | Double click |
| `doubleClickInnerElement(WebElement)` | Move + double click |
| `clickElementByJavascriptExecutor(WebElement)` | Force click via JavaScript |
| `clickElementHoldingKey(WebElement, Keys)` | Click while holding modifier key |
| `clickAllElementsInWebElementList(List<WebElement>)` | Click all elements in reverse order |

### Retry Logic

`clickElement` retries automatically:
1. Waits for element to be clickable
2. On failure: scrolls to element and retries
3. On stale element: refreshes and retries
4. On persistent failure: scrolls to bottom and retries

---

## Text Input

| Method | Description |
|--------|-------------|
| `sendKeysElement(WebElement, String)` | Type text (falls back to JavaScript) |
| `sendKeysElementByChar(WebElement, String)` | Type character-by-character |
| `sendKeysElementJavascript(WebElement, String)` | Set value via `arguments[0].value` |
| `clearInputTextElement(WebElement)` | Clear input field |
| `clearInputTextElementManually(WebElement)` | Ctrl+A then Backspace |
| `setClipboardContent(String, WebDriverTypeEnum)` | Set clipboard (local or remote) |

---

## Hover & Movement

| Method | Description |
|--------|-------------|
| `hoverToElement(WebElement)` | Move mouse to element |
| `hoverToElementWithRetry(WebElement)` | Hover with scroll retry |
| `waitForAndHover(WebElement)` | Wait for visibility then hover |

---

## Scrolling

| Method | Description |
|--------|-------------|
| `scrollToElement(WebElement)` | Scroll element into center of viewport |
| `scrollAndSetElementInTheMiddle(WebElement)` | Precise vertical centering |
| `scrollToBottom()` | Scroll to page bottom |
| `scrollToTop()` | Scroll to page top |

---

## Wait Operations

| Method | Description |
|--------|-------------|
| `waitForElementToAppearByLocator(By)` | Wait for presence (max 15s) |
| `waitForElementToDisappear(By)` | Wait for invisibility |
| `waitForElementVisibility(WebElement)` | Wait for element visible |
| `waitUntilElementIsClickable(WebElement)` | Wait for clickability |

Default timeout: **15 seconds**

---

## Element Validation

| Method | Description |
|--------|-------------|
| `checkElementExists(List<WebElement>)` | Assert list is not empty (with retries) |
| `checkElementDoesNotExist(List<WebElement>)` | Assert list is empty |
| `checkElementIsVisible(WebElement)` | Assert `isDisplayed()` is true |
| `checkElementIsNotVisible(WebElement)` | Assert `isDisplayed()` is false |
| `checkElementIsEnabled(WebElement)` | Assert `isEnabled()` is true |
| `checkElementIsDisabled(WebElement)` | Assert `isEnabled()` is false |
| `checkElementIsDisabledByClassAttribute(WebElement, String, Boolean)` | Check class contains "disabled" |
| `checkElementIsSelected(WebElement)` | Assert `isSelected()` is true |
| `checkTextFromElement(WebElement, String)` | Assert element text equals expected |
| `checkPartialTextFromElements(List<WebElement>, String)` | Assert any element text contains value |
| `checkValueFromInputElement(WebElement, String)` | Assert input value contains text |

All validation methods use `RetryPolicies` for resilience.

---

## Table Operations

| Method | Description |
|--------|-------------|
| `getAllRowsFromHtmlTable(WebElement)` | Get all `<tr>` from `<tbody>` |
| `getAllHeadersFromHtmlTable(WebElement)` | Get all `<th>` from `<thead>` |
| `getAllCellsFromHtmlRow(WebElement)` | Get all `<td>` from a row |
| `getRowFromHtmlTableThatContains(WebElement, String, int)` | Find row by cell text at column position |

---

## Drag & Drop

| Method | Description |
|--------|-------------|
| `dragFromAtoB(WebElement, WebElement)` | Drag element A onto element B |
| `dragAndDropByOffset(WebElement, int, int)` | Drag by pixel offset |

---

## Alert Handling

| Method | Description |
|--------|-------------|
| `checkNativeAlertIsPresent()` | Wait for and switch to alert |
| `acceptNativeAlert()` | Click OK on alert |
| `cancelNativeAlert()` | Click Cancel on alert |

---

## Keyboard

| Method | Description |
|--------|-------------|
| `pressKey(Keys)` | Press a special key |
| `pressKey(String)` | Press a string |
| `pressKeyCombination(Keys, String)` | Key + string combo (e.g., Ctrl+A) |

---

## Navigation

| Method | Description |
|--------|-------------|
| `navigateToUrl(String)` | Navigate to URL |
| `refreshPage()` | Refresh current page |
| `duplicateTab(String)` | Open new tab and navigate |
| `switchToTab(String)` | Switch between tabs |
| `goBackBrowserButton()` | Browser back button |

---

## Element Manipulation

| Method | Description |
|--------|-------------|
| `setWebElementAttribute(WebElement, String, String)` | Set HTML attribute |
| `removeWebElementAttribute(WebElement, String)` | Remove attribute |
| `hideElement(WebElement)` | Set visibility:hidden |
| `showElement(WebElement)` | Set visibility:visible |
| `getParentElement(WebElement)` | Get parent element |
| `locateElementInsideElement(WebElement, By)` | Find nested element |

---

## File Upload

```java
uploadFile("/path/to/file.pdf", fileInputElement);
```

Handles both local and remote (Selenoid) file uploads using `LocalFileDetector`.

---

## Utility

| Method | Description |
|--------|-------------|
| `sleep(Integer)` | Thread sleep in milliseconds |
