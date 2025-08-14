package helpers;

import com.aventstack.extentreports.Status;
import config.BaseTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.ExtentManager;
import reports.ExtentTestManager;

public class TestListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();
        if (testDescription == null || testDescription.isEmpty()) {
            testDescription = testName;
        }
        ExtentTestManager.startTest(testName, testDescription);
        ExtentTestManager.getTest().log(Status.INFO, "🔹 Test started: " + testDescription);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, "✅ Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTestManager.getTest().log(Status.FAIL, "❌ Test failed: " + result.getThrowable());
        try {
            Object currentClass = result.getInstance();
            var driver = ((BaseTest) currentClass).getDriver();
            CaptureHelper.captureScreenshot(driver, result.getName());
        } catch (Exception e) {
            System.out.println("⚠️ Screenshot capture failed: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().log(Status.SKIP, "⚠️ Test skipped: " + result.getThrowable());

    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("🚀 TEST START: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("🏁 TEST FINISHED: " + context.getName());
        ExtentManager.getInstance().flush();
    }
}
