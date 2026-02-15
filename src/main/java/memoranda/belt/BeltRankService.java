package memoranda.belt;

import memoranda.trainer.Trainer;

/**
 * US55 support: Owner can assign/update belt ranks.
 * Also provides reusable eligibility checks (teaching).
 */
public class BeltRankService {

    /**
     * Updates a trainer's belt and training ranks.
     * Stores canonical enum names into the Trainer (e.g., "BLUE_STRIPE").
     */
    public void updateTrainerRanks(Trainer trainer, String beltRankRaw, String trainingRankRaw) {
        if (trainer == null) {
            throw new IllegalArgumentException("Trainer cannot be null");
        }

        BeltRank belt = BeltRank.parse(beltRankRaw);
        BeltRank training = BeltRank.parse(trainingRankRaw);

        trainer.setBeltRank(belt.name());
        trainer.setTrainingRank(training.name());
    }

    /**
     * Enforcement helper: whether a trainer meets a minimum rank to teach.
     * Conservative rule: must satisfy BOTH belt and training rank.
     */
    public boolean canTeach(Trainer trainer, BeltRank requiredRank) {
        if (trainer == null || requiredRank == null) return false;

        BeltRank trainerBelt = BeltRank.parse(trainer.getBeltRank());
        BeltRank trainerTraining = BeltRank.parse(trainer.getTrainingRank());

        return trainerBelt.level() >= requiredRank.level()
            && trainerTraining.level() >= requiredRank.level();
    }
}

