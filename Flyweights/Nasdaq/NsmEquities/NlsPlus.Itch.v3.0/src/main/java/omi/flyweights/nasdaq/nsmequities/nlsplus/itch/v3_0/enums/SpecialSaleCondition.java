package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums;

/**
 * Used for special sale condition codes. This field is case sensitive
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialSaleCondition {

    /**
     * Acquisition
     */
    ACQUISITION('A'),

    /**
     * Bunched
     */
    BUNCHED('B'),

    /**
     * Distribution
     */
    DISTRIBUTION('D'),

    /**
     * Price Variation Transaction
     */
    PRICE_VARIATION_TRANSACTION('H'),

    /**
     * Nasdaq Official Close Price (NOCP)
     */
    NASDAQ_OFFICIAL_CLOSE_PRICE('M'),

    /**
     * Prior Reference Price
     */
    PRIOR_REFERENCE_PRICE('P'),

    /**
     * Nasdaq Official Opening Price (NOOP)
     */
    NASDAQ_OFFICIAL_OPENING_PRICE('Q'),

    /**
     * Split Trade
     */
    SPLIT_TRADE('S'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('V'),

    /**
     * Average Price Trade. Nls Plus uses this code for all Average Price Trades regardless of listing market
     */
    AVERAGE_PRICE_TRADE('W'),

    /**
     * Cross Trade
     */
    CROSS_TRADE('X'),

    /**
     * Odd lot execution
     */
    ODD_LOT_EXECUTION('o'),

    /**
     * Odd Lot Cross execution
     */
    ODD_LOT_CROSS_EXECUTION('x'),

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final SpecialSaleCondition[] BY_WIRE = new SpecialSaleCondition[256];

    static {
        for (SpecialSaleCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialSaleCondition(char wire) {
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
    public static SpecialSaleCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
