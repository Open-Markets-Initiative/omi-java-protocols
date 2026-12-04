package omi.flyweights.nyse.nationalequities.trades.xdp.v2_5_e.enums;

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
     * Market Center Opening Trade
     */
    MARKET_CENTER_OPENING_TRADE('O'),

    /**
     * Derivatively Priced Trf Only
     */
    DERIVATIVELY_PRICED_TRF_ONLY('4'),

    /**
     * Reopening Trade
     */
    REOPENING_TRADE('5'),

    /**
     * Market Center Closing Trade
     */
    MARKET_CENTER_CLOSING_TRADE('6'),

    /**
     * Qualified Contingent Trade Trf Or Chicago Only
     */
    QUALIFIED_CONTINGENT_TRADE_TRF_OR_CHICAGO_ONLY('7'),

    /**
     * Corrected Consolidated Close
     */
    CORRECTED_CONSOLIDATED_CLOSE('9');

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
