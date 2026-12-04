package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums;

/**
 * 1-For daily maturity 0 - Not daily maturity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DailyMaturity {

    /**
     * For Daily Maturity
     */
    FOR_DAILY_MATURITY('1'),

    /**
     * Not Daily Maturity
     */
    NOT_DAILY_MATURITY('0');

    private static final DailyMaturity[] BY_WIRE = new DailyMaturity[256];

    static {
        for (DailyMaturity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DailyMaturity(char wire) {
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
    public static DailyMaturity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
