package core.pageobjectmodel.examples;

import core.extensions.FindByExtended;
import core.pageobjectmodel.PageBase;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage extends PageBase {

    @FindByExtended(dataTestId = "title")
    private List<WebElement> pageTitle;

    @FindByExtended(dataTestId = "inventory-item")
    private List<WebElement> productItems;

    @FindByExtended(dataTestId = "inventory-item-name")
    private List<WebElement> productNames;

    @FindByExtended(dataTestId = "inventory-item-price")
    private List<WebElement> productPrices;

    @FindByExtended(dataTestId = "product-sort-container")
    private List<WebElement> sortDropdown;

    @FindByExtended(dataTestId = "shopping-cart-link")
    private List<WebElement> cartLink;

    @FindByExtended(dataTestId = "shopping-cart-badge")
    private List<WebElement> cartBadge;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageDisplayed() {
        return !pageTitle.isEmpty() && pageTitle.get(0).getText().contains("Products");
    }

    public int getProductCount() {
        return productItems.size();
    }

    public List<String> getProductNames() {
        return productNames.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public List<String> getProductPrices() {
        return productPrices.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public void selectSortOption(String optionText) {
        checkElementExists(sortDropdown);
        clickElement(sortDropdown.get(0));
        var option = driver.findElements(org.openqa.selenium.By.xpath("//option[text()='" + optionText + "']"));
        if (!option.isEmpty()) {
            clickElement(option.get(0));
        }
    }

    public void addProductToCartByIndex(int index) {
        var addButtons = driver.findElements(org.openqa.selenium.By.cssSelector("[data-test^='add-to-cart']"));
        if (index < addButtons.size()) {
            clickElement(addButtons.get(index));
        }
    }

    public void removeProductFromCartByIndex(int index) {
        var removeButtons = driver.findElements(org.openqa.selenium.By.cssSelector("[data-test^='remove']"));
        if (index < removeButtons.size()) {
            clickElement(removeButtons.get(index));
        }
    }

    public void goToCart() {
        checkElementExists(cartLink);
        clickElement(cartLink.get(0));
    }

    public String getCartBadgeCount() {
        if (cartBadge.isEmpty()) {
            return "0";
        }
        return cartBadge.get(0).getText();
    }

    public boolean isCartBadgeDisplayed() {
        return !cartBadge.isEmpty();
    }
}
