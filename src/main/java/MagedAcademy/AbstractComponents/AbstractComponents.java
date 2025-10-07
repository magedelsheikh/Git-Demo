package MagedAcademy.AbstractComponents;

import MagedAcademy.pageobjects.orderPagee;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



import java.time.Duration;
import java.util.List;

public class AbstractComponents {
    WebDriver driver;

    public AbstractComponents(WebDriver driver) {
       this.driver = driver;
       PageFactory.initElements(driver, this);

    }

    @FindBy(css = "[routerlink*='cart']")
    WebElement cartHeader;
    @FindBy(css = "[routerlink*='myorders']")
    WebElement Headers;
    @FindBy(css = ".cartSection h3")
    List<WebElement> CartProducts;

    public AbstractComponents() {
    }


    public void WaitElementToAppear(By findBy) {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
        w.until(ExpectedConditions.visibilityOfElementLocated(findBy));

    }

    public void WaitErbElementToAppear(WebElement findBy)//use this when we have WebElement not By for error handling toast message
    {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
        w.until(ExpectedConditions.visibilityOf(findBy));

    }

    public void WaitElementToDisappear(By findBy) {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));
        w.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOf(driver.findElement(findBy)));

    }

    public void ThredWait() throws InterruptedException {
        Thread.sleep(2000);
    }

    public void goToCartPage() {
        cartHeader.click();
    }

    public List<WebElement> CartProducts() {
        return CartProducts;
    }

    public orderPagee goToOrdersPage() {
        Headers.click();
        orderPagee orderPagee = new orderPagee(driver);
        return orderPagee;



    }
}





