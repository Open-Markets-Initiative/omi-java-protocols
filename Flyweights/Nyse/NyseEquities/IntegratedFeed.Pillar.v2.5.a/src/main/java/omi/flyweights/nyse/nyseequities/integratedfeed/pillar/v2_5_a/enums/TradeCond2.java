package omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums;

/**
 * (blank) n/a for complex symbols
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond2 {

    /**
     * Not Available
     */
    NOT_AVAILABLE(' '),

    /**
     * Intermarket Sweep Order
     */
    INTERMARKET_SWEEP_ORDER('F'),

    /**
     * Market Center Opening Trade
     */
    MARKET_CENTER_OPENING_TRADE('O'),

    /**
     * Reopening Trade
     */
    REOPENING_TRADE('5'),

    /**
     * Market Center Closing Trade
     */
    MARKET_CENTER_CLOSING_TRADE('6'),

    /**
     * Qualified Contingent Trade
     */
    QUALIFIED_CONTINGENT_TRADE('7');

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
