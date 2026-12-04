package omi.athex.oasis.controlchannel.iocp.v5_1.enums;

import java.util.Optional;

/**
 * The result of the server's reply: 0 for success, otherwise an error code of Appendix II
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Result {

    /**
     * The client sent an invalid transmission/retransmission state
     */
    INVALID_STATE((short) -4, "The client sent an invalid transmission/retransmission state"),

    /**
     * The client does not have a data connection with the Iocp
     */
    NO_DATA_CONNECTION((short) -3, "The client does not have a data connection with the Iocp"),

    /**
     * The control message was handled by the Iocp successfully
     */
    SUCCESS((short) 0, "The control message was handled by the Iocp successfully"),

    /**
     * The client sent an invalid user name during authentication
     */
    INVALID_USER_NAME((short) 101, "The client sent an invalid user name during authentication"),

    /**
     * The client sent an invalid user password during authentication
     */
    INVALID_USER_PASSWORD((short) 102, "The client sent an invalid user password during authentication"),

    /**
     * The client sent an invalid random number during authentication
     */
    INVALID_RANDOM_NUMBER((short) 103, "The client sent an invalid random number during authentication"),

    /**
     * The client in this session is already logged in (authenticated)
     */
    ALREADY_LOGGED_IN((short) 104, "The client in this session is already logged in (authenticated)"),

    /**
     * The client tried to close an invalid channel type
     */
    INVALID_CHANNEL_TYPE((short) 201, "The client tried to close an invalid channel type"),

    /**
     * The client tried to stop a transmission which is already stopped
     */
    TRANSMISSION_NEVER_STARTED((short) 301, "The client tried to stop a transmission which is already stopped"),

    /**
     * The client tried to start a transmission which is already started
     */
    TRANSMISSION_NEVER_STOPPED((short) 302, "The client tried to start a transmission which is already started"),

    /**
     * The client sent an invalid Last Packet serial number
     */
    INVALID_LAST_PACKET_SENT((short) 303, "The client sent an invalid Last Packet serial number"),

    /**
     * The client issued a transmission start/stop message for an invalid data feed type
     */
    INVALID_TRANSMISSION_DATA_FEED_TYPE((short) 304, "The client issued a transmission start/stop message for an invalid data feed type"),

    /**
     * The given client/Account type is not allowed to receive data for this data feed type
     */
    DATA_FEED_TYPE_NOT_ALLOWED((short) 305, "The given client/Account type is not allowed to receive data for this data feed type"),

    /**
     * The client sent an invalid retransmission range
     */
    INVALID_RETRANSMISSION_RANGE((short) 401, "The client sent an invalid retransmission range"),

    /**
     * The client sent an invalid retransmission ID
     */
    INVALID_RETRANSMISSION_ID((short) 402, "The client sent an invalid retransmission ID"),

    /**
     * The client sent an invalid retransmission category
     */
    INVALID_RETRANSMISSION_CATEGORY((short) 403, "The client sent an invalid retransmission category"),

    /**
     * The client sent an invalid retransmission instrument type
     */
    INVALID_RETRANSMISSION_INSTRUMENT_TYPE((short) 404, "The client sent an invalid retransmission instrument type"),

    /**
     * The given client/Account type is not allowed to receive data feeds for this instrument and/or category
     */
    RETRANSMISSION_NOT_ALLOWED((short) 405, "The given client/Account type is not allowed to receive data feeds for this instrument and/or category"),

    /**
     * No more retransmissions allowed for the given client
     */
    NO_MORE_RETRANSMISSIONS((short) 407, "No more retransmissions allowed for the given client"),

    /**
     * The client data channel connection is registered as Down
     */
    DATA_CHANNEL_DOWN((short) 501, "The client data channel connection is registered as Down"),

    /**
     * The client control channel connection has been authenticated
     */
    CONTROL_CHANNEL_AUTHENTICATED((short) 502, "The client control channel connection has been authenticated"),

    /**
     * The client queried for the status of an invalid channel type
     */
    INVALID_CHANNEL_TYPE_TO_CHECK((short) 503, "The client queried for the status of an invalid channel type");

    private final short wire;

    private final String description;

    Result(short wire, String description) {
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
    public static Optional<Result> fromWire(short wire) {
        return switch (wire) {
            case -4 -> Optional.of(INVALID_STATE);
            case -3 -> Optional.of(NO_DATA_CONNECTION);
            case 0 -> Optional.of(SUCCESS);
            case 101 -> Optional.of(INVALID_USER_NAME);
            case 102 -> Optional.of(INVALID_USER_PASSWORD);
            case 103 -> Optional.of(INVALID_RANDOM_NUMBER);
            case 104 -> Optional.of(ALREADY_LOGGED_IN);
            case 201 -> Optional.of(INVALID_CHANNEL_TYPE);
            case 301 -> Optional.of(TRANSMISSION_NEVER_STARTED);
            case 302 -> Optional.of(TRANSMISSION_NEVER_STOPPED);
            case 303 -> Optional.of(INVALID_LAST_PACKET_SENT);
            case 304 -> Optional.of(INVALID_TRANSMISSION_DATA_FEED_TYPE);
            case 305 -> Optional.of(DATA_FEED_TYPE_NOT_ALLOWED);
            case 401 -> Optional.of(INVALID_RETRANSMISSION_RANGE);
            case 402 -> Optional.of(INVALID_RETRANSMISSION_ID);
            case 403 -> Optional.of(INVALID_RETRANSMISSION_CATEGORY);
            case 404 -> Optional.of(INVALID_RETRANSMISSION_INSTRUMENT_TYPE);
            case 405 -> Optional.of(RETRANSMISSION_NOT_ALLOWED);
            case 407 -> Optional.of(NO_MORE_RETRANSMISSIONS);
            case 501 -> Optional.of(DATA_CHANNEL_DOWN);
            case 502 -> Optional.of(CONTROL_CHANNEL_AUTHENTICATED);
            case 503 -> Optional.of(INVALID_CHANNEL_TYPE_TO_CHECK);
            default -> Optional.empty();
        };
    }
}
