package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * Trade Through Exempt Flag
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeThroughExemptFlag {

    /**
     * Rule 611 Trade Through Exempt
     */
    RULE_611_TRADE_THROUGH_EXEMPT('X'),

    /**
     * Not Rule 611 Trade Through Exempt
     */
    NOT_RULE_611_TRADE_THROUGH_EXEMPT(' ');

    private static final TradeThroughExemptFlag[] BY_WIRE = new TradeThroughExemptFlag[256];

    static {
        for (TradeThroughExemptFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeThroughExemptFlag(char wire) {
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
    public static TradeThroughExemptFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
