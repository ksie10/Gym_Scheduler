package memoranda.trainer;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Represents a trainer in the gym system.
 * Belt and training ranks are stored as canonical strings (see memoranda.belt.BeltRank).
 */
public class Trainer {
    private String name;
    private String beltRank;
    private String trainingRank;
    private final String id;
public String getId() { return id; }
    
    private Map<DayOfWeek, WorkHours> weeklySchedule;
    
    // US19 Task 96 addition
    private final List<Date> assignedClasses;

    public Trainer(String name, String beltRank, String trainingRank) {
        this.name = name;
        this.id = UUID.randomUUID().toString();
        this.beltRank = beltRank;
        this.trainingRank = trainingRank;
        this.weeklySchedule = new HashMap<>();
        // US19 Task 96 addition
        this.assignedClasses = new ArrayList<>();
    }
    
    public String getName() {
        return name;
    }
    
    public String getBeltRank() {
        return beltRank;
    }
    
    public String getTrainingRank() {
        return trainingRank;
    }

    /** Sets belt rank using canonical enum names (e.g., "BLUE_STRIPE"). */
    public void setBeltRank(String beltRank) {
        this.beltRank = beltRank;
    }

    /** Sets training rank using canonical enum names (e.g., "GREEN"). */
    public void setTrainingRank(String trainingRank) {
        this.trainingRank = trainingRank;
    }
    
    public void setWorkHours(DayOfWeek day, LocalTime start, LocalTime end) {
        weeklySchedule.put(day, new WorkHours(start, end));
    }
    
    public void clearWorkHours(DayOfWeek day) {
        weeklySchedule.remove(day);
    }
    
    public Map<DayOfWeek, WorkHours> getWeeklySchedule() {
        return weeklySchedule;
    }
    
    public boolean isWorking(DayOfWeek day, LocalTime time) {
        WorkHours hours = weeklySchedule.get(day);
        if (hours == null) return false;
        return !time.isBefore(hours.start) && !time.isAfter(hours.end);
    }
    
    public String getHoursForDay(DayOfWeek day) {
        WorkHours hours = weeklySchedule.get(day);
        return hours != null ? hours.toString() : "Not working";
    }
    
    /**
     * US19 Task 96 / Task 156
     * Checks if a trainer can be assigned to a class
     * Validates both class conflicts and weekly schedule availability
     */
    public boolean isAvailable(Date dateTime) {
        if (assignedClasses.contains(dateTime)) {
            return false;
        }
        
        DayOfWeek day = dateTime.toInstant()
                .atZone(ZoneId.systemDefault())
                .getDayOfWeek();
        LocalTime time = dateTime.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalTime();
        
        return isWorking(day, time);
    }

    /**
     * US19 Task 96
     * Assigns a trainer to a class
     */
    public void assignClass(Date dateTime) {
        assignedClasses.add(dateTime);
    }
    
    @Override
    public String toString() {
        return name + " (" + beltRank + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Trainer trainer = (Trainer) obj;
        return name.equals(trainer.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
    
    public static class WorkHours {
        private LocalTime start;
        private LocalTime end;
        
        public WorkHours(LocalTime start, LocalTime end) {
            this.start = start;
            this.end = end;
        }
        
        public LocalTime getStart() { return start; }
        public LocalTime getEnd() { return end; }
        
        @Override
        public String toString() {
            return start + " - " + end;
        }
    }
}
