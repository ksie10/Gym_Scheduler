package memoranda.DesktopNotification;

import memoranda.ui.EventNotificationDialog;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

/**
 * This class is the logic that triggers a notification 24-hr prior to a scheduled class
 * As mentioned in the Task, it uses a Timer, however implements a simple version of the EventScheduler.java
 * This class handles ONE scheduled class
 * @author Zachary Davis
 */
public class ScheduleNotification {
    private final Timer timer;
    private boolean running;

    /**
     * Instantiate the timer
     */
    public ScheduleNotification() {
        timer = new Timer();
        running = false;
    }

    /**
     * This method is the logic behind scheduling a 24-hr notification
     * It uses Memoranda's built-in EventNotificationDialog to format the notification, but uses this new logic to
     * trigger a notification 24-hours before the scheduled class
     * @param classObject The data model used to represent a class
     */
    public boolean scheduleNotification(ClassObject classObject) {
        Date classDate = classObject.getDate(); // Get the class's date
        long dayMillis = 24 * 60 * 60 * 1000;   // Calculates 24 hours in milliseconds
        long timeTillClass = classDate.getTime() - System.currentTimeMillis() - dayMillis; // Get time timeTillClass

        // If the timeTillClass is less than 0, the class has already started/passed
        if (timeTillClass < 0) {
            System.out.println("Class already started.");
            return running;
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
        }, timeTillClass); // This is the delay until this notification pops up
        running = true;
        return running;
    }

    /**
     * Shutdown the timer
     */
    public void cancelNotification() {
        timer.cancel();
    }
}
