package TestComponents;

import MagedAcademy.pageobjects.LandingPage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import static java.awt.geom.Path2D.contains;

public class BaseTest {

    public WebDriver driver;
    public LandingPage landingPage; // we declared it here to use it in the SubmitOrdertest class directly without re-declaring it there.

    public WebDriver IntializeDriver() throws IOException {
        //Properties class
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//main//java//MagedAcademy//Resources//GlobalData.properties");
        prop.load(fis);
        // this command to have the browser from the command line mvn test -Dbrowser=chrome
        // to run the project from firefox we will write mvn test C:\Users\maged\IdeaProjects\1SeleniumFrameWorkDesign> mvn test -PRegression-Dbrowser=firefox
        String browserName=System.getProperty("browser")!=null ? System.getProperty("browser"):prop.getProperty("browser");
        //this command to get the browser from the properties file
        //String browserName = prop.getProperty("browser");


        if (browserName.contains("chrome")) {
            ChromeOptions options = new ChromeOptions();
            WebDriverManager.chromedriver().setup();

            if(browserName.contains("headless")) {
                options.addArguments("--headless=new");  // Using the new headless mode
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--remote-allow-origins=*");
            }

            driver = new ChromeDriver(options);

            if(!browserName.contains("headless")) {
                driver.manage().window().maximize();
            }
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            System.setProperty("webdriver.edge.driver", "C:/Users/maged/Videos/msedgedriver.exe");// هنا بحط مكان ملف الايدج درايف اللى حملته
            driver = new EdgeDriver();

        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        return driver;
    }
    public List<HashMap<String, String>> GetJsondatatoMap(String filepath) throws IOException {
        //code to read data from json file
        //read json to string
        String jsonContent = FileUtils.readFileToString(new File(filepath),"UTF-8");
        //String to HashMap- Jackson Databind
        ObjectMapper mapper=new ObjectMapper();
        List<HashMap<String,String>> data=mapper.readValue(jsonContent,new TypeReference<List<HashMap<String,String>>>(){});
        return data;

    }
    //Screenshot can be implemented here also if we want to use it in all the tests in the submit orders class
    //we can use it in the base test also if we want to use it in all the classes
    public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
    {
        TakesScreenshot ts=(TakesScreenshot)driver;
        File source=ts.getScreenshotAs(OutputType.FILE);
        File file=new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
        FileUtils.copyFile(source,file);
        return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
    }

    @BeforeMethod(alwaysRun = true)
    public LandingPage lunchApplication() throws IOException {
        WebDriver driver = IntializeDriver();
        landingPage = new LandingPage(driver);
        landingPage.goTo();
        return landingPage;

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }


}
