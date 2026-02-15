package memoranda.belt;

import memoranda.trainer.Trainer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BBBeltRankServiceTest {

    @Test
    public void updateTrainerRanks_storesCanonicalEnumNames() {
        Trainer t = new Trainer("Maggie", "WHITE", "WHITE");
        BeltRankService svc = new BeltRankService();

        svc.updateTrainerRanks(t, "blue stripe", "green stripe");

        assertEquals("BLUE_STRIPE", t.getBeltRank());
        assertEquals("GREEN_STRIPE", t.getTrainingRank());
    }
    
    @Test
public void parse_nullOrBlank_throwsIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class, () -> BeltRank.parse(null));
    assertThrows(IllegalArgumentException.class, () -> BeltRank.parse("   "));
}

@Test
public void parse_unknownValue_throwsIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class, () -> BeltRank.parse("NOT_A_BELT"));
    assertThrows(IllegalArgumentException.class, () -> BeltRank.parse("BLACK_4"));
}

    
}

