package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums;

/**
 * Type of the order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Limit Order Indicative Non Executable Quote
     */
    LIMIT_ORDER_INDICATIVE_NON_EXECUTABLE_QUOTE((short) 0),

    /**
     * Market Order
     */
    MARKET_ORDER((short) 1),

    /**
     * Named Limit
     */
    NAMED_LIMIT((short) 3),

    /**
     * Named Market
     */
    NAMED_MARKET((short) 4),

    /**
     * Executable Quotes (Private RFQ)
     */
    EXECUTABLE_QUOTES_PRIVATE_RFQ((short) 5);

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderType(short wire) {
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
    public static OrderType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
