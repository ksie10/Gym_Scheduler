package memoranda.trainer;

public class Trainer {
    private String name;
    private String beltRank;
    private String trainingRank;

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
}
