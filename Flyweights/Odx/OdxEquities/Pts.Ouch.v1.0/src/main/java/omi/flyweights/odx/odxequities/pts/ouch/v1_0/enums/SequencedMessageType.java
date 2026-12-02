package omi.flyweights.odx.odxequities.pts.ouch.v1_0.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * A System Event Message signals a ODX PTS system wide event
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * An Order Accepted Message acknowledges the receipt and acceptance of a valid Enter Order Message
     */
    ORDER_ACCEPTED_MESSAGE('A'),

    /**
     * An Order Replaced Message acknowledges the receipt and acceptance of a valid Replace Order Message
     */
    ORDER_REPLACED_MESSAGE('U'),

    /**
     * An Order Canceled Message informs that an order has been canceled
     */
    ORDER_CANCELED_MESSAGE('C'),

    /**
     * An Order AIQ Canceled Message informs that an order has been canceled by the ODX PTS trading system to prevent a self-trade
     */
    ORDER_AIQ_CANCELED_MESSAGE('D'),

    /**
     * An Order Executed Message informs that all or part of an order has been executed
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * An Order Rejected Message may be sent in response to an Enter Order Message if the order cannot be accepted
     */
    ORDER_REJECTED_MESSAGE('J');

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
