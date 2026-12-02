package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Acknowledges the receipt and acceptance of a valid Enter Order Message
     */
    ORDER_ACCEPTED('A'),

    /**
     * System notification indicating acceptance of a mass cancel request.
     */
    MASS_CANCEL_ACCEPTED('M'),

    /**
     * System notification indicating that an order has been rejected.
     */
    ORDER_REJECTED('J'),

    /**
     * System notification indicating that an order has been successfully replaced.
     */
    ORDER_REPLACED('U'),

    /**
     * System notification indicating that an order has been canceled.
     */
    ORDER_CANCELED('C'),

    /**
     * System notification indicating that an order (or order leg) has been executed.
     */
    ORDER_EXECUTED('E');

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
