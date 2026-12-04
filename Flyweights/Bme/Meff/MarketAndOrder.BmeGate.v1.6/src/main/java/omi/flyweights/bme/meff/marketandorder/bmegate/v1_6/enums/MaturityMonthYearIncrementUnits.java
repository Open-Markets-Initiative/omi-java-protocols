package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * MaturityMonthYear Increment Units
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MaturityMonthYearIncrementUnits {

    /**
     * Months
     */
    MONTHS('0'),

    /**
     * Days
     */
    DAYS('1'),

    /**
     * Weeks
     */
    WEEKS('2'),

    /**
     * Years
     */
    YEARS('3');

    private static final MaturityMonthYearIncrementUnits[] BY_WIRE = new MaturityMonthYearIncrementUnits[256];

    static {
        for (MaturityMonthYearIncrementUnits value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MaturityMonthYearIncrementUnits(char wire) {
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
    public static MaturityMonthYearIncrementUnits get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
