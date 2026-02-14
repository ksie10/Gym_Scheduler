package memoranda.trainer;
import java.util.ArrayList;
import java.util.List;
public class TrainerManager {
    private static final List<Trainer> trainers = new ArrayList<>();
    public static void addTrainer(Trainer trainer) {
        trainers.add(trainer);
    }
    public static List<Trainer> getTrainers() {
        return trainers;
    }
}
