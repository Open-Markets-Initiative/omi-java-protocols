package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums;

/**
 * Value identifying unsequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Enters a new order into Nasdaq Nordic
     */
    ENTER_ORDER_MESSAGE('O'),

    /**
     * Alters attributes of a live order in a single message
     */
    REPLACE_ORDER_MESSAGE('U'),

    /**
     * Requests that an order be cancelled or reduced
     */
    CANCEL_ORDER_MESSAGE('X'),

    /**
     * Requests the next available UserRefNum when recovering state
     */
    ACCOUNT_QUERY_MESSAGE('Q'),

    /**
     * Requests a market making instruction notification
     */
    MMI_NOTIFICATION_REQUEST_MESSAGE('M');

    private static final UnsequencedMessageType[] BY_WIRE = new UnsequencedMessageType[256];

    static {
        for (UnsequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnsequencedMessageType(char wire) {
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
    public static UnsequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
