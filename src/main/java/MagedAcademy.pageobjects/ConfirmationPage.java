package MagedAcademy.pageobjects;

import MagedAcademy.AbstractComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPage extends AbstractComponents {
    WebDriver driver;
    public ConfirmationPage(WebDriver driver)
    {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
        
    }
    By confirmMessage=By.cssSelector(".hero-primary");
    
    public String getConfirmationMessage()
    {
        WaitElementToAppear(confirmMessage);
        return driver.findElement(confirmMessage).getText();
    }

}
