package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RecordDateOfDividendPayout {

    /**
     * Exercise Day
     */
    EXERCISE_DAY('1'),

    /**
     * Last Day Of Previous Year
     */
    LAST_DAY_OF_PREVIOUS_YEAR('2'),

    /**
     * Last Day Of Current Year
     */
    LAST_DAY_OF_CURRENT_YEAR('3');

    private static final RecordDateOfDividendPayout[] BY_WIRE = new RecordDateOfDividendPayout[256];

    static {
        for (RecordDateOfDividendPayout value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RecordDateOfDividendPayout(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RecordDateOfDividendPayout get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
