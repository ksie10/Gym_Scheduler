package memoranda.belt;

import memoranda.trainer.Trainer;
import org.junit.Test;

import static org.junit.Assert.*;


public class WBBeltRankServiceTest {

    @Test
    public void canTeach_trueWhenBothMeetRequirement_falseOtherwise() {
        BeltRankService svc = new BeltRankService();

        Trainer ok = new Trainer("Ok", "BLUE", "BLUE");
        assertTrue(svc.canTeach(ok, BeltRank.BLUE));

        Trainer low = new Trainer("Low", "WHITE", "BLUE");
        assertFalse(svc.canTeach(low, BeltRank.BLUE));
    }
}

