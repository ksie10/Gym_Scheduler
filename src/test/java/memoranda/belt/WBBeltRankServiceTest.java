package memoranda.belt;

import memoranda.trainer.Trainer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class WBBeltRankServiceTest {

    @Test
    public void canTeach_trueWhenBothMeetRequirement_falseOtherwise() {
        BeltRankService svc = new BeltRankService();

        Trainer ok = new Trainer("Ok", "BLUE", "BLUE");
        assertTrue(svc.canTeach(ok, BeltRank.BLUE));

        Trainer low = new Trainer("Low", "WHITE", "BLUE");
        assertFalse(svc.canTeach(low, BeltRank.BLUE));
    }
    
    @Test
public void canTeach_returnsFalseOnNullInputs() {
    BeltRankService svc = new BeltRankService();

    assertFalse(svc.canTeach(null, BeltRank.BLUE));

    Trainer t = new Trainer("T", "BLUE", "BLUE");
    assertFalse(svc.canTeach(t, null));
}

@Test
public void updateTrainerRanks_nullTrainer_throwsIllegalArgumentException() {
    BeltRankService svc = new BeltRankService();

    assertThrows(IllegalArgumentException.class, () ->
        svc.updateTrainerRanks(null, "BLUE", "BLUE")
    );
}

}

