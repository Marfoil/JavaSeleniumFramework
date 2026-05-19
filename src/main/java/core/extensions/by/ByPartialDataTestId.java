package core.extensions.by;


import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;

import java.io.Serializable;
import java.util.List;

public class ByPartialDataTestId extends By implements Serializable {

    private final String partialDataTestId;
    private final String locatorExpression = "//*[contains(@data-testid,'%s')]";

    public ByPartialDataTestId(String partialClassName){
        this.partialDataTestId = partialClassName;
    }

    @Override
    public WebElement findElement(SearchContext context) {
        return context.findElement(By.xpath(String.format(locatorExpression, partialDataTestId)));
    }

    @Override
    public List<WebElement> findElements(SearchContext context) {
        return context.findElements(By.xpath(String.format(locatorExpression, partialDataTestId)));
    }

    @Override
    public String toString() {
        return "By partial-data-testid: " + partialDataTestId;
    }
}
