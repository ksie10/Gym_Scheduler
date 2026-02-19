package memoranda.trainer;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a trainer in the gym system.
 * Belt and training ranks are stored as canonical strings (see memoranda.belt.BeltRank).
 */
public class Trainer {
    private String name;
    private String beltRank;
    private String trainingRank;

    // US19 Task 96 addition
    private final List<Date> assignedClasses;

    public Trainer(String name, String beltRank, String trainingRank) {
        this.name = name;
        this.beltRank = beltRank;
        this.trainingRank = trainingRank;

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

    /**
     * US19 Task 96
     * Checks if a trainer can be assigned to a class
     */
    public boolean isAvailable(Date dateTime) {
        return !assignedClasses.contains(dateTime);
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
        return name.equals(trainer.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}