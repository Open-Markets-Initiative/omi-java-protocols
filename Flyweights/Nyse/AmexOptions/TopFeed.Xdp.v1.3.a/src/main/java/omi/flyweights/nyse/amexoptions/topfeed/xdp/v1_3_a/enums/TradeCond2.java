package omi.flyweights.nyse.amexoptions.topfeed.xdp.v1_3_a.enums;

/**
 * Complex indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond2 {

    /**
     * Complex trade with equity trade
     */
    COMPLEX_TRADE_WITH_EQUITY_TRADE('P'),

    /**
     * Complex trade
     */
    COMPLEX_TRADE('L');

    private static final TradeCond2[] BY_WIRE = new TradeCond2[256];

    static {
        for (TradeCond2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCond2(char wire) {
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
    public static TradeCond2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
