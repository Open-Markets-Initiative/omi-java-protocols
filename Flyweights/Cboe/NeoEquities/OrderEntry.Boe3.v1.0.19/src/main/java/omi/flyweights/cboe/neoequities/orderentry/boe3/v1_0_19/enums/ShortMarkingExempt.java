package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Used by regulators to identify directional neutral accounts
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortMarkingExempt {

    /**
     * Short Market Exempt
     */
    SHORT_MARKET_EXEMPT('0'),

    /**
     * Buy Of A New Order Cross Is Short Marking Exempt
     */
    BUY_OF_A_NEW_ORDER_CROSS_IS_SHORT_MARKING_EXEMPT('1'),

    /**
     * Sell Of A New Order Cross Is Short Marking Exempt
     */
    SELL_OF_A_NEW_ORDER_CROSS_IS_SHORT_MARKING_EXEMPT('2'),

    /**
     * Both Sides Of A New Order Cross Is Short Marking Exempt
     */
    BOTH_SIDES_OF_A_NEW_ORDER_CROSS_IS_SHORT_MARKING_EXEMPT('3'),

    /**
     * NULL (0x00), Not Short Marking Exempt
     */
    NOT_SHORT_MARKING_EXEMPT('0');

    private static final ShortMarkingExempt[] BY_WIRE = new ShortMarkingExempt[256];

    static {
        for (ShortMarkingExempt value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortMarkingExempt(char wire) {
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
    public static ShortMarkingExempt get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
