package testcases;

import config.BaseTest;
import data.RegisterPageData;
import helpers.CaptureHelper;
import helpers.ExcelHelper;
import helpers.RecordHelper;
import helpers.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.RegisterPage;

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

    //    @Test(priority = 4, description = "Display the label link redirect Login page")
//    public void TC_Login_Register_05() {
//        softAssert.assertTrue(registerPage.CheckLinkRedirectLogin());
//    }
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


}
