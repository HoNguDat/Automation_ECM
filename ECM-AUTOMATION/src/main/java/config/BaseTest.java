package config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.util.concurrent.TimeUnit;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;

    public WebDriver getDriver() {
        return driver;
    }

    private void setDriver(String browserType, String baseUrl) {
        switch (browserType.toLowerCase()) {
            case "chrome":
                driver = initChromeDriver(baseUrl);
                break;
            case "edge":
                driver = initEdgeDriver(baseUrl);
                break;
            default:
                System.out.println("Invalid browser: " + browserType + ". Launching Chrome by default.");
                driver = initChromeDriver(baseUrl);
        }
    }

    private WebDriver initChromeDriver(String baseUrl) {
        System.out.println("Launching Chrome browser...");
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Downloads\\IDE\\chromedriver-win64\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--allow-insecure-localhost");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(20, TimeUnit.SECONDS);
        driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
        return driver;
    }

    private WebDriver initEdgeDriver(String baseUrl) {
        System.out.println("Launching Edge browser...");
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Admin\\Downloads\\IDE\\msedgedriver.exe");
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--allow-insecure-localhost");
        WebDriver drivers = new EdgeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(20, TimeUnit.SECONDS);
        driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
        return driver;
    }

    @Parameters({"browserType", "baseUrl"})
    @BeforeClass(alwaysRun = true)
    public void initializeTestSetup(@Optional("chrome") String browserType,
                                    @Optional("https://localhost:7001/") String baseUrl) {
        this.baseUrl = baseUrl;
        setDriver(browserType, baseUrl);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() throws InterruptedException {
        if (driver != null) {
            Thread.sleep(2000);
            driver.quit();
        }
    }
}
