package reports;

import com.aventstack.extentreports.ExtentTest;

import java.util.HashMap;
import java.util.Map;

public class ExtentTestManager {
    static Map<Long, ExtentTest> extentTestMap = new HashMap<>();
    private static ExtentTest test;

    public static synchronized ExtentTest getTest() {
        return extentTestMap.get(Thread.currentThread().getId());
    }

    public static synchronized void startTest(String testName, String description) {
        test = ExtentManager.getInstance().createTest(testName, description);
        extentTestMap.put(Thread.currentThread().getId(), test);
    }
}
