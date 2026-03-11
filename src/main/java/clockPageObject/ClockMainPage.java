package clockPageObject;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import selenium.WaitElement;

/**
 * עמוד ראשי של אפליקציית השעון
 */
public class ClockMainPage extends BasePage {

    // Locator לכפתור Timer
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Timer']")
    private WebElement timerTab;

    public ClockMainPage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * בדיקה שהאפליקציה עלתה
     */
    public boolean isAppLoaded() {
        try {
            return WaitElement.waitPresentElement(driver, timerTab).isDisplayed();
        } catch (Exception e) {
            System.out.println("אפליקציית השעון לא נטענה: " + e.getMessage());
            return false;
        }
    }

    /**
     * לחיצה על טאב Timer
     */
    public void clickTimerTab() {
        WaitElement.waitPresentElement(driver, timerTab).click();
    }
}