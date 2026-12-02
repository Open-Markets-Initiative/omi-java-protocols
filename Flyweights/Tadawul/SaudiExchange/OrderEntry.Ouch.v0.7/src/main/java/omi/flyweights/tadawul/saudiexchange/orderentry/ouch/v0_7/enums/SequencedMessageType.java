package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Indicates the start and end of OUCH operation. Market events (e.g. pre-open, open) are sent via the ITCH protocol
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Acknowledges the receipt and acceptance of a valid Enter Order Message. A successfully entered order will result in an OUCH Accepted Message being sent by the exchange. For an IOC order that expires immediately without trading, the Accepted message has the state Dead
     */
    ACCEPTED_MESSAGE('A'),

    /**
     * A successfully replaced order will result in an OUCH Replaced Message being sent by the exchange. For an order replaced with a new quantity equal to the total executed quantity, the replace is accepted and the Replaced message has the state Dead
     */
    REPLACED_MESSAGE('U'),

    /**
     * Sent by the exchange when an order is cancelled or reduced. May be sent in response to a Cancel Order or Replace Order request, or unsolicited
     */
    CANCELLED_MESSAGE('C'),

    /**
     * Sent by the exchange when a portion of an order is executed
     */
    EXECUTED_ORDER_MESSAGE('E'),

    /**
     * Sent by the exchange when an Enter Order or Replace Order request is rejected
     */
    REJECTED_ORDER_MESSAGE('J');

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
