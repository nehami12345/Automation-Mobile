package selenium;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * מחלקת עזר להמתנה לאלמנטים
 */
public class WaitElement {

    /**
     * המתנה לאלמנט לפי By locator
     */
    public static WebElement waitPresentElement(AndroidDriver driver, By byElement) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        return wait.until(ExpectedConditions.presenceOfElementLocated(byElement));
    }

    /**
     * המתנה לנראות של אלמנט קיים
     */
    public static WebElement waitPresentElement(AndroidDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
}