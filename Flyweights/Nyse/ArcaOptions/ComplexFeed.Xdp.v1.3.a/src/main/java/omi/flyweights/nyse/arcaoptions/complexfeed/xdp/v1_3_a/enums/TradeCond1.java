package omi.flyweights.nyse.arcaoptions.complexfeed.xdp.v1_3_a.enums;

/**
 * TradeCond1 value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond1 {

    /**
     * regular trade
     */
    REGULAR_TRADE(' '),

    /**
     * Late report
     */
    LATE_REPORT('I'),

    /**
     * Floor trade
     */
    FLOOR_TRADE('R'),

    /**
     * SO sweep trade
     */
    ISO_SWEEP_TRADE('S');

    private static final TradeCond1[] BY_WIRE = new TradeCond1[256];

    static {
        for (TradeCond1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCond1(char wire) {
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
    public static TradeCond1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
