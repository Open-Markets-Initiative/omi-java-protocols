package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums;

/**
 * Condition changing the behaviour of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderConditionValue {

    /**
     * Market Maker Order
     */
    MARKET_MAKER_ORDER('W'),

    /**
     * Market Maker Order Refresh
     */
    MARKET_MAKER_ORDER_REFRESH('U'),

    /**
     * Top Of Book
     */
    TOP_OF_BOOK('P'),

    /**
     * Dark Lit Sweep
     */
    DARK_LIT_SWEEP('Q'),

    /**
     * Trade Now
     */
    TRADE_NOW('T');

    private static final OrderConditionValue[] BY_WIRE = new OrderConditionValue[256];

    static {
        for (OrderConditionValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderConditionValue(char wire) {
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
    public static OrderConditionValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
