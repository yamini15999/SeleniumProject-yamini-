package Base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class BaseTest {

    public WebDriver driver;

    /*@BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com/login");
        */
        Properties prop;

        @BeforeMethod
        public void setUp() {
            prop = ConfigReader.initProperties();

            String browser = prop.getProperty("browser");
            String url = prop.getProperty("url");

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get(url);
        }
    

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}