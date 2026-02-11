package memoranda.belt;

import memoranda.trainer.Trainer;
import org.junit.Test;

import static org.junit.Assert.*;


public class BBBeltRankServiceTest {

    @Test
    public void updateTrainerRanks_storesCanonicalEnumNames() {
        Trainer t = new Trainer("Maggie", "WHITE", "WHITE");
        BeltRankService svc = new BeltRankService();

        svc.updateTrainerRanks(t, "blue stripe", "green stripe");

        assertEquals("BLUE_STRIPE", t.getBeltRank());
        assertEquals("GREEN_STRIPE", t.getTrainingRank());
    }
}

