package helpers;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CaptureHelper {
    //Lấy đường dẫn đến project hiện tại
    private static final String SCREENSHOT_PATH = System.getProperty("user.dir") + "/screenshots/";
    //Tạo format ngày giờ để xíu gắn dô cái name của screenshot hoặc record video
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss");

    public static void captureScreenshot(WebDriver driver, String screenName) {
        try {
            // Kiểm tra và tạo thư mục nếu chưa tồn tại
            File screenshotDir = new File(SCREENSHOT_PATH);
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            // Chụp ảnh màn hình
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String filePath = SCREENSHOT_PATH + screenName + "_" + dateFormat.format(new Date()) + ".png";
            FileHandler.copy(source, new File(filePath));

            // Log thông tin vào TestNG Reporter
            Reporter.log("Screenshot taken: " + filePath, true);
            Reporter.log("Driver for Screenshot: " + driver.toString(), true);
            Reporter.log("Current URL: " + driver.getCurrentUrl(), true);

            System.out.println("Screenshot saved: " + filePath);
        } catch (Exception e) {
            System.out.println("Exception while taking screenshot: " + e.getMessage());
        }
    }
}
