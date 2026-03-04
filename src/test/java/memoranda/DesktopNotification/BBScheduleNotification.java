package memoranda.DesktopNotification;

import memoranda.scheduling.Room;
import memoranda.trainer.Trainer;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

/**
 * This is the testing class for Desktop notification
 * A notification will be triggered EXACTLY 24 hours prior to the scheduled class...if the app is running
 * This class is named BB (Blackbox), however is truly both BB and WB (Whitebox) testing
 * I cover all my BVA's and all my branches from my code
 * @author Zachary Davis
 */
public class BBScheduleNotification {

    /**
     * Test an INVALID condition
     * ClassObject is null
     * Throws a NullPointerException
     */
    @Test
    public void testNullClassObject() {
        ScheduleNotification sn = new ScheduleNotification();

        assertThrows(NullPointerException.class, () -> {sn.scheduleNotification(null);});
    }


    /**
     * This method tests an INVALID threshold
     * If the class is less than 24 hours away, a notification would not be triggered
     */
    @Test
    public void test23HourClassObject() {
        ScheduleNotification sn = new ScheduleNotification();
        long millis23hrs = System.currentTimeMillis() + (23 * 60 * 60 * 1000);

        ClassObject classObject = new ClassObject(new Date(millis23hrs),new Room(1),
                new Trainer("Test","White","Beginner"));

        assertFalse(sn.scheduleNotification(classObject));
    }

    /**
     * This method tests the VALID threshold to trigger a notification (24 hours)
     */
    @Test
    public void test24HourClassObject() {
        ScheduleNotification sn = new ScheduleNotification();
        long millis24hrs = System.currentTimeMillis() + (24 * 60 * 60 * 1000);

        ClassObject classObject = new ClassObject(new Date(millis24hrs),new Room(1),
                new Trainer("Test","White","Beginner"));

        assertTrue(sn.scheduleNotification(classObject));
    }

    /**
     * This method tests a VALID value. Anytime GREATER THAN 24 hours will trigger an event for 24 hours prior to the
     * scheduled class
     */
    @Test
    public void test25HourClassObject() {
        ScheduleNotification sn = new ScheduleNotification();
        long millis25hrs = System.currentTimeMillis() + (25 * 60 * 60 * 1000);

        ClassObject classObject = new ClassObject(new Date(millis25hrs),new Room(1),
                new Trainer("Test","White","Beginner"));

        assertTrue(sn.scheduleNotification(classObject));
    }

    @Test
    public void testCancel() {
        ScheduleNotification sn = new ScheduleNotification();

        assertDoesNotThrow(() -> sn.cancelNotification());
    }

}
