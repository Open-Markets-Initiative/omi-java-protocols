package omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_1.enums;

/**
 * Display instruction; see the Display values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Display {

    /**
     * Anonymous-Price to Comply
     */
    ANONYMOUS_PRICE_TO_COMPLY('Y'),

    /**
     * Non-Displayed
     */
    NON_DISPLAYED('N'),

    /**
     * Attributable-Price to Display
     */
    ATTRIBUTABLE_PRICE_TO_DISPLAY('A'),

    /**
     * Imbalance Only
     */
    IMBALANCE_ONLY('I'),

    /**
     * Post-Only (For stocks over $1, NTX Post Only Orders will remove liquidity at any price equal to or better than its limit.)
     */
    POST_ONLY('P'),

    /**
     * Mid-Point Peg Post Only
     */
    MID_POINT_PEG_POST_ONLY('W'),

    /**
     * Mid-Point Peg
     */
    MID_POINT_PEG('M'),

    /**
     * Retail Order Type 1
     */
    RETAIL_ORDER_TYPE_1('O'),

    /**
     * Retail Order Type 2
     */
    RETAIL_ORDER_TYPE_2('T'),

    /**
     * Retail Price Improvement Order, Retail Price Improvement Indicator (RPII)
     */
    RETAIL_PRICE_IMPROVEMENT_ORDER_RPII('Q'),

    /**
     * Retail Price Improvement Order, No RPII
     */
    RETAIL_PRICE_IMPROVEMENT_ORDER_NO_RPII('R'),

    /**
     * Direct Listing Capital Raise
     */
    DIRECT_LISTING_CAPITAL_RAISE('d');

    private static final Display[] BY_WIRE = new Display[256];

    static {
        for (Display value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Display(char wire) {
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
    public static Display get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
