package memoranda.DesktopNotification;

import memoranda.scheduling.Room;
import memoranda.trainer.Trainer;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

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


    @Test
    public void test23HourClassObject() {
        ScheduleNotification sn = new ScheduleNotification();
        long millis23hrs = System.currentTimeMillis() + (23 * 60 * 60 * 1000);

        ClassObject classObject = new ClassObject(new Date(millis23hrs),new Room(1),
                new Trainer("Test","White","Beginner"));

        assertFalse(sn.scheduleNotification(classObject));
    }

}
