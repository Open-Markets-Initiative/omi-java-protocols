package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums;

/**
 * Sale Condition Modifier Level 4, used for special sale condition codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorrectedSpecialSaleCondition {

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
    OFFICIAL_CLOSE_PRICE('M'),

    /**
     * Prior Reference Price
     */
    PRIOR_REFERENCE_PRICE('P'),

    /**
     * Nasdaq Official Opening Price (NOOP)
     */
    OFFICIAL_OPENING_PRICE('Q'),

    /**
     * Split Trade
     */
    SPLIT_TRADE('S'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('V'),

    /**
     * Average Price Trade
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

    private static final CorrectedSpecialSaleCondition[] BY_WIRE = new CorrectedSpecialSaleCondition[256];

    static {
        for (CorrectedSpecialSaleCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CorrectedSpecialSaleCondition(char wire) {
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
    public static CorrectedSpecialSaleCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
