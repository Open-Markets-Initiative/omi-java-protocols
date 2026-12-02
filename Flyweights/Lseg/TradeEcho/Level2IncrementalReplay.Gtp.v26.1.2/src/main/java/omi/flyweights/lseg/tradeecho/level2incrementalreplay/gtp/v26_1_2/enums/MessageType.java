package omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Used by the client to log in to the replay or recovery channel
     */
    LOGIN_REQUEST_MESSAGE((short) 1),

    /**
     * Used by the client to request a retransmission of messages on the replay channel
     */
    REPLAY_REQUEST_MESSAGE((short) 3),

    /**
     * Used by the server to accept or reject a login request to the replay or recovery channel
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Used by the server to respond to a retransmission request on the replay channel
     */
    REPLAY_RESPONSE_MESSAGE((short) 4),

    /**
     * Used by the server to indicate the successful completion of servicing a message replay or a recovery request
     */
    REPLAY_AND_RECOVERY_COMPLETE_MESSAGE((short) 131),

    /**
     * Broadcast at the start and end of day on TRADEcho. Customers should consider the SI Quote book to be empty following receipt of this message; no explicit Order Book Clear or delete order messages will be sent
     */
    SYSTEM_EVENT_MESSAGE((short) 83),

    /**
     * Used to disseminate a limited set of data for all configured instrument types on the real-time channels
     */
    INSTRUMENT_DIRECTORY_MESSAGE((short) 112),

    /**
     * Used to communicate status of an instrument. Instrument status messages are disseminated prior to system event start of day message
     */
    INSTRUMENT_STATUS_MESSAGE((short) 72),

    /**
     * Sent to instruct recipients to delete a quote
     */
    DELETE_ORDER_MESSAGE((short) 68),

    /**
     * Sent to instruct recipients to remove all quotes from the book for the specified instrument
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 121),

    /**
     * Publishing Systematic Internaliser (SI) Quotes
     */
    SI_QUOTE_MESSAGE((short) 71);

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
