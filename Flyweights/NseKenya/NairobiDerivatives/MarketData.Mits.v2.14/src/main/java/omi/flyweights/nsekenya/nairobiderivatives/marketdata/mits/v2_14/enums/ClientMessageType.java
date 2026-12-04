package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Message number of a message sent by the user
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClientMessageType {

    /**
     * Log in message.
     */
    LOG_IN_MESSAGE((short) 0),

    /**
     * Re-Request of 59 messages.
     */
    RE_REQUEST_MESSAGE((short) 3),

    /**
     * This message does not contain any details.
     */
    LOG_OUT_MESSAGE((short) 4),

    /**
     * Allows users to request data from the system.
     */
    REQUEST_DATA_RETRIEVAL_MESSAGE_36((short) 36),

    /**
     * Allows users to request data from the system.
     */
    REQUEST_DATA_RETRIEVAL_MESSAGE_37((short) 37),

    /**
     * Unsubscribe from Display Updates on up to 40 contracts.
     */
    UNSUBSCRIBE_CONTRACT_MESSAGE((short) 42),

    /**
     * Request the on screen trade history for a contract for the current trading session.
     */
    REQUEST_DAILY_TREND_MESSAGE((short) 61),

    /**
     * Subscribe to Display Updates on the contracts listed.
     */
    OPTION_CONTRACT_SUBSCRIPTION_MESSAGE((short) 67),

    /**
     * This message contains only a header with message type 84.
     */
    HEART_BEATS_MESSAGE((short) 84),

    /**
     * Subscribe or unsubscribe from the indices service.
     */
    SUBSCRIBING_TO_INDICES_SERVICE_MESSAGE((short) 98),

    /**
     * Subscribe to Display Updates on up to 40 contracts.
     */
    FUTURE_CONTRACT_SUBSCRIPTION_MESSAGE((short) 99),

    /**
     * Request a Display Update with information for all option contracts traded since the beginning of the trading session.
     */
    OPTION_STATISTICS_REQUEST_MESSAGE((short) 135);

    private static final ClientMessageType[] BY_WIRE = new ClientMessageType[256];

    static {
        for (ClientMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClientMessageType(short wire) {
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
    public static ClientMessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
