package memoranda.scheduling;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import memoranda.trainer.Trainer;
import memoranda.trainer.TrainerManager;
import memoranda.scheduling.ClassLevel;
import java.util.Date;

/**
 * US#147 Task#153, Task#154, Task#164 White-Box Test: Scheduler.assignTrainer() Internal Logic
 * Coverage goals:
 * - All branches of the isQualified condition in assignTrainer()
 * - trainer.isAvailable() branch (available vs not)
 * - Loop exhaustion path (no trainer found → exception)
 * - "Beginner and Advanced" OR-branch in the qualification check
 * - publicClassScheduling rollback path when assignTrainer fails
 */
@DisplayName("US#147 Task#153 Task#154 Task#164 - Scheduler assignTrainer White-Box Tests")
public class WBTrainerQualificationTest {

    private Scheduler scheduler;
    private Date testDateTime;

    @BeforeEach
    void setUp() {
        TrainerManager.getTrainers().clear();
        scheduler = new Scheduler();
        testDateTime = new Date(System.currentTimeMillis() + 86_400_000L);
    }

    //  Branch: isQualified = true (exact rank match) 

    @Test
    @DisplayName("WB: isQualified TRUE via exact rank match — 'Beginner' == 'Beginner'")
    void testIsQualifiedTrueExactMatch() {
        Trainer t = new Trainer("Alice", "Black1 Belt", "Beginner");
        TrainerManager.addTrainer(t);

        Trainer result = scheduler.assignTrainer(testDateTime, "Beginner");
        assertSame(t, result, "Should return the exact trainer when rank matches");
    }

    @Test
    @DisplayName("WB: isQualified TRUE via exact rank match — 'Advanced' == 'Advanced'")
    void testIsQualifiedTrueExactMatchAdvanced() {
        Trainer t = new Trainer("Bob", "Green Belt", "Advanced");
        TrainerManager.addTrainer(t);

        Trainer result = scheduler.assignTrainer(testDateTime, "Advanced");
        assertSame(t, result);
    }

    //  Branch: isQualified = true (OR-branch — "Beginner and Advanced") 

    @Test
    @DisplayName("WB: isQualified TRUE via OR-branch — 'Beginner and Advanced' covers Beginner request")
    void testIsQualifiedTrueOrBranchBeginner() {
        // rank != "Beginner" but == "Beginner and Advanced" → OR is true
        Trainer t = new Trainer("Carol", "Black1 Belt", "Beginner and Advanced");
        TrainerManager.addTrainer(t);

        Trainer result = scheduler.assignTrainer(testDateTime, "Beginner");
        assertSame(t, result, "OR-branch should fire for 'Beginner and Advanced' trainer");
    }

    @Test
    @DisplayName("WB: isQualified TRUE via OR-branch — 'Beginner and Advanced' covers Advanced request")
    void testIsQualifiedTrueOrBranchAdvanced() {
        Trainer t = new Trainer("Dan", "Green Belt", "Beginner and Advanced");
        TrainerManager.addTrainer(t);

        Trainer result = scheduler.assignTrainer(testDateTime, "Advanced");
        assertSame(t, result, "OR-branch should fire for 'Beginner and Advanced' trainer");
    }

    //  Branch: isQualified = false 

    @Test
    @DisplayName("WB: isQualified FALSE — trainer rank does not match and is not 'Beginner and Advanced'")
    void testIsQualifiedFalse() {
        // "Beginner" trainer asked for "Advanced" — both conditions false
        Trainer t = new Trainer("Eve", "White Belt", "Beginner");
        TrainerManager.addTrainer(t);

        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Advanced"),
            "isQualified should be false — loop exhausts and throws");
    }

    //  Branch: trainer.isAvailable() = false 

    @Test
    @DisplayName("WB: isQualified TRUE but isAvailable FALSE — trainer skipped")
    void testQualifiedButUnavailableSkipped() {
        Trainer busy = new Trainer("Frank", "Black1 Belt", "Advanced");
        TrainerManager.addTrainer(busy);
        busy.assignClass(testDateTime); // make unavailable

        // No other trainer → loop exhausts
        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Advanced"),
            "Qualified but unavailable trainer must be skipped");
    }

    @Test
    @DisplayName("WB: First trainer unavailable, second trainer available — second is returned")
    void testSecondTrainerPickedWhenFirstUnavailable() {
        Trainer busy = new Trainer("Grace", "Black1 Belt", "Advanced");
        Trainer free = new Trainer("Hank", "Green Belt", "Advanced");
        TrainerManager.addTrainer(busy);
        TrainerManager.addTrainer(free);
        busy.assignClass(testDateTime);

        Trainer result = scheduler.assignTrainer(testDateTime, "Advanced");
        assertSame(free, result, "Should skip busy trainer and assign available one");
    }

    //  Branch: loop exhausted — no trainer found 

    @Test
    @DisplayName("WB: Loop exhausts with empty trainer list — RuntimeException thrown")
    void testLoopExhaustsEmptyList() {
        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Beginner"));
    }

    @Test
    @DisplayName("WB: Loop exhausts after all trainers disqualified — RuntimeException thrown")
    void testLoopExhaustsAllDisqualified() {
        TrainerManager.addTrainer(new Trainer("Iris", "White Belt", "Beginner"));
        TrainerManager.addTrainer(new Trainer("Jake", "Yellow Belt", "Beginner"));

        assertThrows(RuntimeException.class,
            () -> scheduler.assignTrainer(testDateTime, "Advanced"),
            "All trainers disqualified — exception must be thrown");
    }

    //  Branch: assignClass() called on selected trainer 

    @Test
    @DisplayName("WB: assignClass() called on trainer after assignment — trainer becomes unavailable")
    void testAssignClassCalledAfterAssignment() {
        Trainer t = new Trainer("Karen", "Black1 Belt", "Beginner");
        TrainerManager.addTrainer(t);

        scheduler.assignTrainer(testDateTime, "Beginner");

        assertFalse(t.isAvailable(testDateTime),
            "assignClass() must have been called — trainer should now be unavailable");
    }

    //  publicClassScheduling: room rollback when assignTrainer throws 

    @Test
    @DisplayName("WB: publicClassScheduling rolls back room when assignTrainer fails")
    void testPublicClassSchedulingRollsBackRoom() {
        // No trainers → assignTrainer throws → room must be cancelled
        Date endTime = new Date(testDateTime.getTime() + 3_600_000L);
        assertThrows(RuntimeException.class,
            () -> scheduler.publicClassScheduling(testDateTime, endTime, "Advanced", ClassLevel.ADVANCED),
            "Exception should propagate after room rollback");

        // Scheduling the same slot again must succeed (room was freed)
        TrainerManager.addTrainer(new Trainer("Leo", "Black1 Belt", "Advanced"));
        assertDoesNotThrow(
            () -> scheduler.publicClassScheduling(testDateTime, endTime, "Advanced", ClassLevel.ADVANCED),
            "Room should have been rolled back — same slot must be re-schedulable");
    }

    //  Case-insensitive rank comparison 

    @Test
    @DisplayName("WB: equalsIgnoreCase — rank match is case-insensitive")
    void testRankMatchCaseInsensitive() {
        Trainer t = new Trainer("Mia", "Black1 Belt", "beginner"); // lowercase stored
        TrainerManager.addTrainer(t);

        // "Beginner" request should still match "beginner" via equalsIgnoreCase
        Trainer result = scheduler.assignTrainer(testDateTime, "Beginner");
        assertSame(t, result, "equalsIgnoreCase should handle case differences");
    }
}