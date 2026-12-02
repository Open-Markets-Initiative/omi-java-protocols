package omi.flyweights.nyse.nyseconsolidated.bqt.xdp.v2_4_c.enums;

/**
 * The reason for Trade Through Exemptions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition2 {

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
     * Market Center Reopening Trade
     */
    MARKET_CENTER_REOPENING_TRADE('5'),

    /**
     * Market Center Closing Trade
     */
    MARKET_CENTER_CLOSING_TRADE('6'),

    /**
     * Qualified Contingent Trade Trf Or Texas Only
     */
    QUALIFIED_CONTINGENT_TRADE_TRF_OR_TEXAS_ONLY('7'),

    /**
     * Corrected Last Sale Price
     */
    CORRECTED_LAST_SALE_PRICE('9');

    private static final TradeCondition2[] BY_WIRE = new TradeCondition2[256];

    static {
        for (TradeCondition2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCondition2(char wire) {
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
    public static TradeCondition2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
