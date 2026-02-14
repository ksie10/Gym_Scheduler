package memoranda.trainer;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Trainer {
    private String name;
    private String beltRank;
    private String trainingRank;
    // US19 Task 96 addition
    private List<Date> AssignedClass;

    public Trainer(String name, String beltRank, String trainingRank) {
        this.name = name;
        this.beltRank = beltRank;
        this.trainingRank = trainingRank;
        // US19 Task 96 addition
        this.AssignedClass = new ArrayList<>();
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

    /**
     * US19 Task 96
     * Checks if a trainer can be assigned to a class
     */
    public boolean isAvailable(Date dateTime) {
        return !AssignedClass.contains(dateTime);
    }

    /**
     * US19 Task 96
     * Assigns a trainer to a class
     */
    public void assignClass(Date dateTime) {
        AssignedClass.add(dateTime);
    }

    /**
     * US19 Task 96
     * Converts trainer to a string
     */
    @Override
    public String toString() {
        return name;
    }
}