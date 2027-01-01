package omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums;

/**
 * Trade Through Exempt
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeThroughExempt {

    /**
     * 611 Trade through Exempt
     */
    RULE_611_TRADE_THROUGH_EXEMPT('X'),

    /**
     * N/A
     */
    NA(' ');

    private static final TradeThroughExempt[] BY_WIRE = new TradeThroughExempt[256];

    static {
        for (TradeThroughExempt value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeThroughExempt(char wire) {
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
    public static TradeThroughExempt get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
