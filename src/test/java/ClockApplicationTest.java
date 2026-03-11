import clockPageObject.TimerPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;

import java.net.URL;
import java.time.Duration;

public class ClockApplicationTest {

    private static UiAutomator2Options options;
    private AndroidDriver driver;

    @BeforeAll
    public static void defineCapability() {
        options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setPlatformName("Android");
        options.setPlatformVersion("15");
        options.setAppPackage("com.google.android.deskclock");
        options.setAppActivity("com.android.deskclock.DeskClock");
        options.setNoReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void loadDriver() throws Exception {
        // כמו בכיתה/כמו אצל החברה
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
    }

    @AfterEach
    public void closeDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void clockTimerTest() throws InterruptedException {
        TimerPage timerPage = new TimerPage(driver);

        timerPage.clickTimerButton();
        Assertions.assertTrue(timerPage.checkTimerExist(), "Timer page did not load!");

        timerPage.setTimerTo31Seconds();
        Assertions.assertEquals("00h 00m 31s", timerPage.getTimerText());

        timerPage.clickStart();

        Thread.sleep(30_000);

        // זה תלוי בדיוק איך האפליקציה מציגה “נותרה דקה/שניה”.
        // אצל החברה זה "1". אם אצלך זה שונה—נצטרך להתאים locator/expected.
        Assertions.assertEquals("1", timerPage.getTimeRemained());
    }
}