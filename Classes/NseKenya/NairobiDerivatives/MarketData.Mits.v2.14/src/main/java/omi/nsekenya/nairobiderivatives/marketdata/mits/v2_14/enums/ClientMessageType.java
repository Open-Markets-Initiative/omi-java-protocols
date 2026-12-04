package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Message number of a message sent by the user
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClientMessageType {

    /**
     * Log in message.
     */
    LOG_IN_MESSAGE((short) 0, "Log in message."),

    /**
     * Re-Request of 59 messages.
     */
    RE_REQUEST_MESSAGE((short) 3, "Re-Request of 59 messages."),

    /**
     * This message does not contain any details.
     */
    LOG_OUT_MESSAGE((short) 4, "This message does not contain any details."),

    /**
     * Allows users to request data from the system.
     */
    REQUEST_DATA_RETRIEVAL_MESSAGE_36((short) 36, "Allows users to request data from the system."),

    /**
     * Allows users to request data from the system.
     */
    REQUEST_DATA_RETRIEVAL_MESSAGE_37((short) 37, "Allows users to request data from the system."),

    /**
     * Unsubscribe from Display Updates on up to 40 contracts.
     */
    UNSUBSCRIBE_CONTRACT_MESSAGE((short) 42, "Unsubscribe from Display Updates on up to 40 contracts."),

    /**
     * Request the on screen trade history for a contract for the current trading session.
     */
    REQUEST_DAILY_TREND_MESSAGE((short) 61, "Request the on screen trade history for a contract for the current trading session."),

    /**
     * Subscribe to Display Updates on the contracts listed.
     */
    OPTION_CONTRACT_SUBSCRIPTION_MESSAGE((short) 67, "Subscribe to Display Updates on the contracts listed."),

    /**
     * This message contains only a header with message type 84.
     */
    HEART_BEATS_MESSAGE((short) 84, "This message contains only a header with message type 84."),

    /**
     * Subscribe or unsubscribe from the indices service.
     */
    SUBSCRIBING_TO_INDICES_SERVICE_MESSAGE((short) 98, "Subscribe or unsubscribe from the indices service."),

    /**
     * Subscribe to Display Updates on up to 40 contracts.
     */
    FUTURE_CONTRACT_SUBSCRIPTION_MESSAGE((short) 99, "Subscribe to Display Updates on up to 40 contracts."),

    /**
     * Request a Display Update with information for all option contracts traded since the beginning of the trading session.
     */
    OPTION_STATISTICS_REQUEST_MESSAGE((short) 135, "Request a Display Update with information for all option contracts traded since the beginning of the trading session.");

    private final short wire;

    private final String description;

    ClientMessageType(short wire, String description) {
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
    public static Optional<ClientMessageType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(LOG_IN_MESSAGE);
            case 3 -> Optional.of(RE_REQUEST_MESSAGE);
            case 4 -> Optional.of(LOG_OUT_MESSAGE);
            case 36 -> Optional.of(REQUEST_DATA_RETRIEVAL_MESSAGE_36);
            case 37 -> Optional.of(REQUEST_DATA_RETRIEVAL_MESSAGE_37);
            case 42 -> Optional.of(UNSUBSCRIBE_CONTRACT_MESSAGE);
            case 61 -> Optional.of(REQUEST_DAILY_TREND_MESSAGE);
            case 67 -> Optional.of(OPTION_CONTRACT_SUBSCRIPTION_MESSAGE);
            case 84 -> Optional.of(HEART_BEATS_MESSAGE);
            case 98 -> Optional.of(SUBSCRIBING_TO_INDICES_SERVICE_MESSAGE);
            case 99 -> Optional.of(FUTURE_CONTRACT_SUBSCRIPTION_MESSAGE);
            case 135 -> Optional.of(OPTION_STATISTICS_REQUEST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
