package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.enums;

/**
 * orderCategory
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCategory {

    /**
     * Lit_Order
     */
    LIT_ORDER((short) 1),

    /**
     * LIS_Order
     */
    LIS_ORDER((short) 2),

    /**
     * Quote_Request
     */
    QUOTE_REQUEST((short) 3),

    /**
     * RFQ_LP_Answer
     */
    RFQ_LP_ANSWER((short) 4),

    /**
     * orderCategory
     */
    NO_VALUE((short) 255);

    private static final OrderCategory[] BY_WIRE = new OrderCategory[256];

    static {
        for (OrderCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderCategory(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrderCategory get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
