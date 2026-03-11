package clockPageObject;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import java.util.Collections;

public class BasePage {
    protected AndroidDriver driver;

    public BasePage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * ביצוע swipe (גלילה) על המסך
     * @param direction כיוון הגלילה: "down" או "up"
     * @return true אם הצליח, false אם נכשל
     */
    public boolean swipe(String direction) {
        Dimension size = driver.manage().window().getSize();
        Point start = new Point(0, 0);
        Point end = new Point(0, 0);
        try {
            if (direction.equals("down")) {
                start = new Point(size.getWidth() / 2, (int) (size.getHeight() * 0.75));
                end = new Point(size.getWidth() / 2, (int) (size.getHeight() * 0.25));
            } else if (direction.equals("up")) {
                start = new Point(size.getWidth() / 2, (int) (size.getHeight() * 0.25));
                end = new Point(size.getWidth() / 2, (int) (size.getHeight() * 0.75));
            } else {
                throw new Error("direction isn't supported: " + direction);
            }

            // יצירת אצבע וירטואלית מסוג מגע
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            // יצירת רצף פעולות לביצוע עם האצבע הוירטואלית
            Sequence sequence = new Sequence(finger, 0);
            // הצבת האצבע במקום התחלתי
            sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), start.x, start.y));
            // המתנה קלה לפני התנועה
            sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.MIDDLE.asArg()));
            sequence.addAction(new Pause(finger, Duration.ofMillis(200)));
            // תזוזה למקום הסופי
            sequence.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), end.x, end.y));
            // הרמת האצבע וסיום הגלילה
            sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.MIDDLE.asArg()));
            // ביצוע רצף הפעולות שהוגדרו
            ((AppiumDriver) driver).perform(Collections.singletonList(sequence));
            return true;
        } catch (Exception e) {
            System.out.println("Failed to swipe from " + start + " to " + end + ", the exception: " + e);
            return false;
        }
    }
}
