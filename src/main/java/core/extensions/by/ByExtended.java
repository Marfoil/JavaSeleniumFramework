package core.extensions.by;

import org.openqa.selenium.By;

public class ByExtended {
    public static By dataTestId(String dataTestId){
        return new ByDataTestId(dataTestId);
    }

    public static By partialDataTestId(String partialDataTestId) {
        return new ByPartialDataTestId(partialDataTestId);
    }

    public static By partialClassName(String partialClassName) {
        return new ByPartialClassName(partialClassName);
    }

    public static By id(String id) {
        return new By.ById(id);
    }

    public static By linkText(String linkText) {
        return new By.ByLinkText(linkText);
    }

    public static By partialLinkText(String partialLinkText) {
        return new By.ByPartialLinkText(partialLinkText);
    }

    public static By name(String name) {
        return new By.ByName(name);
    }

    public static By tagName(String tagName) {
        return new By.ByTagName(tagName);
    }

    public static By xpath(String xpathExpression) {
        return new By.ByXPath(xpathExpression);
    }

    public static By className(String className) {
        return new By.ByClassName(className);
    }

    public static By cssSelector(String cssSelector) {
        return new By.ByCssSelector(cssSelector);
    }
}
