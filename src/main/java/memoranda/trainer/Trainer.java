package memoranda.trainer;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Trainer {
    private String name;
    private String beltRank;
    private String trainingRank;
    // US19 Task 96 addition
    private List<LocalDateTime> AssignedClass;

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
    public boolean isAvailable(LocalDateTime dateTime) {
        return !AssignedClass.contains(dateTime);
    }

    /**
     * US19 Task 96
     * Assigns a trainer to a class
     */
    public void assignClass(LocalDateTime dateTime) {
        AssignedClass.add(dateTime);
    }
}