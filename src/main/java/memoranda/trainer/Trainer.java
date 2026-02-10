package memoranda.trainer;

public class Trainer {
    private String name;
    private String beltRank;
    private String trainingRank;


/**
 * Represents a trainer in the gym system.
 * Belt and training ranks are stored as canonical strings (see memoranda.belt.BeltRank).
 */


    public Trainer(String name, String beltRank, String trainingRank) {
        this.name = name;
        this.beltRank = beltRank;
        this.trainingRank = trainingRank;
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
}
