package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Used by the client to log in to the recovery channel.
     */
    LOGIN_REQUEST_MESSAGE((short) 1),

    /**
     * Used by the server to accept or reject a login request.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Used by the client to request a snapshot of the order book for a segment or an instrument.
     */
    SNAPSHOT_REQUEST_MESSAGE((short) 129),

    /**
     * Used by the server to accept or reject a snapshot request.
     */
    SNAPSHOT_RESPONSE_MESSAGE((short) 130),

    /**
     * Sent once the details of all active orders of an order book, or of every instrument in a segment, are disseminated.
     */
    SNAPSHOT_COMPLETE_MESSAGE((short) 131),

    /**
     * Used by the client to log out of the recovery channel.
     */
    LOGOUT_REQUEST_MESSAGE((short) 5),

    /**
     * Sent by the server for every second for which at least one application message is generated.
     */
    TIME_MESSAGE((short) 84),

    /**
     * Indicates the trading session (pre-opening, regular trading, etc.) that currently applies to an instrument.
     */
    SYMBOL_STATUS_MESSAGE((short) 72),

    /**
     * Sent to indicate that an anonymous limit or market order is added to the order book.
     */
    ADD_ORDER_MESSAGE((short) 65),

    /**
     * Indicates that a named order is added to the order book.
     */
    ADD_ATTRIBUTED_ORDER_MESSAGE((short) 70);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
