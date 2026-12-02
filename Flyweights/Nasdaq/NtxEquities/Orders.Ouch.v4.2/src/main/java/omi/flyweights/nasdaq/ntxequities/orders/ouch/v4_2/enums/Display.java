package omi.flyweights.nasdaq.ntxequities.orders.ouch.v4_2.enums;

/**
 * Display
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Display {

    /**
     * Attributable-Price to Display
     */
    ATTRIBUTABLE_PRICE('A'),

    /**
     * Anonymous-Price to Comply
     */
    ANONYMOUS_PRICE('Y'),

    /**
     * Non-Display
     */
    NON_DISPLAY('N'),

    /**
     * Post-Only
     */
    POST_ONLY('P'),

    /**
     * Imbalance-Only (for opening and closing cross only)
     */
    IMBALANCE_ONLY('I'),

    /**
     * Entered as displayed but changed to non-displayed (Priced to comply)
     */
    CHANGED_TO_NON_DISPLAYED('Z'),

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
     * Retail Price Improvement Order
     */
    RETAIL_PRICE_IMPROVEMENT_ORDER('Q');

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
