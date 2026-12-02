package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums;

/**
 * The reason for Trade Through Exemptions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond2 {

    /**
     * Na
     */
    NA(' '),

    /**
     * Intermarket Sweep Order
     */
    INTERMARKET_SWEEP_ORDER('F'),

    /**
     * Market Center Opening Trade Arca American And Nyse Only
     */
    MARKET_CENTER_OPENING_TRADE_ARCA_AMERICAN_AND_NYSE_ONLY('O'),

    /**
     * Reopening Trade Arca American And Nyse Only
     */
    REOPENING_TRADE_ARCA_AMERICAN_AND_NYSE_ONLY('5'),

    /**
     * Market Center Closing Trade Arca American And Nyse Only
     */
    MARKET_CENTER_CLOSING_TRADE_ARCA_AMERICAN_AND_NYSE_ONLY('6'),

    /**
     * Qualified Contingent Trade Texas Only
     */
    QUALIFIED_CONTINGENT_TRADE_TEXAS_ONLY('7');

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
