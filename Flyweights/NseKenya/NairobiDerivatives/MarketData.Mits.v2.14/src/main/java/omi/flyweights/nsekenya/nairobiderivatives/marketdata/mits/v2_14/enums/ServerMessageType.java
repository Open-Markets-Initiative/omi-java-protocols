package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Message number of a message sent by the exchange
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ServerMessageType {

    /**
     * Returned to users when the user successfully authenticates to the system.
     */
    SUCCESSFUL_LOG_IN_RESPONSE_MESSAGE((short) 1),

    /**
     * A heartbeat message sent to the logged in member as simply a blank header.
     */
    HEART_BEAT_MESSAGE((short) 10),

    /**
     * Returned to a user when a successful TCP socket connection is established to the system.
     */
    SESSION_KEY_CHALLENGE_MESSAGE((short) 16),

    /**
     * Request Data Header and the compressed data returned.
     */
    DOWNLOAD_DATA_RESPONSE_MESSAGE_36((short) 36),

    /**
     * Request Data Header and the compressed data returned.
     */
    DOWNLOAD_DATA_RESPONSE_MESSAGE_37((short) 37),

    /**
     * Sent when an order has been matched or trading has occurred between two parties.
     */
    COMPLETED_TRADE_MESSAGE((short) 58),

    /**
     * Returned whenever on screen activity is recorded on a particular contract.
     */
    DISPLAY_UPDATE_MESSAGE((short) 59),

    /**
     * Each Index will be sent in this format.
     */
    INDICES_MESSAGE((short) 60),

    /**
     * On screen trade activity recorded on a particular contract.
     */
    DAILY_TREND_REPLY_MESSAGE((short) 61),

    /**
     * A 99 message is received in reply to a 99 message.
     */
    PRICE_UPDATE_MESSAGE((short) 99),

    /**
     * Updates or inserts received intra-session, which always contains only one record.
     */
    DATA_UPDATE_MESSAGE((short) 123),

    /**
     * Error and information messages.
     */
    EXCHANGE_ANNOUNCEMENTS_MESSAGE((short) 125),

    /**
     * Sent on the failure or the recovery of the exchange trading system.
     */
    NOTIFICATION_OF_FAILURE_MESSAGE((short) 127),

    /**
     * Returned in response to an incoming message to indicate a failure to process this message for some business validation failure.
     */
    BUSINESS_MESSAGE_REJECT_MESSAGE((short) 132);

    private static final ServerMessageType[] BY_WIRE = new ServerMessageType[256];

    static {
        for (ServerMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ServerMessageType(short wire) {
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
    public static ServerMessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
