package StepDefinitions.Web;

import core.TestContext;
import core.pageobjectmodel.examples.CartPage;
import core.pageobjectmodel.examples.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class CartSteps {

    private final TestContext testContext;
    private ProductsPage productsPage;
    private CartPage cartPage;

    public CartSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    private ProductsPage getProductsPage() {
        if (productsPage == null) {
            productsPage = new ProductsPage(testContext.webDriverManager.getDriver());
        }
        return productsPage;
    }

    @When("the user adds the first product to the cart")
    public void theUserAddsTheFirstProductToTheCart() {
        getProductsPage().addProductToCartByIndex(0);
    }

    @Then("the cart badge shows {string}")
    public void theCartBadgeShows(String expectedCount) {
        assertThat(getProductsPage().getCartBadgeCount()).isEqualTo(expectedCount);
    }

    @When("the user removes the product from the cart")
    public void theUserRemovesTheProductFromTheCart() {
        getProductsPage().removeProductFromCartByIndex(0);
    }

    @Then("the cart badge is not displayed")
    public void theCartBadgeIsNotDisplayed() {
        assertThat(getProductsPage().isCartBadgeDisplayed()).isFalse();
    }

    @When("the user navigates to the cart")
    public void theUserNavigatesToTheCart() {
        getProductsPage().goToCart();
        cartPage = new CartPage(testContext.webDriverManager.getDriver());
    }

    @Then("the cart contains {int} item(s)")
    public void theCartContainsItems(int expectedCount) {
        assertThat(cartPage.getCartItemCount()).isEqualTo(expectedCount);
    }
}
