package MagedAcademy.pageobjects;

import MagedAcademy.AbstractComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import java.util.List;

public class CartPage extends AbstractComponents {

WebDriver driver;
    public CartPage(WebDriver driver ) {
        super(driver);
        this.driver = driver;

        PageFactory.initElements(driver,this);

    }
    @FindBy (css=".cartSection h3")
    static List<WebElement> CartProducts;
    @FindBy (css=".totalRow button")
    WebElement checkoutBtn;

    public List<WebElement> getCartProducts()
    {
        return CartProducts;
    }
    public void goToCheckOut() {
        checkoutBtn.click();
    }

    public static boolean VerifyProductDisplay(String Zara) throws InterruptedException {
        boolean match = CartProducts.stream().anyMatch(prpr1 -> prpr1.getText().equalsIgnoreCase(Zara));
        return match;

    }
    public void GoCheckOutPage()
    {
        checkoutBtn.click();

    }

}
