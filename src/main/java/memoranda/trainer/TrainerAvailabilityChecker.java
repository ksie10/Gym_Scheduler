package memoranda.trainer;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * US #60 
 * Checks trainer availability for class assignment
 */
public class TrainerAvailabilityChecker {
    
    /**
     * TASK #86: Check if trainer is available for a class
     */
    public static boolean isAvailableForClass(Trainer trainer, DayOfWeek dayOfWeek,
                                              LocalTime startTime, LocalTime endTime) {
        // Get trainer's work hours for this day
        Trainer.WorkHours workHours = trainer.getWeeklySchedule().get(dayOfWeek);
        
        if (workHours == null) {
            return false;
        }
        
        // Check if class time fits within trainer's working hours
        boolean startsOnTime = !startTime.isBefore(workHours.getStart());
        boolean endsOnTime = !endTime.isAfter(workHours.getEnd());
        
        return startsOnTime && endsOnTime;
    }
    
    /**
     * TASK #87: Get reason why trainer is not available
     * Returns null if trainer IS available
     */
    public static String getUnavailabilityReason(Trainer trainer, DayOfWeek dayOfWeek,
                                                  LocalTime startTime, LocalTime endTime) {
        Trainer.WorkHours workHours = trainer.getWeeklySchedule().get(dayOfWeek);
        
        if (workHours == null) {
            return trainer.getName() + " does not work on " + dayOfWeek + "s";
        }
        
        if (startTime.isBefore(workHours.getStart())) {
            return trainer.getName() + " starts work at " + workHours.getStart() + 
                   " but class starts at " + startTime;
        }
        
        if (endTime.isAfter(workHours.getEnd())) {
            return trainer.getName() + " ends work at " + workHours.getEnd() + 
                   " but class ends at " + endTime;
        }
        
        return null; 
    }
    
    /**
     * TASK #87: Block assignment if not available
     */
    public static boolean canAssignToClass(Trainer trainer, DayOfWeek dayOfWeek,
                                           LocalTime startTime, LocalTime endTime) {
        return isAvailableForClass(trainer, dayOfWeek, startTime, endTime);
    }
}