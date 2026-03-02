package memoranda.scheduling;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;
import java.util.Date;

/**
 * US#147 Task#153, Task#154, Task#164 Black-Box Test: Trainer Rank Qualification
 * Testing qualification logic using equivalence partitioning and boundary analysis.
 */
@DisplayName("US#147 Task#153 Task#154 Task#164 - Trainer Qualification Black-Box Tests")
public class BBTrainerQualificationTest {

    private Scheduler scheduler;
    private Date testDateTime;

    @BeforeEach
    void setUp() {
        TrainerManager.getTrainers().clear();
        scheduler = new Scheduler();
        testDateTime = new Date(System.currentTimeMillis() + 86_400_000L);
    }

    //  Task#153: Training rank options 

    @Test
    @DisplayName("Task#153: Trainer stores 'Beginner' training rank correctly")
    void testBeginnerTrainingRankStored() {
        Trainer t = new Trainer("Alice", "White Belt", "Beginner");
        assertEquals("Beginner", t.getTrainingRank());
    }

    @Test
    @DisplayName("Task#153: Trainer stores 'Advanced' training rank correctly")
    void testAdvancedTrainingRankStored() {
        Trainer t = new Trainer("Bob", "Black1 Belt", "Advanced");
        assertEquals("Advanced", t.getTrainingRank());
    }

    @Test
    @DisplayName("Task#153: Trainer stores 'Beginner and Advanced' training rank correctly")
    void testBeginnerAndAdvancedTrainingRankStored() {
        Trainer t = new Trainer("Carol", "Black1 Belt", "Beginner and Advanced");
        assertEquals("Beginner and Advanced", t.getTrainingRank());
    }

    // Task#154: Beginner-only belt partition 

    @Test
    @DisplayName("Task#154: White Belt assigned to Beginner class (partition: beginner-only)")
    void testWhiteBeltAssignedToBeginner() {
        TrainerManager.addTrainer(new Trainer("Dan", "White Belt", "Beginner"));
        Trainer result = scheduler.assignTrainer(testDateTime, "Beginner");
        assertEquals("Beginner", result.getTrainingRank());
    }

    @Test
    @DisplayName("Task#154: White Belt rejected from Advanced class (partition: beginner-only)")
    void testWhiteBeltRejectedFromAdvanced() {
        TrainerManager.addTrainer(new Trainer("Eve", "White Belt", "Beginner"));
        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Advanced"));
    }

    @Test
    @DisplayName("Task#154: Blue Belt (Stripe) rejected from Advanced class (partition: beginner-only boundary)")
    void testBlueStripeRejectedFromAdvanced() {
        TrainerManager.addTrainer(new Trainer("Frank", "Blue Belt (Stripe)", "Beginner"));
        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Advanced"),
            "Blue Belt (Stripe) is the last rank before Green — must not qualify for Advanced");
    }

    // Task#154: Advanced-eligible belt partition 

    @Test
    @DisplayName("Task#154: Green Belt assigned to Advanced class (partition: advanced-eligible boundary)")
    void testGreenBeltAssignedToAdvanced() {
        TrainerManager.addTrainer(new Trainer("Grace", "Green Belt", "Advanced"));
        Trainer result = scheduler.assignTrainer(testDateTime, "Advanced");
        assertEquals("Advanced", result.getTrainingRank(),
            "Green Belt is the lowest rank eligible for Advanced — must qualify");
    }

    @Test
    @DisplayName("Task#154: Black1 Belt assigned to Advanced class (partition: advanced-eligible)")
    void testBlack1BeltAssignedToAdvanced() {
        TrainerManager.addTrainer(new Trainer("Hank", "Black1 Belt", "Advanced"));
        Trainer result = scheduler.assignTrainer(testDateTime, "Advanced");
        assertEquals("Advanced", result.getTrainingRank());
    }

    @Test
    @DisplayName("Task#154: Master assigned to Advanced class (partition: advanced-eligible boundary)")
    void testMasterAssignedToAdvanced() {
        TrainerManager.addTrainer(new Trainer("Iris", "Master", "Advanced"));
        Trainer result = scheduler.assignTrainer(testDateTime, "Advanced");
        assertEquals("Advanced", result.getTrainingRank());
    }
    //  Task#154: Boundary — Purple Belt just below Green 

    @Test
    @DisplayName("Task#154: Purple Belt rejected from Advanced (boundary: just below Green)")
    void testPurpleBeltBoundaryBelowGreen() {
        TrainerManager.addTrainer(new Trainer("Jake", "Purple Belt", "Beginner"));
        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Advanced"),
            "Purple Belt is one rank below Green — must NOT qualify for Advanced");
    }

    //  Task#164: "Beginner and Advanced" partition 

    @Test
    @DisplayName("Task#164: 'Beginner and Advanced' trainer assigned to Beginner class")
    void testBeginnerAndAdvancedAssignedToBeginner() {
        TrainerManager.addTrainer(new Trainer("Karen", "Black1 Belt", "Beginner and Advanced"));
        Trainer result = scheduler.assignTrainer(testDateTime, "Beginner");
        assertEquals("Beginner and Advanced", result.getTrainingRank());
    }

    @Test
    @DisplayName("Task#164: 'Beginner and Advanced' trainer assigned to Advanced class")
    void testBeginnerAndAdvancedAssignedToAdvanced() {
        TrainerManager.addTrainer(new Trainer("Leo", "Green Belt", "Beginner and Advanced"));
        Trainer result = scheduler.assignTrainer(testDateTime, "Advanced");
        assertEquals("Beginner and Advanced", result.getTrainingRank());
    }

    @Test
    @DisplayName("Task#164: Pure 'Beginner' trainer not assigned to Advanced class")
    void testPureBeginnerNotAssignedToAdvanced() {
        TrainerManager.addTrainer(new Trainer("Mia", "White Belt", "Beginner"));
        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Advanced"));
    }

    @Test
    @DisplayName("Task#164: Pure 'Advanced' trainer not assigned to Beginner class")
    void testPureAdvancedNotAssignedToBeginner() {
        TrainerManager.addTrainer(new Trainer("Ned", "Black1 Belt", "Advanced"));
        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Beginner"));
    }

    @Test
    @DisplayName("Task#164: No trainers available throws RuntimeException")
    void testNoTrainersThrows() {
        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Beginner"));
    }
}