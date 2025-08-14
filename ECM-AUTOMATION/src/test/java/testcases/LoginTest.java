package testcases;

import config.BaseTest;
import helpers.CaptureHelper;
import helpers.ExcelHelper;
import helpers.RecordHelper;
import helpers.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.LoginPage;

@Listeners(TestListener.class)
public class LoginTest extends BaseTest {
    private SoftAssert softAssert;
    private WebDriver driver;
    private LoginPage loginPage;
    private ExcelHelper excel;

    @Parameters("pagePath")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("Identity/Account/Login") String pagePath) throws Exception {
        driver = getDriver();
        driver.get(baseUrl + pagePath);
        loginPage = new LoginPage(driver);
        softAssert = new SoftAssert();
        excel = new ExcelHelper();
        RecordHelper.startRecord("LoginTest");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) throws Exception {
        if (ITestResult.FAILURE == result.getStatus()) {
            CaptureHelper.captureScreenshot(driver, result.getName());
        }
        RecordHelper.stopRecord();
    }

    @Test(priority = 0, description = "Display the correct title page")
    public void TC_Login_Register_29() {
        Assert.assertEquals(loginPage.GetPageTitle(), "GDD1.vn | Login");
    }

    @Test(priority = 1, description = "Display the correct url page")
    public void TC_Login_Register_30() {
        Assert.assertEquals(loginPage.GetPageLinkText(), "https://localhost:7001/Identity/Account/Login");
    }

    @Test(priority = 2)
    public void TestHeadingTag() {
        Assert.assertEquals(loginPage.GetHeadingTag(), "Login");
    }

    @Test(priority = 3)
    public void TestLabelEmail() {
        Assert.assertEquals(loginPage.GetLabelEmail(), "Email");
    }

    @Test(priority = 4)
    public void TestLabelPassword() {
        Assert.assertEquals(loginPage.GetLabelPassword(), "Password");
    }

    @Test(priority = 5)
    public void CheckPasswordType() {
        Assert.assertTrue(loginPage.CheckPasswordType());
    }

    @Test(priority = 6)
    public void CheckTypeCheckbox() {
        Assert.assertTrue(loginPage.CheckTypeCheckBox());
    }

    @Test(priority = 7)
    public void CheckCLickCheckbox() {
        Assert.assertTrue(loginPage.CheckClickCheckBox());
    }

    @Test(priority = 8)
    public void CheckTextButtonLogin() {
        Assert.assertEquals(loginPage.GetTextButtonLogin(), "Log in");
    }

    @Test(priority = 9)
    public void TC_Login_Register_38() {
        loginPage.EnterEmail("admin@gmail.com");
        loginPage.EnterPassword("Admin123.");
        loginPage.ClickButtonLogin();

        HomePage homePage = new HomePage(driver);
        softAssert.assertEquals(homePage.GetPageLinkText(), "https://localhost:7001/");
        softAssert.assertEquals(homePage.GetLabelHello(), "Hello admin@gmail.com!");
        softAssert.assertAll();
    }


    @Test(priority = 10)
    public void TC_Login_Register_39() {
        SoftAssert softAssert = new SoftAssert();
        loginPage.EnterPassword("NgDat4102.");
        loginPage.ClickButtonLogin();
        softAssert.assertTrue(loginPage.CheckMessageInputEmail());
        softAssert.assertEquals(loginPage.GetTextMessageEmail(), "Email is required.");

    }

    @Test(priority = 11)
    public void TC_Login_Register_40() {
        loginPage.EnterEmail("hongudat@gmail.com");
        loginPage.ClickButtonLogin();
        softAssert.assertTrue(loginPage.CheckMessageInputPassword());
        softAssert.assertEquals(loginPage.GetTextMessagePassword(), "Password is required.");
        softAssert.assertAll();
    }

    @Test(priority = 12, description = "Login with all blank fields")
    public void TC_Login_Register_41() {
        loginPage.ClickButtonLogin();
        Assert.assertTrue(loginPage.CheckMessageInputEmail());
        Assert.assertTrue(loginPage.CheckMessageInputPassword());
    }

    @Test(priority = 13)
    public void TC_Login_Register_42() {
        loginPage.EnterEmail("hngd^gmail.com");
        loginPage.EnterPassword("NgDat4102.");
        loginPage.ClickButtonLogin();
        softAssert.assertTrue(loginPage.CheckMessageInputEmail());
        softAssert.assertEquals(loginPage.GetTextMessageEmail(), "The Email field is not a valid e-mail address.");
        softAssert.assertAll();
    }

    @Test(priority = 14)
    public void TC_Login_Register_43() {
        loginPage.EnterEmail("hngd@gmail.com");
        loginPage.EnterPassword("NgDat4102.");
        loginPage.ClickButtonLogin();
        softAssert.assertTrue(loginPage.CheckMessageLogin());
        softAssert.assertEquals(loginPage.GetTextMessageLogin(), "Login failed, invalid email or password.");
        softAssert.assertAll();
    }

    @Test(priority = 15)
    public void TC_Login_Register_44() {
        loginPage.EnterEmail("Admin@gmail.com");
        loginPage.EnterPassword("Admin");
        loginPage.ClickButtonLogin();
        softAssert.assertTrue(loginPage.CheckMessageLogin());
        softAssert.assertEquals(loginPage.GetTextMessageLogin(), "Login failed, invalid email or password.");
        softAssert.assertAll();
    }

    @Test(priority = 16)
    public void TC_Login_Register_45() {
        loginPage.EnterEmail("Ain@gmail.com");
        loginPage.EnterPassword("Admin");
        loginPage.ClickButtonLogin();
        softAssert.assertTrue(loginPage.CheckMessageLogin());
        softAssert.assertEquals(loginPage.GetTextMessageLogin(), "Login failed, invalid email or password.");
        softAssert.assertAll();
    }

    @Test(priority = 17)
    public void TC_Login_Register_46() {
        loginPage.EnterEmail("Admin        @gmail.com");
        loginPage.EnterPassword("Admin123.");
        loginPage.ClickButtonLogin();
        softAssert.assertTrue(loginPage.CheckMessageInputEmail());
        softAssert.assertEquals(loginPage.GetTextMessageEmail(), "Invalid email format.");
        softAssert.assertAll();
    }

    @Test(priority = 18)
    public void TC_Login_Register_51() {
        loginPage.EnterEmail("admin@gmail.com");
        loginPage.EnterPassword("Admin123.");
        loginPage.EnterKeyLogin();
        HomePage homePage = new HomePage(driver);
        softAssert.assertEquals(homePage.GetPageLinkText(), "https://localhost:7001/");
        softAssert.assertEquals(homePage.GetLabelHello(), "Hello admin@gmail.com!");
        softAssert.assertAll();
    }

    @Test(priority = 19)
    public void TC_Login_Register_52() {
        loginPage.EnterEmail("Admin@gmail.com");
        loginPage.EnterPassword("Admin123.");
        loginPage.ClickButtonLogin();
        HomePage homePage = new HomePage(driver);
        softAssert.assertEquals(homePage.GetPageLinkText(), "https://localhost:7001/");
        softAssert.assertEquals(homePage.GetLabelHello(), "Hello admin@gmail.com!");
        softAssert.assertAll();
    }
}
