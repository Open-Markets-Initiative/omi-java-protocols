package omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The Order Accepted message acknowledges the receipt and acceptance of a valid Enter Order message. The data fields from the Enter Order message are echoed back in the Order Accepted message, but some of the accepted values may differ from the entered values for some fields, depending on the state of the order. If the order for example traded immediately at entry, the Order Accepted message will show the state of the order after the trade.
     */
    ORDER_ACCEPTED_MESSAGE('A'),

    /**
     * This message is returned when an Enter Order, Replace Order, Cancel Order or Cancel By Order ID message is rejected
     */
    ORDER_REJECTED_MESSAGE('J'),

    /**
     * The Order Replaced message acknowledges the receipt and acceptance of a valid Replace Order message.
     */
    ORDER_REPLACED_MESSAGE('U'),

    /**
     * The Order Cancelled message informs the ASX Trade OUCH user that an order has been cancelled. This could be to acknowledge a Cancel Order or Cancel By Order Id message, or it could be as a result of system cancellation of an order.
     */
    ORDER_CANCELLED_MESSAGE('C'),

    /**
     * The Order Executed message is returned when an order partially or fully trades.
     */
    ORDER_EXECUTED_MESSAGE('E');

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
