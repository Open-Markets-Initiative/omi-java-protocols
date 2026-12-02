package omi.flyweights.cboe.cxaequities.multicasttopofbook.spin.v1_0_10.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * First message sent to the Spin Server by the client process after the connection to the Spin Server is established. Failure to login before sending any other message type will result in the connection being dropped by the Spin Server. Identical format to the GRP Login message.
     */
    LOGIN_MESSAGE((short) 1),

    /**
     * Sent by the Spin Server to the client process in response to a Login message. The Status field reflects an accepted login or the reason the session was not accepted. If login fails, the connection will be dropped after the Login Response message is sent.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Sent once per second by the Spin Server, indicating through what sequence number a spin is available.
     */
    SPIN_IMAGE_AVAILABLE_MESSAGE((short) 128),

    /**
     * Used by a client's process to request transmission of a spin of the unit's order book.
     */
    SPIN_REQUEST_MESSAGE((short) 129),

    /**
     * Sent by the Spin Server in response to a client's Spin Request message indicating whether a spin will be sent.
     */
    SPIN_RESPONSE_MESSAGE((short) 130),

    /**
     * Sent to indicate that all messages for the spin requested have been sent. A Spin Finished message is only sent if a Spin Request was not rejected. Upon receipt, any buffered multicast messages should be applied to the client's copy of the book to make it current.
     */
    SPIN_FINISHED_MESSAGE((short) 131),

    /**
     * Indicates the current trading status of a security. Included in a spin response so the client can populate trading state for each symbol.
     */
    TRADING_STATUS_MESSAGE((short) 59),

    /**
     * Carries the current inside price and quantity for a single side of a symbol. Included in a spin response so the client can populate the top-of-book state.
     */
    SINGLE_SIDE_UPDATE_MESSAGE((short) 228),

    /**
     * Carries the current inside prices and quantities for both sides of a symbol. Included in a spin response so the client can populate the top-of-book state.
     */
    TWO_SIDE_UPDATE_MESSAGE((short) 229),

    /**
     * Carries the latest calculated market value for a specified symbol. Included in a spin response so the client can populate the latest index, iNAV, or closing price value.
     */
    CALCULATED_VALUE_MESSAGE((short) 227);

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
