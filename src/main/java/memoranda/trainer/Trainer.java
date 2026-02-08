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