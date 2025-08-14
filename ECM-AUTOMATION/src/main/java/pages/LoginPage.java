package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions action;

    private final By headingTag = By.xpath("//h2[normalize-space()='Log in']");
    private final By labelEmail = By.xpath("//label[normalize-space()='Email']");
    private final By inputEmail = By.xpath("//input[@id='Input_Email']");
    private final By labelPassword = By.xpath("//label[normalize-space()='Password']");
    private final By inputPassword = By.xpath("//input[@id='Input_Password']");
    private final By checkboxRemember = By.xpath("//input[@id='Input_RememberMe']");
    private final By textCheckBox = By.xpath("//label[normalize-space()='Remember me?']");
    private final By buttonLogin = By.xpath("//button[@id='login-submit']");
    private final By messageInputEmail = By.xpath("//span[@id='Input_Email-error']");
    private final By messageInputPassword = By.xpath("//span[@id='Input_Password-error']");
    private final By messageLogin = By.xpath("//li[normalize-space()='Invalid login attempt.']");

    public LoginPage(WebDriver driver) {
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

    public String GetLabelEmail() {
        return driver.findElement(labelEmail).getText();
    }

    public String GetLabelPassword() {
        return driver.findElement(labelPassword).getText();
    }

    public boolean CheckPasswordType() {
        System.out.println("Password type: " + driver.findElement(inputPassword).getAttribute("type"));
        return driver.findElement(inputPassword).getAttribute("type").equals("password");
    }

    public boolean CheckTypeCheckBox() {
        return driver.findElement(checkboxRemember).getAttribute("type").equals("checkbox");
    }

    public boolean CheckClickCheckBox() {
        Boolean checkIsSelected = driver.findElement(checkboxRemember).isSelected();
        if (!checkIsSelected) {
            driver.findElement(checkboxRemember).click();
            return true;
        }
        return false;
    }

    public String GetTextCheckBox() {
        return driver.findElement(textCheckBox).getText();
    }

    public String GetTextButtonLogin() {
        return driver.findElement(buttonLogin).getText();
    }

    public String GetTextMessageLogin() {
        return driver.findElement(messageLogin).getText();
    }

    public String GetTextMessageEmail() {
        return driver.findElement(messageInputEmail).getText();
    }

    public String GetTextMessagePassword() {
        return driver.findElement(messageInputPassword).getText();
    }


    public void LoginWithAllBlankFields() {
        driver.findElement(inputEmail).clear();
        driver.findElement(inputPassword).clear();
        driver.findElement(buttonLogin).clear();
    }

    public void ClickButtonLogin() {
        driver.findElement(buttonLogin).click();
    }

    public void EnterKeyLogin() {
        action.sendKeys(Keys.ENTER).build().perform();
    }

    public void EnterEmail(String email) {
        driver.findElement(inputEmail).clear();
        driver.findElement(inputEmail).sendKeys(email);
    }

    public void EnterPassword(String password) {
        driver.findElement(inputPassword).clear();
        driver.findElement(inputPassword).sendKeys(password);
    }

    public Boolean CheckMessageInputEmail() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(messageInputEmail));
        return driver.findElement(messageInputEmail).isDisplayed();
    }

    public Boolean CheckMessageInputPassword() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(messageInputPassword));
        return driver.findElement(messageInputPassword).isDisplayed();
    }

    public Boolean CheckMessageLogin() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(messageLogin));
        return driver.findElement(messageLogin).isDisplayed();
    }
}
