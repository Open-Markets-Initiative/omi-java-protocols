package omi.flyweights.siac.cts.output.cta.v1_91.enums;

/**
 * Denotes the Trade Detail sale condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Category4 {

    /**
     * No Sro Required Trade Detail
     */
    NO_SRO_REQUIRED_TRADE_DETAIL(' '),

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
     * Rule 127 Or 155
     */
    RULE_127_OR_155('K'),

    /**
     * Market Center Official Close
     */
    MARKET_CENTER_OFFICIAL_CLOSE('M'),

    /**
     * Prior Reference Price
     */
    PRIOR_REFERENCE_PRICE('P'),

    /**
     * Market Center Official Open
     */
    MARKET_CENTER_OFFICIAL_OPEN('Q'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('V'),

    /**
     * Cross Trade
     */
    CROSS_TRADE('X');

    private static final Category4[] BY_WIRE = new Category4[256];

    static {
        for (Category4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Category4(char wire) {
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
    public static Category4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
