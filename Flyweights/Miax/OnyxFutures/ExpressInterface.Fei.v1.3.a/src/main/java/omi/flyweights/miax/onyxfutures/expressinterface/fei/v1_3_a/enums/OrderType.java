package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

/**
 * Order Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderType {

    /**
     * Limit Order
     */
    LIMIT_ORDER('1'),

    /**
     * Stop Limit Order
     */
    STOP_LIMIT_ORDER('2'),

    /**
     * Market Order
     */
    MARKET_ORDER('3'),

    /**
     * Stop Market Order
     */
    STOP_MARKET_ORDER('4'),

    /**
     * Market Order With Protection
     */
    MARKET_ORDER_WITH_PROTECTION('5'),

    /**
     * Market Limit Order
     */
    MARKET_LIMIT_ORDER('6'),

    /**
     * Stop Market Order With Protection
     */
    STOP_MARKET_ORDER_WITH_PROTECTION('7');

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderType(char wire) {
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
    public static OrderType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
