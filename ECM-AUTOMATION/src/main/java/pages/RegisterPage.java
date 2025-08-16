package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions action;

    private final By headingTag = By.xpath("//h1[normalize-space()='Create a new account']");
    private final By labelEmail = By.xpath("//label[normalize-space()='Email']");
    private final By inputEmail = By.cssSelector("#Input_Email");
    private final By labelPassword = By.xpath("//label[normalize-space()='Password']");
    private final By inputPassword = By.cssSelector("#Input_Password");
    private final By labelConfirmPassword = By.xpath("//label[normalize-space()='Confirm Password']");
    private final By inputConfirmPassword = By.cssSelector("#Input_ConfirmPassword");
    private final By labelFullName = By.xpath("//label[normalize-space()='Full name']");
    private final By inputFullName = By.cssSelector("#Input_FullName");
    private final By labelPhone = By.xpath("//label[normalize-space()='Phone number']");
    private final By inputPhone = By.cssSelector("#Input_PhoneNumber");
    private final By labelAddress = By.xpath("//label[normalize-space()='Address']");
    private final By inputAddress = By.cssSelector("#Input_Address");
    private final By buttonRegister = By.xpath("//button[@id='registerSubmit']");
    private final By redirectLogin = By.cssSelector("label[for='Login']");
    private final By messageEmail = By.cssSelector(".text-danger.field-validation-error[data-valmsg-for='Input.Email']");
    private final By messagePassword = By.cssSelector(".text-danger.field-validation-error[data-valmsg-for='Input.Password']");
    private final By messageConfirmPassword = By.cssSelector(".text-danger.field-validation-error");
    private final By messageFullName = By.cssSelector(".text-danger.field-validation-error[data-valmsg-for='Input.FullName']");
    private final By messagePhoneNumber = By.cssSelector(".text-danger.field-validation-error[data-valmsg-for='Input.PhoneNumber']");
    private final By messageAddress = By.cssSelector(".text-danger.field-validation-error[data-valmsg-for='Input.Address']");
    private final By messageRegister = By.cssSelector("li:nth-child(1)");
    public Map<String, By> ErrorLocators = Map.of(
            "email", messageEmail,
            "password", messagePassword,
            "confirmPassword", messageConfirmPassword,
            "fullName", messageFullName,
            "phoneNumber", messagePhoneNumber,
            "address", messageAddress
    );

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

    public WebElement GetEmailInput() {
        return driver.findElement(inputEmail);
    }

    public WebElement GetPasswordInput() {
        return driver.findElement(inputPassword);
    }

    public WebElement GetConfirmPasswordInput() {
        return driver.findElement(inputConfirmPassword);
    }

    public WebElement GetFullNameInput() {
        return driver.findElement(inputFullName);
    }

    public WebElement GetPhoneInput() {
        return driver.findElement(inputPhone);
    }

    public WebElement GetAddressInput() {
        return driver.findElement(inputAddress);
    }

    public WebElement GetRegisterButton() {
        return driver.findElement(buttonRegister);
    }

    public List<WebElement> GetTabOrderElements() {
        return List.of(
                GetEmailInput(),
                GetPasswordInput(),
                GetConfirmPasswordInput(),
                GetFullNameInput(),
                GetPhoneInput(),
                GetAddressInput(),
                GetRegisterButton()
        );
    }

    public void FocusElement(WebElement element) {
        element.click();
    }

    public WebElement getActiveElement() {
        return driver.switchTo().activeElement();
    }

    public void PressTab() {
        getActiveElement().sendKeys(Keys.TAB);
    }

    public String GetErrorMessage(String fieldName) {
        return driver.findElement(ErrorLocators.get(fieldName)).getText().trim();
    }

    public boolean IsErrorMessageDisplayed(String fieldName) {
        return driver.findElement(ErrorLocators.get(fieldName)).isDisplayed();
    }

    public void ClickRegisterButton() {
        WebElement element = driver.findElement(buttonRegister);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).click().perform();
    }

    public void EnterKeyRegister() {
        action.sendKeys(Keys.ENTER).build().perform();
    }

    public void EnterEmail(String email) {
        driver.findElement(inputEmail).sendKeys(email);
    }

    public void EnterPassword(String password) {
        driver.findElement(inputPassword).sendKeys(password);
    }

    public void EnterConfirmPassword(String confirmPassword) {
        driver.findElement(inputConfirmPassword).sendKeys(confirmPassword);
    }

    public void EnterFullName(String fullName) {
        driver.findElement(inputFullName).sendKeys(fullName);
    }

    public void EnterPhoneNumber(String phoneNumber) {
        driver.findElement(inputPhone).sendKeys(phoneNumber);
    }

    public void EnterAddress(String address) {
        driver.findElement(inputAddress).sendKeys(address);
    }

    public String CheckValidationEmail() {
        WebElement emailInput = driver.findElement(inputEmail);
        String validationMsg = (String) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].validationMessage;", emailInput);
        return validationMsg;
    }

    public String GetMessageRegister() {
        return driver.findElement(messageRegister).getText();
    }
}
