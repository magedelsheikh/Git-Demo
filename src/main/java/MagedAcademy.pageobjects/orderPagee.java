package MagedAcademy.pageobjects;

import MagedAcademy.AbstractComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class orderPagee extends AbstractComponents {
    WebDriver driver;

    public orderPagee(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "td:nth-child(3)") //td:nth-child(3)
    private static List<WebElement> ProductNames;

    @FindBy(css = "[routerlink*='myorders']")
    WebElement Headers;


    public static boolean VerifyOrderDisplay(String Zara) throws InterruptedException {
        boolean match = ProductNames.stream().anyMatch(prpr1 -> prpr1.getText().equalsIgnoreCase(Zara));
        return match;

    }
}
