package MagedAcademy.pageobjects;

import MagedAcademy.AbstractComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckoutPage extends AbstractComponents {
    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//input[@placeholder='Select Country']")
     WebElement country;
    @FindBy(css = ".ta-item span")
    List<WebElement> option;
    @FindBy(css = ".action__submit")
    WebElement SubmitOrder;


    public void Countrydropdown() {
        country.sendKeys("eg");
    }
    public List<WebElement>countryList() {
        return option;
    }
    public void SelectCountry(String Egypt) {
        countryList().stream().filter(option1 -> option1.getText().equalsIgnoreCase("Egypt")).findFirst().orElse(null).click();
    }

    public void PlaceOrder()
    {
        SubmitOrder.click();
    }


}
