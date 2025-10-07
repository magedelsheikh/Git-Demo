package MagedAcdemy;

import MagedAcademy.pageobjects.CartPage;
import MagedAcademy.pageobjects.ProductCatalogue;
import TestComponents.BaseTest;
import TestComponents.Retry;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static MagedAcademy.pageobjects.CartPage.VerifyProductDisplay;

public class ErrorValidation extends BaseTest {
    @Test (groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
    public void loginErrorValidation() throws InterruptedException, java.io.IOException {
        //Stracture

        //LandingPage landingPage=lunchApplication(); //due to return type in BaseTest we made it LandingPage to call it to the main submit order test.


        //Login page from pom

        landingPage.logInApplication("magedunix@outlook.com", "P@ssw0rr");

        String ErrorMessage=landingPage.getErrorMessage();
        Assert.assertEquals("Incorrect email password.",landingPage.getErrorMessage());
        System.out.println(landingPage.getErrorMessage());


    }
    @Test
    public void ProductErrorValidation() throws InterruptedException, java.io.IOException {
        //Stracture

        //LandingPage landingPage=lunchApplication(); //due to return type in BaseTest we made it LandingPage to call it to the main submit order test.


        //Login page from pom


        landingPage.logInApplication("magedunix@outlook.com", "P@ssw0rd");

        //List of products
        String Zara="ZARA COAT 3";
        String SecondADIDAS="ADIDAS ORIGINAL";

        //List of products from POM
        ProductCatalogue productCatalogue=new ProductCatalogue(driver);
        List<WebElement> Products=productCatalogue.getProductList();



        //Add to cart from POM
        productCatalogue.AddProductToCart(Zara);
        productCatalogue.AddProductToCart(SecondADIDAS);


        //go to cart from POM
        productCatalogue.ThredWait();
        productCatalogue.goToCartPage();



        //Assert products in Cart from POM
        CartPage cartPage=new CartPage(driver);
        boolean match = VerifyProductDisplay("Zara3");
        Assert.assertFalse(match);
        boolean match2 = VerifyProductDisplay(SecondADIDAS);
        Assert.assertTrue(match2);
        System.out.println(match);



    }

}
