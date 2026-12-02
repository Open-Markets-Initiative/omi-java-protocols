package omi.flyweights.nyse.nyseconsolidated.bqt.xdp.v2_4_a.enums;

/**
 * SRO Required Detail.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition4 {

    /**
     * Regular Sale
     */
    REGULAR_SALE('@'),

    /**
     * Na
     */
    NA(' '),

    /**
     * Odd Lot Trade
     */
    ODD_LOT_TRADE('I'),

    /**
     * Official Closing Price
     */
    OFFICIAL_CLOSING_PRICE('M'),

    /**
     * Official Open Price
     */
    OFFICIAL_OPEN_PRICE('Q'),

    /**
     * Contingent Trade Trf Or Texas Only
     */
    CONTINGENT_TRADE_TRF_OR_TEXAS_ONLY('V'),

    /**
     * Prior Reference Price Trf Only
     */
    PRIOR_REFERENCE_PRICE_TRF_ONLY('P'),

    /**
     * Weighted Average Price Trf Only
     */
    WEIGHTED_AVERAGE_PRICE_TRF_ONLY('W');

    private static final TradeCondition4[] BY_WIRE = new TradeCondition4[256];

    static {
        for (TradeCondition4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCondition4(char wire) {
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
    public static TradeCondition4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
