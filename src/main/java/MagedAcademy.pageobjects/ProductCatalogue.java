package MagedAcademy.pageobjects;

import MagedAcademy.AbstractComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCatalogue extends AbstractComponents {

    WebDriver driver;
    public ProductCatalogue(WebDriver driver) {
        //initialization
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

//List<WebElement> Products=driver.findElements(By.cssSelector(".col-sm-10"));
    @FindBy(css=".col-sm-10")
     List<WebElement> Products;


    By ProductsBy=By.cssSelector(".col-sm-10");
    By addToCart=By.cssSelector(".rounded:last-of-type");
    By toastMessage=By.cssSelector("#toast-container");
    By Spinner=By.cssSelector(".ng-animating");




    //Actions
    public List<WebElement>getProductList()
    {
        return Products;
    }

    public WebElement GetProductByName(String Zara)
    {
        WebElement Prod=getProductList().stream().filter(Product->Product.findElement(By.cssSelector("b"))
                .getText().equals(Zara)).findFirst().orElse(null);
        return Prod;
    }

    public void AddProductToCart(String Zara)
    {
        WebElement Prod=GetProductByName(Zara);
        Prod.findElement(addToCart).click();
        WaitElementToAppear(toastMessage);
        WaitElementToDisappear(Spinner);
    }







}
