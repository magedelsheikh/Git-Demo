package MagedAcdemy;

import MagedAcademy.pageobjects.*;
import TestComponents.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static MagedAcademy.pageobjects.CartPage.VerifyProductDisplay;

public class SubmitOrderTest2 extends BaseTest {
    @Test
    public void SubmitOrder() throws InterruptedException, java.io.IOException {
        //Stracture

        LandingPage landingPage=lunchApplication(); //due to return type in BaseTest we made it LandingPage to call it to the main submit order test.
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver=new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
       // WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));

        //Login info
       // driver.get("https://rahulshettyacademy.com/client/");
//        driver.findElement(By.id("userEmail")).sendKeys("magedunix@outlook.com");
//        driver.findElement(By.id("userPassword")).sendKeys("P@ssw0rd");
//        driver.findElement(By.id("login")).click();

        //Login page from pom

//        LandingPage landingPage=new LandingPage(driver);
//        landingPage.goTo();

        landingPage.logInApplication("magedunix@outlook.com", "P@ssw0rd");

        //List of products
        String Zara="ZARA COAT 3";
        String SecondADIDAS="ADIDAS ORIGINAL";
        //String ADIDAS="ADIDAS ORIGINAL";
//        List<WebElement> Products=driver.findElements(By.cssSelector(".col-sm-10"));
        //WebElement Prod=Products.stream().filter(Product->Product.findElement(By.cssSelector("b")).
              //  getText().equals(Zara)).findFirst().orElse(null);

        //List of products from POM
       ProductCatalogue productCatalogue=new ProductCatalogue(driver);
       List<WebElement> Products=productCatalogue.getProductList();


        //Add to Cart
       // Prod.findElement(By.cssSelector(".rounded:last-of-type")).click();
       // w.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
       // w.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

        //Add to cart from POM
        productCatalogue.AddProductToCart(Zara);
        productCatalogue.AddProductToCart(SecondADIDAS);


        //Go to Cart
        //driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

        //go to cart from POM
        productCatalogue.ThredWait();
        productCatalogue.goToCartPage();


        //Assert products in Cart
//        List<WebElement> CartProducts= driver.findElements(By.cssSelector(".cartSection h3")); //parent div(.) class(cartSection) childs(h3)
//        boolean match=CartProducts.stream().anyMatch(prpr1-> prpr1.getText().equalsIgnoreCase(Zara));
//        Assert.assertTrue(match);


        //Assert products in Cart from POM
        CartPage cartPage=new CartPage(driver);
        boolean match = VerifyProductDisplay(Zara);
        Assert.assertTrue(match);
        boolean match2 = VerifyProductDisplay(SecondADIDAS);
        Assert.assertTrue(match2);


        //Java script to scroll page until the check out button appear
        JavascriptExecutor js= (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);

        //Check out
       // driver.findElement(By.cssSelector(".totalRow button")).click();

        //check out from POM
       cartPage.GoCheckOutPage();


        //Select country
       // driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("eg");
       // List<WebElement> option = driver.findElements(By.cssSelector(".ta-item span"));
        //option.stream().filter(option1 -> option1.getText().equalsIgnoreCase("Egypt")).findFirst().orElse(null).click();

        //Select country from POM
          CheckoutPage checkoutPage=new CheckoutPage(driver);
          checkoutPage.Countrydropdown();
          checkoutPage.countryList();
          checkoutPage.SelectCountry("Egypt");

        //Place order
       // driver.findElement(By.cssSelector(".action__submit")).click();

        //Place order from POM
         checkoutPage.PlaceOrder();

        //Confirmation message
        //String confirmMessage=driver.findElement(By.cssSelector(".hero-primary")).getText();

        //Confirmation message from POM
        ConfirmationPage confirmationPage = new ConfirmationPage(driver);
        String confirmMessage = confirmationPage.getConfirmationMessage();

        //Assert the confirmation message
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
       // driver.close();











    }

}
