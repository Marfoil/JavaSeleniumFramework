package core.extensions.by;


import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;

import java.io.Serializable;
import java.util.List;

public class ByDataTestId extends By implements Serializable {

    private final String dataTestId;
    private final String locatorExpression = "//*[@data-testid='%s']";

    public ByDataTestId(String dataTestId){
        this.dataTestId = dataTestId;
    }

    @Override
    public WebElement findElement(SearchContext context) {
        return context.findElement(By.xpath(String.format(locatorExpression, dataTestId)));
    }

    @Override
    public List<WebElement> findElements(SearchContext context) {
        return context.findElements(By.xpath(String.format(locatorExpression, dataTestId)));
    }

    @Override
    public String toString() {
        return "By data-test-id: " + dataTestId;
    }
}
