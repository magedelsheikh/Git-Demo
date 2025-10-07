package MagedAcademy.pageobjects;

import MagedAcademy.AbstractComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponents {

    WebDriver driver;
    public LandingPage(WebDriver driver) {
        super(driver);
        //initialization
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(id="userEmail")
    WebElement userEmail;

    @FindBy(id="userPassword")
    WebElement PasswordEle;

    @FindBy(id="login")
    WebElement submit;
    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;



    //Actions
    public ProductCatalogue logInApplication(String email, String password){
        userEmail.sendKeys(email);
        PasswordEle.sendKeys(password);
        submit.click();
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        return productCatalogue;


    }
    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client/");
    }
    public String getErrorMessage()
    {
        WaitErbElementToAppear(errorMessage);
        return errorMessage.getText();
    }

}
