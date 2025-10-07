package StepDefination;

import MagedAcademy.pageobjects.*;
import TestComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;

public class StepDefinImpl extends BaseTest {
    public LandingPage landingPage;
    public ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationPage;

    @Given("I landed on  ecommerce website")
    public void i_landed_on_ecommerce_website() throws IOException {
        landingPage = lunchApplication();
    }

    @Given("^login with \"([^\"]*)\" and \"([^\"]*)\"$")
    public void login_with_and(String username, String password) {
        productCatalogue = landingPage.logInApplication(username, password);
    }

    @When("^i add the product \"([^\"]*)\" to the cart$")
    public void i_add_the_product_to_the_cart(String productName) throws InterruptedException {
        List<WebElement> products = productCatalogue.getProductList();
        productCatalogue.AddProductToCart(productName);
    }

    @When("^Check out the \"([^\"]*)\" and submit order$")
    public void check_out_the_and_submit_order(String productName) throws InterruptedException {
        productCatalogue.ThredWait();
        productCatalogue.goToCartPage();
        CartPage cartPage = new CartPage(driver);
        boolean match = cartPage.VerifyProductDisplay(productName);
        Assert.assertTrue(match);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);

        cartPage.GoCheckOutPage();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.Countrydropdown();
        List<WebElement> countries = checkoutPage.countryList();
        checkoutPage.SelectCountry("Egypt");
        checkoutPage.PlaceOrder();
        confirmationPage = new ConfirmationPage(driver);
    }

    @Then("^\"([^\"]*)\" message is displayed on the ConfirmationPage$")
    public void message_is_displayed_on_the_confirmation_page(String expectedMessage) {
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase(expectedMessage));
        driver.close();
    }
    @Then ("^\"([^\"]*)\"message is displayed$")
    public void message_is_displayed(String expectedErrorMessage) {
        String actualErrorMessage = landingPage.getErrorMessage();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage);
        driver.close();
    }
}
