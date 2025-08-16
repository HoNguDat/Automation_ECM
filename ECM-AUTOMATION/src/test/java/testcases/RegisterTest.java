package testcases;

import config.BaseTest;
import data.RegisterPageData;
import helpers.CaptureHelper;
import helpers.ExcelHelper;
import helpers.RecordHelper;
import helpers.TestListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;
import pages.RegisterPage;

import java.util.List;
import java.util.Map;

@Listeners(TestListener.class)
public class RegisterTest extends BaseTest {
    private SoftAssert softAssert;
    private WebDriver driver;
    private RegisterPage registerPage;
    private ExcelHelper excel;

    @Parameters("pagePath")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("Identity/Account/Register") String pagePath) throws Exception {
        driver = getDriver();
        driver.get(baseUrl + pagePath);
        registerPage = new RegisterPage(driver);
        softAssert = new SoftAssert();
        excel = new ExcelHelper();
        RecordHelper.startRecord("RegisterTest");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) throws Exception {
        if (ITestResult.FAILURE == result.getStatus()) {
            CaptureHelper.captureScreenshot(driver, result.getName());
        }
        RecordHelper.stopRecord();
    }

    @Test(priority = 0, description = "Display the correct title page")
    public void TC_Login_Register_01() {
        Assert.assertEquals(registerPage.GetPageTitle(), "GDD1.vn | Register");
    }

    @Test(priority = 1, description = "Display the correct url page")
    public void TC_Login_Register_02() {
        Assert.assertEquals(registerPage.GetPageLinkText(), "https://localhost:7001/Identity/Account/Register");
    }

    @Test(priority = 2, description = "Display the correct fields order and layout")
    public void TC_Login_Register_03() {
        for (String[] field : RegisterPageData.FIELDS) {
            String actualLabel = registerPage.GetLabelText(field[1]);
            softAssert.assertEquals(actualLabel, field[3], "Label mismatch for " + field[1]);
        }
        softAssert.assertAll();
    }

    @Test(priority = 3, description = "Required fields marked with *")
    public void TC_Login_Register_04() {
        for (String[] field : RegisterPageData.FIELDS) {
            softAssert.assertTrue(registerPage.LabelHasAsterisk(field[1]), "Missing * in label: " + field[1]);
        }
        softAssert.assertAll();
    }

    //   @Test(priority = 4, description = "Display the label link redirect Login page")
//     public void TC_Login_Register_05() {
//         softAssert.assertTrue(registerPage.CheckLinkRedirectLogin());
//     }
    @Test(priority = 4, description = "Display the correct placeholder text")
    public void TC_Login_Register_06() {
        for (String[] field : RegisterPageData.FIELDS) {
            String actualPlaceholder = registerPage.GetPlaceholder(field[0]);
            softAssert.assertEquals(actualPlaceholder, field[2], "Placeholder mismatch for " + field[0]);
        }
        softAssert.assertAll();
    }

    @Test(priority = 5, description = "Password and Confirm password fields displayed *")
    public void TC_Login_Register_07() {
        softAssert.assertTrue(registerPage.IsPasswordType());
        softAssert.assertAll();
    }

    @Test(priority = 6, description = "Supports keyboard navigation using Tab")
    public void TC_Login_Register_09() {
        RegisterPage registerPage = new RegisterPage(driver);
        List<WebElement> elements = registerPage.GetTabOrderElements();
        registerPage.FocusElement(elements.get(0));
        softAssert.assertEquals(registerPage.getActiveElement(), elements.get(0),
                "Focus ban đầu không đúng");
        for (int i = 0; i < elements.size() - 1; i++) {
            registerPage.PressTab();
            WebElement activeElement = registerPage.getActiveElement();
            String actualId = activeElement.getAttribute("id");
            String expectedId = RegisterPageData.ExpectedFieldNames[i + 1];
            softAssert.assertEquals(actualId, expectedId,
                    "Focus không đúng sau khi nhấn Tab từ field " + RegisterPageData.ExpectedFieldNames[i]);
        }
        softAssert.assertAll();
    }

    @Test(priority = 7, description = "Register with all valid fields")
    public void TC_Login_Register_10() {
        registerPage.EnterEmail("admintest@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("AdminTest");
        registerPage.EnterPhoneNumber("123456789");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        LoginPage loginPage = new LoginPage(driver);
        softAssert.assertEquals(loginPage.GetPageLinkText(), "https://localhost:7001/Identity/Account/Login");
        softAssert.assertAll();
    }

    @Test(priority = 8, description = "Register with all blank fields")
    public void TC_Login_Register_11() {
        registerPage.ClickRegisterButton();
        Map<String, String> expectedErrors = RegisterPageData.Messages_Required;
        for (Map.Entry<String, String> entry : expectedErrors.entrySet()) {
            String field = entry.getKey();
            String expectedMsg = entry.getValue();

            softAssert.assertTrue(registerPage.IsErrorMessageDisplayed(field),
                    "❌ Error not displayed for " + field);

            softAssert.assertEquals(registerPage.GetErrorMessage(field), expectedMsg,
                    "❌ Wrong error message for " + field);
        }

        softAssert.assertAll();
    }

    @Test(priority = 9, description = "Invalid email format")
    public void TC_Login_Register_12() {
        registerPage.EnterEmail("admingmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("Admin");
        registerPage.EnterPhoneNumber("123456789");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertEquals(registerPage.CheckValidationEmail(), "Please include an '@' in the email address. 'admingmail.com' is missing an '@'.");
        softAssert.assertAll();
    }

    @Test(priority = 10, description = "Email already exists")
    public void TC_Login_Register_13() {
        registerPage.EnterEmail("admin@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("Admin");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertEquals(registerPage.GetMessageRegister(), "Username 'admin@gmail.com' is already taken.");
        softAssert.assertAll();
    }

    @Test(priority = 11, description = "Password less than 6 characters")
    public void TC_Login_Register_14() {
        registerPage.EnterEmail("admin@gmail.com");
        registerPage.EnterPassword("Pa@1");
        registerPage.EnterConfirmPassword("Pa@1");
        registerPage.EnterFullName("Admin");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("password"),
                "❌ Error not displayed for " + "password");

        softAssert.assertEquals(registerPage.GetErrorMessage("password"), RegisterPageData.Password.InvalidLength(),
                "❌ Wrong error message for " + "password");
        softAssert.assertAll();
    }

    @Test(priority = 12, description = "Password exceeds 100 characters")
    public void TC_Login_Register_15() {
        registerPage.EnterEmail("admin1@gmail.com");
        String pass = "A" + "d".repeat(93) + "min123.";
        System.out.println("Long: " + pass.length());
        registerPage.EnterPassword(pass);
        registerPage.EnterConfirmPassword(pass);
        registerPage.EnterFullName("Admin1");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("password"),
                "❌ Error not displayed for " + "password");

        softAssert.assertEquals(registerPage.GetErrorMessage("password"), RegisterPageData.Password.InvalidLength(),
                "❌ Wrong error message for " + "password");
        softAssert.assertAll();
    }

    @Test(priority = 13, description = "Enter password with 99 characters")
    public void TC_Login_Register_16() {
        registerPage.EnterEmail("admin1@gmail.com");
        String pass = "A" + "d".repeat(91) + "min123.";
        System.out.println("Long: " + pass.length());
        registerPage.EnterPassword(pass);
        registerPage.EnterConfirmPassword(pass);
        registerPage.EnterFullName("Admin1");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        LoginPage loginPage = new LoginPage(driver);
        softAssert.assertEquals(loginPage.GetPageLinkText(), "https://localhost:7001/Identity/Account/Login");
        softAssert.assertAll();
    }

    @Test(priority = 14, description = "Confirm password does not match password")
    public void TC_Login_Register_17() {
        registerPage.EnterEmail("admin1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin1234.");
        registerPage.EnterFullName("Admin1");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("confirmPassword"),
                "❌ Error not displayed for " + "confirmPassword");

        softAssert.assertEquals(registerPage.GetErrorMessage("confirmPassword"), RegisterPageData.Password.ConfirmNotMatch(),
                "❌ Wrong error message for " + "confirmPassword");
        softAssert.assertAll();
    }

    @Test(priority = 15, description = "Full name is left empty")
    public void TC_Login_Register_18() {
        registerPage.EnterEmail("admin1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("fullName"),
                "❌ Error not displayed for " + "fullName");

        softAssert.assertEquals(registerPage.GetErrorMessage("fullName"), RegisterPageData.FullName.EmptyField(),
                "❌ Wrong error message for " + "fullName");
        softAssert.assertAll();
    }

    @Test(priority = 16, description = "Full name contains special characters")
    public void TC_Login_Register_19() {
        registerPage.EnterEmail("admin1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("Ho$ Ngu. Da$&");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("fullName"),
                "❌ Error not displayed for " + "fullName");

        softAssert.assertEquals(registerPage.GetErrorMessage("fullName"), RegisterPageData.FullName.InvalidFormat(),
                "❌ Wrong error message for " + "fullName");
        softAssert.assertAll();
    }

    @Test(priority = 17, description = "Phone number is left empty")
    public void TC_Login_Register_20() {
        registerPage.EnterEmail("admin1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("Admin");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("phoneNumber"),
                "❌ Error not displayed for " + "phoneNumber");

        softAssert.assertEquals(registerPage.GetErrorMessage("phoneNumber"), RegisterPageData.PhoneNumber.EmptyField(),
                "❌ Wrong error message for " + "phoneNumber");
        softAssert.assertAll();
    }

    @Test(priority = 18, description = "Phone number has less than 10 digits")
    public void TC_Login_Register_21() {
        registerPage.EnterEmail("admin1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("Admin");
        registerPage.EnterPhoneNumber("858");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("phoneNumber"),
                "❌ Error not displayed for " + "phoneNumber");

        softAssert.assertEquals(registerPage.GetErrorMessage("phoneNumber"), RegisterPageData.PhoneNumber.InvalidLength(),
                "❌ Wrong error message for " + "phoneNumber");
        softAssert.assertAll();
    }

    @Test(priority = 19, description = "Phone number exceeds 10 digits")
    public void TC_Login_Register_22() {
        registerPage.EnterEmail("admin1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("Admin");
        registerPage.EnterPhoneNumber("1234672345612346723456");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("phoneNumber"),
                "❌ Error not displayed for " + "phoneNumber");

        softAssert.assertEquals(registerPage.GetErrorMessage("phoneNumber"), RegisterPageData.PhoneNumber.InvalidLength(),
                "❌ Wrong error message for " + "phoneNumber");
        softAssert.assertAll();
    }

    @Test(priority = 20, description = "Phone number contains special characters")
    public void TC_Login_Register_23() {
        registerPage.EnterEmail("admin1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("Admin");
        registerPage.EnterPhoneNumber("082H875048");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("phoneNumber"),
                "❌ Error not displayed for " + "phoneNumber");

        softAssert.assertEquals(registerPage.GetErrorMessage("phoneNumber"), RegisterPageData.PhoneNumber.InvalidFormat(),
                "❌ Wrong error message for " + "phoneNumber");
        softAssert.assertAll();
    }

    @Test(priority = 21, description = "Address exceeds 255 characters")
    public void TC_Login_Register_24() {

    }

    @Test(priority = 22, description = "Address is left empty")
    public void TC_Login_Register_25() {
        registerPage.EnterEmail("admin1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("Admin");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.ClickRegisterButton();
        softAssert.assertTrue(registerPage.IsErrorMessageDisplayed("address"),
                "❌ Error not displayed for " + "address");

        softAssert.assertEquals(registerPage.GetErrorMessage("address"), RegisterPageData.Address.EmptyField(),
                "❌ Wrong error message for " + "address");
        softAssert.assertAll();
    }

    @Test(priority = 23, description = "Submit form using Enter key")
    public void TC_Login_Register_26() {
        registerPage.EnterEmail("admintest1@gmail.com");
        registerPage.EnterPassword("Admin123.");
        registerPage.EnterConfirmPassword("Admin123.");
        registerPage.EnterFullName("AdminTest1");
        registerPage.EnterPhoneNumber("1234567891");
        registerPage.EnterAddress("Go Vap, HCM");
        registerPage.EnterKeyRegister();
        LoginPage loginPage = new LoginPage(driver);
        softAssert.assertEquals(loginPage.GetPageLinkText(), "https://localhost:7001/Identity/Account/Login");
        softAssert.assertAll();
    }


}
