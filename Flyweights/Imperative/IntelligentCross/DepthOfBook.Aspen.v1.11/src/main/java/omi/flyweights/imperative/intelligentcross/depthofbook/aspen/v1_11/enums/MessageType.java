package omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_11.enums;

/**
 * Code identifying message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This message appears on all quote channels and indicates the beginning of a spin message cycle
     */
    MARKET_EVENT_MESSAGE('A'),

    /**
     * Symbol Information
     */
    SYMBOL_INFORMATION_MESSAGE('B'),

    /**
     * Symbol State
     */
    SYMBOL_STATE_MESSAGE('C'),

    /**
     * New Order Add
     */
    NEW_ORDER_ADD_MESSAGE('D'),

    /**
     * Order Partial Cancel
     */
    ORDER_PARTIAL_CANCEL_MESSAGE('F'),

    /**
     * Order Cancel All
     */
    ORDER_CANCEL_ALL_MESSAGE('G'),

    /**
     * Order Updated
     */
    ORDER_UPDATED_MESSAGE('H'),

    /**
     * Sent when a visible order is executed
     */
    ORDER_EXECUTED_MESSAGE('J'),

    /**
     * Sent when a hidden order is executed
     */
    TRADE_MESSAGE('K'),

    /**
     * Trade Break
     */
    TRADE_BREAK_MESSAGE('M');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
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
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
