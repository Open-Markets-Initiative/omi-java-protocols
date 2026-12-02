package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Signals an event affecting the entire Nasdaq Nordic system
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Acknowledges receipt and acceptance of a valid Enter Order
     */
    ORDER_ACCEPTED_MESSAGE('A'),

    /**
     * Confirms that an order has been replaced
     */
    ORDER_REPLACED_MESSAGE('U'),

    /**
     * An order has been reduced or cancelled
     */
    CANCELLED_ORDER_MESSAGE('C'),

    /**
     * A cancel request cannot be applied immediately
     */
    CANCEL_PENDING_MESSAGE('P'),

    /**
     * A replace request cannot be applied immediately
     */
    REPLACE_PENDING_MESSAGE('N'),

    /**
     * An order has been executed in whole or in part
     */
    EXECUTED_ORDER_MESSAGE('E'),

    /**
     * An execution has been broken and cannot be reinstated
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * An order has been rejected
     */
    REJECTED_ORDER_MESSAGE('J'),

    /**
     * A cancel request has been rejected
     */
    CANCEL_REJECTED_MESSAGE('I'),

    /**
     * An order has been restated by the system
     */
    ORDER_RESTATED_MESSAGE('T'),

    /**
     * Requests a market maker order refresh
     */
    MMO_REFRESH_REQUEST_MESSAGE('W'),

    /**
     * Indicates the next available UserRefNum
     */
    ACCOUNT_QUERY_RESPONSE_MESSAGE('Q'),

    /**
     * A Gtc order could not be restated in the morning
     */
    GTC_CANCELLED_MESSAGE('G'),

    /**
     * Response to a market making instruction notification
     */
    RESPONSE_TO_MMI_NOTIFICATION_MESSAGE('R'),

    /**
     * An order is pending while the system processes it
     */
    PENDING_ORDER_MESSAGE('M'),

    /**
     * Sent whenever an indication of interest changes its streaming
     */
    STREAM_STATUS_MESSAGE('D');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
