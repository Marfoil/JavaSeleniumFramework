package core.extensions.by;


import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;

import java.io.Serializable;
import java.util.List;

public class ByPartialClassName extends By implements Serializable {

    private final String partialClassName;
    private final String locatorExpression = "//*[contains(@class, '%s')]";

    public ByPartialClassName(String partialClassName){
        this.partialClassName = partialClassName;
    }

    @Override
    public WebElement findElement(SearchContext context) {
        return context.findElement(By.xpath(String.format(locatorExpression, partialClassName)));
    }

    @Override
    public List<WebElement> findElements(SearchContext context) {
        return context.findElements(By.xpath(String.format(locatorExpression, partialClassName)));
    }

    @Override
    public String toString() {
        return "By partial-class-name: " + partialClassName;
    }
}
