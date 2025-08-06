package base;

import java.io.IOException;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import Pages.AIandAutomationPage;
import Pages.SummitHomePage;
import Pages.SummitRegisterNowPage;
import Pages.SummitRegistrationPage;
import Utils.FileUtils;
import Utils.WebDriverUtils;

public class BaseTest {

    public static WebDriver driver;
    public WebDriverUtils wutils = new WebDriverUtils();
    public FileUtils futils = new FileUtils();
    public SummitHomePage shp;
    public SummitRegisterNowPage srnp;
    public SummitRegistrationPage regpage;
    public AIandAutomationPage aap;

    @BeforeMethod
    public void setUp() throws IOException {
    	
        String browser = futils.getDataFromPreConfigFile("Browser");
        String url = futils.getDataFromPreConfigFile("Url");
    	Logger logger = LogManager.getLogger(BaseTest.class);

       
        logger.info("Navigate the chrome browser");

        try {
            if (browser.equalsIgnoreCase("Chrome")) {
            	
                driver = new ChromeDriver();
                driver.manage().window().maximize();
                
            } else if (browser.equalsIgnoreCase("Firefox")) {
            	
                driver = new FirefoxDriver();
                
            }
            else {
            	
                throw new IllegalArgumentException("Browser not supported: " + browser);
            }

           
            shp = new SummitHomePage(driver);
            srnp = new SummitRegisterNowPage(driver);
            regpage = new SummitRegistrationPage(driver);
            aap = new AIandAutomationPage(driver);
           
            logger.info("Launch the URL ");
            driver.get(url);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); // Implicit wait for 20 seconds
          
            
        } catch (Exception e) {
            System.err.println("Error during WebDriver setup: " + e.getMessage());
            e.printStackTrace();
            if (driver != null) {
                driver.quit();
            }
            throw e;  
        }
    }

    @AfterMethod
    public void tearDown() {
        try {
        	
            System.out.println("Closing WebDriver...");
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
                
            }
            
        } catch (Exception e) {
        	
            System.err.println("Error during WebDriver teardown: " + e.getMessage());
            e.printStackTrace();
            
        }
    }
}
