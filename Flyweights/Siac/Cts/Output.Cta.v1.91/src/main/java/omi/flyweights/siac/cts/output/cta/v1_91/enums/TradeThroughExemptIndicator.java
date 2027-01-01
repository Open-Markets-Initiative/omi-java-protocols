package omi.flyweights.siac.cts.output.cta.v1_91.enums;

/**
 * Denotes whether or not a trade is exempt (Rule 611) and when used jointly with certain Sale Conditions, will more fully describe the characteristics of a particular trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeThroughExemptIndicator {

    /**
     * Not A Trade Through Exemption
     */
    NOT_A_TRADE_THROUGH_EXEMPTION('0'),

    /**
     * Trade Through Exemption
     */
    TRADE_THROUGH_EXEMPTION('1');

    private static final TradeThroughExemptIndicator[] BY_WIRE = new TradeThroughExemptIndicator[256];

    static {
        for (TradeThroughExemptIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeThroughExemptIndicator(char wire) {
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
    public static TradeThroughExemptIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
