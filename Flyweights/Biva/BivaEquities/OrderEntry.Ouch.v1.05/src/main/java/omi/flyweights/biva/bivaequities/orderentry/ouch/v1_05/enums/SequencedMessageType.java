package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * System event message
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Accepted message echoing the data fields of the Enter Order Message
     */
    ACCEPTED_MESSAGE('A'),

    /**
     * Replaced message
     */
    REPLACED_MESSAGE('U'),

    /**
     * Canceled order message
     */
    CANCELED_MESSAGE('C'),

    /**
     * Order executed message
     */
    EXECUTED_ORDER_MESSAGE('E'),

    /**
     * Broken trade message
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * Rejected order message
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
