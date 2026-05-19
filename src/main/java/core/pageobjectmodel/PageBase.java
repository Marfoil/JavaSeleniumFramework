package core.pageobjectmodel;

import core.extensions.CustomFieldDecorator;
import core.extensions.FindAllExtended;
import core.extensions.FindByExtended;
import core.extensions.by.ByExtended;
import data.enums.drivers.WebDriverTypeEnum;
import helpers.DataGenerator;
import helpers.RetryPolicies;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.Point;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.DefaultElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static helpers.ConfigFileReader.getWebDriverConfiguration;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class PageBase {

    private static final int TIMEOUT = 15;

    protected WebDriver driver;
    private final WebDriverWait wait;

    private static final String ELEMENT_TO_CLICK_IS_NULL_MESSAGE = "Element to be clicked was null";
    private static final String ELEMENT_TO_HOVER_IS_NULL_MESSAGE = "Element to be hovered was null.";
    private static final String ELEMENT_TO_SEND_KEYS_IS_NULL_MESSAGE = "Element to send keys was null.";
    private static final String ELEMENT_TO_CHECK_IS_NULL_MESSAGE = "Element to check was null.";
    private static final String ELEMENT_TO_CLICK_IS_NOT_UNIQUE = "Element to be clicked is not unique.";

    List<String> windowHandles = new ArrayList<>();

    public PageBase(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new CustomFieldDecorator(new DefaultElementLocatorFactory(driver)), this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
    }

    public void navigateToUrl(String url) {
        driver.get(url);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void duplicateTab(String page) {
        String currentHandle = driver.getWindowHandle();
        driver.navigate().refresh();
        if (!windowHandles.contains(currentHandle)) {
            windowHandles.add(currentHandle);
        }
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(getWebDriverConfiguration().baseURL + page);
        windowHandles.add(driver.getWindowHandle());
    }

    public void switchToTab(String handleNumber) {
        driver.switchTo().window(windowHandles.get(Integer.parseInt(handleNumber)));
    }

    public void goBackBrowserButton() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.history.go(-1)");
    }

    protected void clickElement(WebElement element) {
        clickElement(element, null);
    }

    protected void clickElement(WebElement element, Exception customException) {
        if (element != null) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
            } catch (Exception e) {
                RetryPolicies.executeActionWithRetries(() -> {
                    try {
                        scrollToElement(element);
                        element.click();
                    } catch (StaleElementReferenceException staleException) {
                        wait.until(ExpectedConditions.refreshed(
                                ExpectedConditions.elementToBeClickable(element)));
                        element.click();
                    } catch (Exception innerException) {
                        scrollToBottom();
                        element.click();
                        scrollToTop();
                    }
                });
            }
        } else if (customException != null) {
            throw new Error(customException.getMessage());
        } else {
            throw new NullPointerException(ELEMENT_TO_CLICK_IS_NULL_MESSAGE);
        }
    }

    protected void clickElement(List<WebElement> elements) {
        checkElementExists(elements);
        if (elements.size() == 1) {
            clickElement(elements.get(0));
        } else {
            throw new UnsupportedOperationException(ELEMENT_TO_CLICK_IS_NOT_UNIQUE);
        }
    }

    protected void clickInnerElement(WebElement element) {
        if (element != null) {
            try {
                Actions action = new Actions(driver);
                action.moveToElement(element).click().release().perform();
            } catch (Exception e) {
                RetryPolicies.executeActionWithRetries(() -> {
                    Actions action = new Actions(driver);
                    try {
                        scrollToElement(element);
                        action.moveToElement(element).click().release().perform();
                    } catch (Exception innerException) {
                        scrollToBottom();
                        action.moveToElement(element).click().release().perform();
                        scrollToTop();
                    }
                });
            }
        } else {
            throw new NullPointerException(ELEMENT_TO_CLICK_IS_NULL_MESSAGE);
        }
    }

    protected void rightClickElement(WebElement element) {
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            Actions action = new Actions(driver);
            try {
                action.contextClick(element).release().perform();
            } catch (Exception e) {
                RetryPolicies.executeActionWithRetries(() -> {
                            scrollToElement(element);
                            action.contextClick(element).release().perform();
                        },
                        this::scrollToBottom);
            }
        } else {
            throw new NullPointerException(ELEMENT_TO_CLICK_IS_NULL_MESSAGE);
        }
    }

    protected void rightClickInnerElement(WebElement element) {
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            Actions action = new Actions(driver);
            action.moveToElement(element).contextClick().release().perform();
        } else {
            throw new NullPointerException(ELEMENT_TO_CLICK_IS_NULL_MESSAGE);
        }
    }

    protected void doubleClickInnerElement(WebElement element) {
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            Actions action = new Actions(driver);
            action.moveToElement(element).doubleClick().release().perform();
        } else {
            throw new NullPointerException("Element to be double clicked was null.");
        }
    }

    protected void hoverToElement(WebElement element) {
        if (element != null) {
            Actions action = new Actions(driver);
            action.moveToElement(element).perform();
        } else {
            throw new NullPointerException(ELEMENT_TO_HOVER_IS_NULL_MESSAGE);
        }
    }

    protected void hoverToElementWithRetry(WebElement element) {
        if (element != null) {
            Actions action = new Actions(driver);
            try {
                action.moveToElement(element).perform();
            } catch (Exception e) {
                RetryPolicies.executeActionWithRetries(() -> {
                            scrollToElement(element);
                            action.moveToElement(element).perform();
                        },
                        this::scrollToBottom);
            }
        } else {
            throw new NullPointerException(ELEMENT_TO_HOVER_IS_NULL_MESSAGE);
        }
    }

    protected void doubleClickElement(WebElement element) {
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            Actions act = new Actions(driver);
            act.doubleClick(element).release().perform();
        } else {
            throw new NullPointerException("Element to be double clicked was null.");
        }
    }

    protected void sendKeysElement(WebElement element, String text) {
        if (element != null) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.sendKeys(text);
            } catch (WebDriverException e) {
                sendKeysElementJavascript(element, text);
            }
        } else {
            throw new NullPointerException(ELEMENT_TO_SEND_KEYS_IS_NULL_MESSAGE);
        }
    }

    protected void sendKeysElementByChar(WebElement element, String text) {
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            for (String character : text.split("")) {
                element.sendKeys(character);
            }
        } else {
            throw new NullPointerException(ELEMENT_TO_SEND_KEYS_IS_NULL_MESSAGE);
        }
    }

    protected void sendKeysElementJavascript(WebElement element, String text) {
        if (element != null) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", element, text);
        } else {
            throw new NullPointerException(ELEMENT_TO_SEND_KEYS_IS_NULL_MESSAGE);
        }
    }

    protected void setClipboardContent(String textToAddToClipboard, WebDriverTypeEnum webDriverType) throws InterruptedException {
        if (webDriverType == WebDriverTypeEnum.LOCAL) {
            StringSelection clipboardText = new StringSelection(textToAddToClipboard);
            var clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(clipboardText, null);
        } else {
            String script = "navigator.clipboard.writeText(arguments[0]).then(function() { console.log('Text copied to clipboard'); }, function(err) { console.error('Error copying text: ', err); });";
            ((JavascriptExecutor) driver).executeScript(script, textToAddToClipboard);
            Thread.sleep(1000);
        }
    }

    protected void clearInputTextElement(WebElement element) {
        if (element != null) {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            try {
                element.clear();
            } catch (Exception e) {
                scrollToElement(element);
                element.clear();
            }
        } else {
            throw new NullPointerException("Element to be cleared was null.");
        }
    }

    protected void clearInputTextElementManually(WebElement element) {
        sendKeysElement(element, Keys.CONTROL + "a");
        sendKeysElement(element, String.valueOf(Keys.BACK_SPACE));
    }

    protected void waitForElementToAppearByLocator(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void waitForElementVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected void checkElementDoesNotExist(List<WebElement> elementList) {
        checkElementDoesNotExist(elementList, "Expected element to do not exist.", TIMEOUT);
    }

    protected void checkElementDoesNotExist(List<WebElement> elementList, String errorMessage) {
        checkElementDoesNotExist(elementList, errorMessage, TIMEOUT);
    }

    protected void checkElementDoesNotExist(List<WebElement> elementList, int numberOfRetries) {
        checkElementDoesNotExist(elementList, "Expected element to do not exist.", numberOfRetries);
    }

    protected void checkElementDoesNotExist(List<WebElement> elementList, String failMessage, int numberOfRetries) {
        if (elementList != null) {
            RetryPolicies.executeActionWithRetries(() -> assertThat(elementList.isEmpty()).withFailMessage(failMessage).isTrue(), numberOfRetries);
        } else {
            throw new NullPointerException(ELEMENT_TO_CHECK_IS_NULL_MESSAGE);
        }
    }

    protected void checkElementIsVisible(WebElement element) {
        checkElementIsVisible(element, "Expected element to be visible.");
    }

    protected void checkElementIsVisible(WebElement element, String failMessage) {
        if (element != null) {
            RetryPolicies.executeActionWithRetries(() -> assertThat(element.isDisplayed()).withFailMessage(failMessage).isTrue());
        } else {
            throw new NullPointerException(ELEMENT_TO_CHECK_IS_NULL_MESSAGE);
        }
    }

    protected void checkElementIsNotVisible(WebElement element) {
        checkElementIsNotVisible(element, "Expected element to not be visible.");
    }

    protected void checkElementIsNotVisible(WebElement element, String failMessage) {
        if (element != null) {
            RetryPolicies.executeActionWithRetries(() -> assertThat(element.isDisplayed()).withFailMessage(failMessage).isFalse());
        } else {
            throw new NullPointerException(ELEMENT_TO_CHECK_IS_NULL_MESSAGE);
        }
    }

    protected void checkElementIsDisabledByClassAttribute(WebElement element) {
        checkElementIsDisabledByClassAttribute(element, "Expected element to contain 'disabled' at class attribute", true);
    }

    protected void checkElementIsDisabledByClassAttribute(WebElement element, String customMessage, Boolean isDisabled) {
        RetryPolicies.executeActionWithRetries(() ->
                assertThat(element.getAttribute("class").contains("disabled")).withFailMessage(customMessage).isEqualTo(isDisabled)
        );
    }

    protected void checkElementIsEnabled(WebElement element) {
        checkElementIsEnabled(element, "Expected element to be enabled.");
    }

    protected void checkElementIsEnabled(WebElement element, String errorMessage) {
        checkElementStatus(element, errorMessage, true);
    }

    protected void checkElementIsDisabled(WebElement element) {
        checkElementIsDisabled(element, "Expected element to be disabled.");
    }

    protected void checkElementIsDisabled(WebElement element, String errorMessage) {
        checkElementStatus(element, errorMessage, false);
    }

    private void checkElementStatus(WebElement element, String errorMessage, Boolean isEnabled) {
        if (element != null) {
            RetryPolicies.executeActionWithRetries(() -> assertThat(element.isEnabled()).withFailMessage(errorMessage).isEqualTo(isEnabled));
        } else {
            throw new NullPointerException(ELEMENT_TO_CHECK_IS_NULL_MESSAGE);
        }
    }

    protected void checkElementExists(List<WebElement> elementList) {
        checkElementExists(elementList, "Expected element to exist.");
    }

    protected void checkElementExists(List<WebElement> elementList, String failMessage) {
        checkElementExists(elementList, failMessage, TIMEOUT);
    }

    protected void checkElementExists(List<WebElement> elementList, int numberOfRetries) {
        checkElementExists(elementList, "Expected element to exist.", numberOfRetries);
    }

    protected void checkElementExists(List<WebElement> elementList, String failMessage, int numberOfRetries) {
        if (elementList != null) {
            RetryPolicies.executeActionWithRetries(() -> assertThat(!elementList.isEmpty()).withFailMessage(failMessage).isTrue(), numberOfRetries);
        } else {
            throw new NullPointerException(ELEMENT_TO_CHECK_IS_NULL_MESSAGE);
        }
    }

    protected void checkElementIsSelected(WebElement webElement) {
        if (webElement != null) {
            RetryPolicies.executeActionWithRetries(() -> assertThat(webElement.isSelected()).withFailMessage("Expected element to be selected.").isTrue(), TIMEOUT);
        } else {
            throw new NullPointerException(ELEMENT_TO_CHECK_IS_NULL_MESSAGE);
        }
    }

    protected void clickElementHoldingKey(WebElement element, Keys key) {
        Actions actions = new Actions(driver);
        actions.keyDown(key)
                .click(element)
                .keyUp(key)
                .build()
                .perform();
    }

    protected void pressKey(Keys key) {
        Actions action = new Actions(driver);
        action.sendKeys(key).build().perform();
    }

    protected void pressKey(String string) {
        Actions action = new Actions(driver);
        action.sendKeys(string).build().perform();
    }

    protected void pressKeyCombination(Keys key, String string) {
        Actions action = new Actions(driver);
        action.keyDown(key).sendKeys(string).keyUp(key).build().perform();
    }

    protected void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: \"center\"});", element);
        sleep(1000);
    }

    protected void scrollAndSetElementInTheMiddle(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String scrollElementIntoMiddle = "var viewPortHeight = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);"
                + "var elementTop = arguments[0].getBoundingClientRect().top;"
                + "window.scrollBy(0, elementTop-(viewPortHeight/2));";
        js.executeScript(scrollElementIntoMiddle, element);
        sleep(1000);
    }

    public void hideElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.visibility='hidden'", element);
    }

    public void showElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.visibility='visible'", element);
    }

    protected void scrollToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        sleep(1000);
    }

    public void scrollToTop() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(document.body.scrollHeight, 0)");
        sleep(1000);
    }

    protected void clickAllElementsInWebElementList(List<WebElement> elementList) {
        for (int i = elementList.size() - 1; i >= 0; i--) {
            WebElement element = elementList.get(i);
            clickElement(element);
        }
    }

    protected void dragFromAtoB(WebElement elementA, WebElement elementB) {
        Actions act = new Actions(driver);
        act.dragAndDrop(elementA, elementB).build().perform();
    }

    protected void dragAndDropByOffset(WebElement element, Integer xOffsetValue, Integer yOffsetValue) {
        Actions act = new Actions(driver);
        act.dragAndDropBy(element, xOffsetValue, yOffsetValue).build().perform();
    }

    protected void waitUntilElementIsClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected List<WebElement> getAllRowsFromHtmlTable(WebElement table) {
        return table.findElements(ByExtended.xpath(".//tbody//tr"));
    }

    protected List<WebElement> getAllHeadersFromHtmlTable(WebElement table) {
        return table.findElements(ByExtended.xpath(".//thead//tr//th"));
    }

    protected List<WebElement> getAllCellsFromHtmlRow(WebElement row) {
        return row.findElements(ByExtended.xpath(".//td"));
    }

    protected WebElement getRowFromHtmlTableThatContains(WebElement table, String expectedText) {
        return getRowFromHtmlTableThatContains(table, expectedText, 0);
    }

    protected WebElement getRowFromHtmlTableThatContains(WebElement table, String expectedText, int columnPosition) {
        try {
            return getAllRowsFromHtmlTable(table).stream().filter(x -> Objects.equals(getAllCellsFromHtmlRow(x).get(columnPosition).getText(), expectedText)).findFirst().get();
        } catch (Exception e) {
            throw new NoSuchElementException(String.format("No row with '%s' in columnPosition '%s' found at table.", expectedText, columnPosition));
        }
    }

    protected void setWebElementAttribute(WebElement element, String attributeName, String attributeValue) {
        String jsScript = "arguments[0].setAttribute('" + attributeName + "', '" + attributeValue + "')";
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(jsScript, element);
    }

    protected void removeWebElementAttribute(WebElement element, String attributeName) {
        String jsScript = "arguments[0].removeAttribute('" + attributeName + "')";
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(jsScript, element);
    }

    protected WebElement getParentElement(WebElement childElement) {
        if (childElement != null) {
            return childElement.findElement(ByExtended.xpath("./.."));
        } else {
            throw new NullPointerException("Element to find parent was null.");
        }
    }

    protected void sleep(Integer milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    protected void clickElementByJavascriptExecutor(WebElement element) {
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();", element);
    }

    protected void uploadFile(String filePath, WebElement element) {
        if (driver.getClass() == RemoteWebDriver.class) {
            ((RemoteWebDriver) driver).setFileDetector(new LocalFileDetector());
        }
        element.sendKeys(filePath);
    }

    protected void waitForAndHover(WebElement element) {
        waitForElementVisibility(element);
        RetryPolicies.executeActionWithRetries(() -> hoverToElementWithRetry(element));
    }

    protected WebElement locateElementInsideElement(WebElement element, By byReference) {
        try {
            return element.findElement(byReference);
        } catch (NoSuchElementException e) {
            throw new NoSuchElementException(String.format("Element not found inside the parent element %s", byReference.toString()));
        }
    }

    public void checkTextFromElement(WebElement element, String expectedLabel) {
        RetryPolicies.executeActionWithRetries(() ->
                Assertions.assertThat(element.getText().equals(expectedLabel))
                        .withFailMessage(String.format("Expected label '%s' to appear, but was %s", expectedLabel, element.getText())).isTrue()
        );
    }

    public void checkPartialTextFromElements(List<WebElement> element, String expectedLabel) {
        RetryPolicies.executeActionWithRetries(() ->
                Assertions.assertThat(
                                element.stream().map(WebElement::getText).anyMatch(text -> text.contains(expectedLabel)))
                        .withFailMessage(String.format("Expected label '%s' to appear", expectedLabel)).isTrue()
        );
    }

    public void checkNativeAlertIsPresent() {
        wait.until(ExpectedConditions.alertIsPresent());
        try {
            driver.switchTo().alert();
        } catch (Exception e) {
            throw new UnsupportedOperationException("Expected alert to be present but it was not.");
        }
    }

    public void acceptNativeAlert() {
        try {
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            throw new UnsupportedOperationException("Expected alert to be present but it was not.");
        }
    }

    public void cancelNativeAlert() {
        try {
            driver.switchTo().alert().dismiss();
        } catch (Exception e) {
            throw new UnsupportedOperationException("Expected alert to be present but it was not.");
        }
    }

    protected void checkValueFromInputElement(WebElement element, String expectedValue) {
        RetryPolicies.executeActionWithRetries(() ->
                assertThat(element.getAttribute("value").contains(expectedValue))
                        .withFailMessage("Expected element to contain '%s' but found '%s'", expectedValue, element.getAttribute("value"))
                        .isTrue());
    }
}
