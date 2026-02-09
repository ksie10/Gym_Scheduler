package memoranda.trainer;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class Trainer {
    private String name;
    private String beltRank;
    private String trainingRank;
    
    private Map<DayOfWeek, WorkHours> weeklySchedule;
    
    public Trainer(String name, String beltRank, String trainingRank) {
        this.name = name;
        this.beltRank = beltRank;
        this.trainingRank = trainingRank;
        this.weeklySchedule = new HashMap<>();
    }
    
    public String getName() { return name; }
    public String getBeltRank() { return beltRank; }
    public String getTrainingRank() { return trainingRank; }
    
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
    
    @Override
    public String toString() {
        return name + " (" + beltRank + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Trainer trainer = (Trainer) obj;
        return name.equals(trainer.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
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