package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0.enums;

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
     * Post-Only
     */
    POST_ONLY('P'),

    /**
     * Mid-Point Peg Post Only
     */
    MID_POINT_PEG_POST_ONLY('W'),

    /**
     * Post-Only and Attributable - Price to Display
     */
    POST_ONLY_AND_ATTRIBUTABLE_PRICE_TO_DISPLAY('L'),

    /**
     * Retail Order Type 1
     */
    RETAIL_ORDER_TYPE_1('O'),

    /**
     * Retail Order Type 2
     */
    RETAIL_ORDER_TYPE_2('T'),

    /**
     * Retail Price Improvement Order
     */
    RETAIL_PRICE_IMPROVEMENT_ORDER('Q'),

    /**
     * Mid-Point Peg
     */
    MID_POINT_PEG('M'),

    /**
     * Mid-Point Peg and Mid-Point Trade Now
     */
    MID_POINT_PEG_AND_MID_POINT_TRADE_NOW('m'),

    /**
     * Non-Display and Mid-Point Trade Now
     */
    NON_DISPLAY_AND_MID_POINT_TRADE_NOW('n'),

    /**
     * M-ELO and Continuous Book Midpoint
     */
    M_ELO_AND_CONTINUOUS_BOOK_MIDPOINT('B');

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
