package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions action;

    private final By headingTag = By.xpath("//h1[normalize-space()='Create a new account']");
    private final By labelEmail = By.xpath("//label[normalize-space()='Email']");
    private final By inputEmail = By.xpath("//input[@id='Input_Email']");
    private final By labelPassword = By.xpath("//label[normalize-space()='Password']");
    private final By inputPassword = By.xpath("//input[@id='Input_Password']");
    private final By labelConfirmPassword = By.xpath("//label[normalize-space()='Confirm Password']");
    private final By inputConfirmPassword = By.xpath("//input[@id='Input_ConfirmPassword']");
    private final By labelFullName = By.xpath("//label[normalize-space()='Full name']");
    private final By inputFullName = By.xpath("//input[@id='Input_FullName']");
    private final By labelPhone = By.xpath("//label[normalize-space()='Phone number']");
    private final By inputPhone = By.xpath("//input[@id='Input_PhoneNumber']");
    private final By labelAddress = By.xpath("//label[normalize-space()='Address']");
    private final By inputAddress = By.xpath("//input[@id='Input_Address']");
    private final By buttonRegister = By.xpath("//button[@id='registerSubmit']");
    private final By redirectLogin = By.cssSelector("label[for='Login']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        action = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String GetPageLinkText() {
        return driver.getCurrentUrl();
    }

    public String GetPageTitle() {
        return driver.getTitle();
    }

    public String GetHeadingTag() {
        return driver.findElement(headingTag).getText();
    }

    public String GetPlaceholder(String cssSelector) {
        return driver.findElement(By.cssSelector(cssSelector)).getAttribute("placeholder");
    }

    public String GetLabelText(String cssSelector) {
        return driver.findElement(By.cssSelector(cssSelector)).getText();
    }

    public boolean LabelHasAsterisk(String cssSelector) {
        return GetLabelText(cssSelector).contains("*");
    }

    public boolean IsPasswordType() {
        return driver.findElement(inputPassword).getAttribute("type").contains("password") && driver.findElement(inputConfirmPassword).getAttribute("type").contains("password");
    }
}
