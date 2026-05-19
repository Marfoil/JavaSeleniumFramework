package core.pageobjectmodel.examples;

import core.extensions.FindByExtended;
import core.pageobjectmodel.PageBase;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends PageBase {

    @FindByExtended(dataTestId = "title")
    private List<WebElement> pageTitle;

    @FindByExtended(dataTestId = "cart-item")
    private List<WebElement> cartItems;

    @FindByExtended(dataTestId = "inventory-item-name")
    private List<WebElement> itemNames;

    @FindByExtended(dataTestId = "inventory-item-price")
    private List<WebElement> itemPrices;

    @FindByExtended(dataTestId = "continue-shopping")
    private List<WebElement> continueShoppingButton;

    @FindByExtended(dataTestId = "checkout")
    private List<WebElement> checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageDisplayed() {
        return !pageTitle.isEmpty() && pageTitle.get(0).getText().contains("Your Cart");
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public String getItemName(int index) {
        if (index < itemNames.size()) {
            return itemNames.get(index).getText();
        }
        return "";
    }

    public void removeItemByIndex(int index) {
        var removeButtons = driver.findElements(org.openqa.selenium.By.cssSelector("[data-test^='remove']"));
        if (index < removeButtons.size()) {
            clickElement(removeButtons.get(index));
        }
    }

    public void continueShopping() {
        checkElementExists(continueShoppingButton);
        clickElement(continueShoppingButton.get(0));
    }

    public void checkout() {
        checkElementExists(checkoutButton);
        clickElement(checkoutButton.get(0));
    }
}
