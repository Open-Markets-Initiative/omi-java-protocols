package omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums;

/**
 * SRO Required Detail
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition4 {

    /**
     * Not Available
     */
    NA(' '),

    /**
     * Regular Sale
     */
    REGULAR_SALE('@'),

    /**
     * Average Price Trade
     */
    AVERAGE_PRICE_TRADE('B'),

    /**
     * Automatic Execution
     */
    AUTOMATIC_EXECUTION('E'),

    /**
     * Price Variation Trade
     */
    PRICE_VARIATION_TRADE('H'),

    /**
     * Odd Lot Trade
     */
    ODD_LOT_TRADE('I'),

    /**
     * Rule 127 (NYSE only) or Rule 155 (NYSE American Only)
     */
    RULE_127_NYSE_ONLY_OR_RULE_155_NYSE_AMERICAN_ONLY('K'),

    /**
     * Official Closing Price
     */
    OFFICIAL_CLOSING_PRICE('M'),

    /**
     * Prior Reference Price
     */
    PRIOR_REFERENCE_PRICE('P'),

    /**
     * Official Open Price
     */
    OFFICIAL_OPEN_PRICE('Q'),

    /**
     * Stock-Option Trade
     */
    STOCK_OPTION_TRADE('V'),

    /**
     * Cross Trade
     */
    CROSS_TRADE('X');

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
