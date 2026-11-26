package com.autocase.ecom.steps;

import com.autocase.ecom.pages.CartPage;
import com.autocase.ecom.pages.HomePage;
import com.autocase.ecom.pages.NavbarPage;
import com.autocase.ecom.pages.ProductPage;
import com.autocase.ecom.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EcomSteps {

    private final WebDriver driver = DriverFactory.getDriver();
    private final HomePage homePage = new HomePage(driver);
    private final NavbarPage navbarPage = new NavbarPage(driver);
    private final ProductPage productPage = new ProductPage(driver);
    private final CartPage cartPage = new CartPage(driver);

    @Given("the ecommerce app is open")
    public void theEcommerceAppIsOpen() {
        homePage.open();
    }

    @Then("I should see the site navbar")
    public void iShouldSeeTheSiteNavbar() {
        assertTrue(navbarPage.isDisplayed(), "Navbar should be visible");
    }

    @Then("I should see product listings on the home page")
    public void iShouldSeeProductListingsOnTheHomePage() {
        assertTrue(homePage.hasProductListings(), "Home page should show products");
    }

    @When("I open the first product from the catalog")
    public void iOpenTheFirstProductFromTheCatalog() {
        homePage.openFirstProduct();
    }

    @Then("I should see the product details page")
    public void iShouldSeeTheProductDetailsPage() {
        assertTrue(productPage.isDisplayed(), "Product details page should be visible");
    }

    @When("I go to the cart page")
    public void iGoToTheCartPage() {
        navbarPage.goToCart();
    }

    @Then("I should see the cart page")
    public void iShouldSeeTheCartPage() {
        assertTrue(cartPage.isDisplayed(), "Cart page should be visible");
    }

    @When("I add the product to the cart")
    public void iAddTheProductToTheCart() {
        productPage.addToCart();
    }

    @Then("the cart should contain at least one item")
    public void theCartShouldContainAtLeastOneItem() {
        assertFalse(!cartPage.isDisplayed(), "Cart page missing");
        assertTrue(cartPage.hasItems(), "Cart should contain at least one item");
    }
}
