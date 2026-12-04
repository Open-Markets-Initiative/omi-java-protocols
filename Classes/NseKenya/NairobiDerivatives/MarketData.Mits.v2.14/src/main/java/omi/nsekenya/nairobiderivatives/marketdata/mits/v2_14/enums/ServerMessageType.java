package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Message number of a message sent by the exchange
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ServerMessageType {

    /**
     * Returned to users when the user successfully authenticates to the system.
     */
    SUCCESSFUL_LOG_IN_RESPONSE_MESSAGE((short) 1, "Returned to users when the user successfully authenticates to the system."),

    /**
     * A heartbeat message sent to the logged in member as simply a blank header.
     */
    HEART_BEAT_MESSAGE((short) 10, "A heartbeat message sent to the logged in member as simply a blank header."),

    /**
     * Returned to a user when a successful TCP socket connection is established to the system.
     */
    SESSION_KEY_CHALLENGE_MESSAGE((short) 16, "Returned to a user when a successful TCP socket connection is established to the system."),

    /**
     * Request Data Header and the compressed data returned.
     */
    DOWNLOAD_DATA_RESPONSE_MESSAGE_36((short) 36, "Request Data Header and the compressed data returned."),

    /**
     * Request Data Header and the compressed data returned.
     */
    DOWNLOAD_DATA_RESPONSE_MESSAGE_37((short) 37, "Request Data Header and the compressed data returned."),

    /**
     * Sent when an order has been matched or trading has occurred between two parties.
     */
    COMPLETED_TRADE_MESSAGE((short) 58, "Sent when an order has been matched or trading has occurred between two parties."),

    /**
     * Returned whenever on screen activity is recorded on a particular contract.
     */
    DISPLAY_UPDATE_MESSAGE((short) 59, "Returned whenever on screen activity is recorded on a particular contract."),

    /**
     * Each Index will be sent in this format.
     */
    INDICES_MESSAGE((short) 60, "Each Index will be sent in this format."),

    /**
     * On screen trade activity recorded on a particular contract.
     */
    DAILY_TREND_REPLY_MESSAGE((short) 61, "On screen trade activity recorded on a particular contract."),

    /**
     * A 99 message is received in reply to a 99 message.
     */
    PRICE_UPDATE_MESSAGE((short) 99, "A 99 message is received in reply to a 99 message."),

    /**
     * Updates or inserts received intra-session, which always contains only one record.
     */
    DATA_UPDATE_MESSAGE((short) 123, "Updates or inserts received intra-session, which always contains only one record."),

    /**
     * Error and information messages.
     */
    EXCHANGE_ANNOUNCEMENTS_MESSAGE((short) 125, "Error and information messages."),

    /**
     * Sent on the failure or the recovery of the exchange trading system.
     */
    NOTIFICATION_OF_FAILURE_MESSAGE((short) 127, "Sent on the failure or the recovery of the exchange trading system."),

    /**
     * Returned in response to an incoming message to indicate a failure to process this message for some business validation failure.
     */
    BUSINESS_MESSAGE_REJECT_MESSAGE((short) 132, "Returned in response to an incoming message to indicate a failure to process this message for some business validation failure.");

    private final short wire;

    private final String description;

    ServerMessageType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ServerMessageType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SUCCESSFUL_LOG_IN_RESPONSE_MESSAGE);
            case 10 -> Optional.of(HEART_BEAT_MESSAGE);
            case 16 -> Optional.of(SESSION_KEY_CHALLENGE_MESSAGE);
            case 36 -> Optional.of(DOWNLOAD_DATA_RESPONSE_MESSAGE_36);
            case 37 -> Optional.of(DOWNLOAD_DATA_RESPONSE_MESSAGE_37);
            case 58 -> Optional.of(COMPLETED_TRADE_MESSAGE);
            case 59 -> Optional.of(DISPLAY_UPDATE_MESSAGE);
            case 60 -> Optional.of(INDICES_MESSAGE);
            case 61 -> Optional.of(DAILY_TREND_REPLY_MESSAGE);
            case 99 -> Optional.of(PRICE_UPDATE_MESSAGE);
            case 123 -> Optional.of(DATA_UPDATE_MESSAGE);
            case 125 -> Optional.of(EXCHANGE_ANNOUNCEMENTS_MESSAGE);
            case 127 -> Optional.of(NOTIFICATION_OF_FAILURE_MESSAGE);
            case 132 -> Optional.of(BUSINESS_MESSAGE_REJECT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
