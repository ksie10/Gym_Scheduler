package memoranda.belt;

import java.util.Locale;

public enum BeltRank {
    WHITE,
    YELLOW,
    ORANGE,
    PURPLE,
    BLUE,
    BLUE_STRIPE,
    GREEN,
    GREEN_STRIPE,
    BROWN1,
    BROWN2,
    BROWN3,
    BLACK1,
    BLACK2,
    BLACK3;

    /** Lower = lower rank. */
    public int level() {
        return this.ordinal();
    }

    /**
     * Parse user input like "blue stripe", "Blue_Stripe", "brown 2", "BLACK-3".
     * @throws IllegalArgumentException if null/blank/unknown
     */
    public static BeltRank parse(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("Belt rank cannot be null");
        }
        String s = raw.trim();
        if (s.isEmpty()) {
            throw new IllegalArgumentException("Belt rank cannot be blank");
        }

        s = s.toUpperCase(Locale.ROOT)
             .replace("-", "_")
             .replace(" ", "_");

        // Handle "BROWN 2" => "BROWN2", "BLACK 3" => "BLACK3"
        s = s.replace("BROWN_1", "BROWN1")
             .replace("BROWN_2", "BROWN2")
             .replace("BROWN_3", "BROWN3")
             .replace("BLACK_1", "BLACK1")
             .replace("BLACK_2", "BLACK2")
             .replace("BLACK_3", "BLACK3");

        // Handle "BLUE_STRIPE"/"GREEN_STRIPE" already normalized by replace
        return BeltRank.valueOf(s);
    }

    /** Display label for UI (optional helper). */
    public String displayLabel() {
        return switch (this) {
            case BLUE_STRIPE -> "Blue Stripe";
            case GREEN_STRIPE -> "Green Stripe";
            case BROWN1 -> "Brown 1";
            case BROWN2 -> "Brown 2";
            case BROWN3 -> "Brown 3";
            case BLACK1 -> "Black 1";
            case BLACK2 -> "Black 2";
            case BLACK3 -> "Black 3";
            default -> capitalize(name());
        };
    }

    private static String capitalize(String enumName) {
        String lower = enumName.toLowerCase(Locale.ROOT);
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }
}

