package memoranda.DesktopNotification;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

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
}
