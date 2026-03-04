package memoranda.DesktopNotification;

import memoranda.ui.EventNotificationDialog;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class ScheduleNotification {
    private final Timer timer;

    /**
     * Instantiate the timer
     */
    public ScheduleNotification() {
        timer = new Timer();
    }

    public void scheduleNotification(ClassObject classObject) {
        Date classDate = classObject.getDate(); // Get the class's date
        long difference = classDate.getTime() - System.currentTimeMillis(); // Get time difference

        // If the difference is less than 0, the class has already started/passed
        if (difference < 0) {
            System.out.println("Class already started.");
            return;
        }

        // Create a timer task, based on the time till the appointment
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                String title = "Upcoming Appointment";
                String time = classDate.toString();
                String description = "Trainer: " + classObject.getTrainer().getName() +
                                    "\nRoom: " + classObject.getRoom() +
                                    "\nNumber of Students: " + classObject.getStudents().size();
                new EventNotificationDialog(title, time, description);  // Use Memoranda's existing notification system
                                                                        // to signal a notification
            }
        }, difference);
    }
}
