package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final Actions action;
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By labelHello = By.cssSelector("div[class='d-inline-flex align-items-center'] button[type='button']");

    public HomePage(WebDriver driver) {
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

    public String GetLabelHello() {
        return driver.findElement(labelHello).getText();
    }
}
