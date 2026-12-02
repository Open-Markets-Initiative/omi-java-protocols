package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.enums;

/**
 * Code identifying message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Transitions in the overall session state
     */
    MARKET_EVENT_MESSAGE('A'),

    /**
     * Reference data for each symbol that may be traded
     */
    SYMBOL_INFORMATION_MESSAGE('B'),

    /**
     * Individual symbol trading state (halts)
     */
    SYMBOL_STATE_MESSAGE('C'),

    /**
     * A new resting order added to the book
     */
    NEW_ORDER_ADD_MESSAGE('D'),

    /**
     * Part of a resting order is canceled
     */
    ORDER_PARTIAL_CANCEL_MESSAGE('F'),

    /**
     * Sent when the order is canceled in its entirety
     */
    ORDER_CANCEL_ALL_MESSAGE('G'),

    /**
     * Sent when an order is executed
     */
    ORDER_EXECUTED_MESSAGE('J'),

    /**
     * Sent when a hidden order is executed
     */
    TRADE_MESSAGE('K'),

    /**
     * Sent whenever an execution on CIX ATS is cancelled
     */
    TRADE_CANCEL_MESSAGE('L'),

    /**
     * Sent whenever an execution on CIX ATS is amended
     */
    TRADE_CORRECT_MESSAGE('M');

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
