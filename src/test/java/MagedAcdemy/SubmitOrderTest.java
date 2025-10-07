package MagedAcdemy;

import MagedAcademy.pageobjects.*;
import TestComponents.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import static MagedAcademy.pageobjects.CartPage.VerifyProductDisplay;

public class SubmitOrderTest extends BaseTest {
    String Zara = "ZARA COAT 3";
    String SecondADIDAS = "ADIDAS ORIGINAL";

    @Test (dataProvider="getData",groups ={"purchaseOrders"})
    public void SubmitOrder(HashMap<String,String> input) throws InterruptedException, java.io.IOException
    {

        landingPage.logInApplication(input.get("email"), input.get("password"));


        //List of products from POM
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        List<WebElement> Products = productCatalogue.getProductList();


        //Add to cart from POM
        productCatalogue.AddProductToCart(input.get("product01"));
        productCatalogue.AddProductToCart(input.get("product02"));
        //productCatalogue.AddProductToCart(SecondADIDAS);


        //go to cart from POM
        productCatalogue.ThredWait();
        productCatalogue.goToCartPage();


        //Assert products in Cart from POM
        CartPage cartPage = new CartPage(driver);
        boolean match = VerifyProductDisplay(input.get("product01"));
        Assert.assertTrue(match);
        boolean match2 = VerifyProductDisplay(input.get("product02"));
        Assert.assertTrue(match2);


        //Java script to scroll page until the check out button appear
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);


        //check out from POM
        cartPage.GoCheckOutPage();

        //Select country from POM
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.Countrydropdown();
        checkoutPage.countryList();
        checkoutPage.SelectCountry("Egypt");


        //Place order from POM
        checkoutPage.PlaceOrder();

        //Confirmation message from POM
        ConfirmationPage confirmationPage = new ConfirmationPage(driver);
        String confirmMessage = confirmationPage.getConfirmationMessage();

        //Assert the confirmation message
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
        // driver.close();

    }

    //to assure that the order is in the order history
    @Test(dependsOnMethods = {"SubmitOrder"})
    public void OrderHistoryTest() throws InterruptedException, java.io.IOException
    {
        ProductCatalogue productCatalogue=landingPage.logInApplication("magedunix@outlook.com", "P@ssw0rd");
        orderPagee orderPagee=productCatalogue.goToOrdersPage();
        Assert.assertFalse(orderPagee.VerifyOrderDisplay(Zara));

    }


    //Data provider can be implemented here also if we want to use it in all the tests in the submit orders class
    @DataProvider
    public Object[][] getData() throws IOException //we chosce object because we have different data types (string int etc)
    {
        //في لغة الجافا، HashMap هي فئة (Class) تنفذ واجهة Map وتكون جزءًا من إطار عمل المجموعات (Java Collections Framework). تُستخدم لتخزين البيانات على شكل أزواج مفتاح-قيمة
        /*HashMap<String,String> map=new HashMap<String, String>();
        map.put("email","mamarwaheedibrahim@gmail.com");
        map.put("password","Tag142019");
        map.put("product01","ZARA COAT 3");
        map.put("product02","ADIDAS ORIGINAL");

        HashMap<String,String> map1=new HashMap<String, String>();
        map1.put("email","magedunix@outlook.com");
        map1.put("password","P@ssw0rd");
        map1.put("product01","ADIDAS ORIGINAL");
        map1.put("product02","ADIDAS ORIGINAL");*/
        List <HashMap<String,String>>data=GetJsondatatoMap(System.getProperty("user.dir")+"//src//test//java//Data//PurchaseOrder.json");
        return new Object[][]  {{data.get(0)},{data.get(1)}}; //to return the data in the json file to the test


        /*
        this is the old data provider before using hashmap
        public Object[][] getData()
        {
            return new Object[][] {{"mamarwaheedibrahim@gmail.com","Tag142019","ZARA COAT 3"},{"magedunix@outlook.com","P@ssw0rd","ADIDAS ORIGINAL"}};
            }
         */




    }
}
