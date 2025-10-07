package MagedAcdemy;

import MagedAcademy.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class StandAloneBase {
    public static void main(String[] args) throws InterruptedException {
        //Stracture
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(3));

        //Login info
        driver.get("https://rahulshettyacademy.com/client/");
        driver.findElement(By.id("userEmail")).sendKeys("magedunix@outlook.com");
        driver.findElement(By.id("userPassword")).sendKeys("P@ssw0rd");
        driver.findElement(By.id("login")).click();

        //Loginpage from pom
        LandingPage landingPage=new LandingPage(driver);

        //List of products
        String Zara="ZARA COAT 3";
        //String ADIDAS="ADIDAS ORIGINAL";
        List<WebElement> Products=driver.findElements(By.cssSelector(".col-sm-10"));
        WebElement Prod=Products.stream().filter(Product->Product.findElement(By.cssSelector("b")).
                getText().equals(Zara)).findFirst().orElse(null);

        //Add to Cart
        Prod.findElement(By.cssSelector(".rounded:last-of-type")).click();
        w.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
        w.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

        //Go to Cart
        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

        //Assert products in Cart
        List<WebElement> CartProducts= driver.findElements(By.cssSelector(".cartSection h3")); //parent div(.) class(cartSection) childs(h3)
        boolean match=CartProducts.stream().anyMatch(prpr1-> prpr1.getText().equalsIgnoreCase(Zara));
        Assert.assertTrue(match);
        Thread.sleep(2000);

        //Java script to scroll page until the check out button appear
        JavascriptExecutor js= (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);

        //Check out
        driver.findElement(By.cssSelector(".totalRow button")).click();

        //Select country
        driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("eg");
        List<WebElement> option = driver.findElements(By.cssSelector(".ta-item span"));
        option.stream().filter(option1 -> option1.getText().equalsIgnoreCase("Egypt")).findFirst().orElse(null).click();

        //Place order
        driver.findElement(By.cssSelector(".action__submit")).click();
        String confirmMessage=driver.findElement(By.cssSelector(".hero-primary")).getText();

        //Assert the confirmation message
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
       // driver.close();











    }

}
