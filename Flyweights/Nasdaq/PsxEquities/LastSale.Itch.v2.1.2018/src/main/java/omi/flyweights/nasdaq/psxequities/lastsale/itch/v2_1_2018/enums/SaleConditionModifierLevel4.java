package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2018.enums;

/**
 * Sale Condition Modifier Level 4 value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionModifierLevel4 {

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
     * PSX Official Close Price – for PSX-listed securities only
     */
    PSX_OFFICIAL_CLOSE_PRICE('M'),

    /**
     * Prior Reference Price
     */
    PRIOR_REFERENCE_PRICE('P'),

    /**
     * PSX Official Opening Price – for PSX-listed securities only
     */
    PSX_OFFICIAL_OPENING_PRICE('Q'),

    /**
     * Split Trade
     */
    SPLIT_TRADE('S'),

    /**
     * Weighted Average Price
     */
    WEIGHTED_AVERAGE_PRICE('W'),

    /**
     * Cross Trade – For PSX-listed securities only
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

    private static final SaleConditionModifierLevel4[] BY_WIRE = new SaleConditionModifierLevel4[256];

    static {
        for (SaleConditionModifierLevel4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleConditionModifierLevel4(char wire) {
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
    public static SaleConditionModifierLevel4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
