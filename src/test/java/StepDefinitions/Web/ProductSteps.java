package StepDefinitions.Web;

import core.TestContext;
import core.pageobjectmodel.examples.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductSteps {

    private final TestContext testContext;
    private ProductsPage productsPage;
    private String selectedSortOption;

    public ProductSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    private ProductsPage getProductsPage() {
        if (productsPage == null) {
            productsPage = new ProductsPage(testContext.webDriverManager.getDriver());
        }
        return productsPage;
    }

    @Then("the products page displays at least {int} product(s)")
    public void theProductsPageDisplaysProducts(int minCount) {
        assertThat(getProductsPage().getProductCount())
                .withFailMessage("Expected at least %d products", minCount)
                .isGreaterThanOrEqualTo(minCount);
    }

    @Then("each product has a name and a price")
    public void eachProductHasANameAndAPrice() {
        List<String> names = getProductsPage().getProductNames();
        List<String> prices = getProductsPage().getProductPrices();
        assertThat(names).isNotEmpty();
        assertThat(prices).isNotEmpty();
        assertThat(names.size()).isEqualTo(prices.size());
        names.forEach(name -> assertThat(name).isNotBlank());
        prices.forEach(price -> assertThat(price).startsWith("$"));
    }

    @When("the user sorts products by {string}")
    public void theUserSortsProductsBy(String sortOption) {
        selectedSortOption = sortOption;
        getProductsPage().selectSortOption(sortOption);
    }

    @Then("the products are sorted correctly")
    public void theProductsAreSortedCorrectly() {
        if (selectedSortOption.contains("A to Z")) {
            List<String> names = getProductsPage().getProductNames();
            List<String> sorted = names.stream().sorted().toList();
            assertThat(names).isEqualTo(sorted);
        } else if (selectedSortOption.contains("low to high")) {
            List<String> prices = getProductsPage().getProductPrices();
            List<Double> priceValues = prices.stream()
                    .map(p -> Double.parseDouble(p.replace("$", "")))
                    .toList();
            List<Double> sorted = priceValues.stream().sorted().toList();
            assertThat(priceValues).isEqualTo(sorted);
        }
    }
}
