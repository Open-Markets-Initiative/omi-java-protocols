package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Error code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorCode {

    /**
     * Unknown Message Type
     */
    UNKNOWN_MESSAGE_TYPE((short) 1, "Unknown Message Type"),

    /**
     * Invalid Message Length
     */
    INVALID_MESSAGE_LENGTH((short) 2, "Invalid Message Length"),

    /**
     * Invalid Characters
     */
    INVALID_CHARACTERS((short) 3, "Invalid Characters"),

    /**
     * Invalid Protocol Version
     */
    INVALID_PROTOCOL_VERSION((short) 4, "Invalid Protocol Version"),

    /**
     * Invalid Line Name
     */
    INVALID_LINE_NAME((short) 5, "Invalid Line Name"),

    /**
     * Maximum Number Of Concurrent Retransmission Request Reached
     */
    MAXIMUM_NUMBER_OF_CONCURRENT_RETRANSMISSION_REQUEST_REACHED((short) 6, "Maximum Number Of Concurrent Retransmission Request Reached"),

    /**
     * Invalid Sequence Number Range
     */
    INVALID_SEQUENCE_NUMBER_RANGE((short) 7, "Invalid Sequence Number Range"),

    /**
     * Continuous Feed Request In Progress
     */
    CONTINUOUS_FEED_REQUEST_IN_PROGRESS((short) 8, "Continuous Feed Request In Progress");

    private final short wire;

    private final String description;

    ErrorCode(short wire, String description) {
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
    public static Optional<ErrorCode> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(UNKNOWN_MESSAGE_TYPE);
            case 2 -> Optional.of(INVALID_MESSAGE_LENGTH);
            case 3 -> Optional.of(INVALID_CHARACTERS);
            case 4 -> Optional.of(INVALID_PROTOCOL_VERSION);
            case 5 -> Optional.of(INVALID_LINE_NAME);
            case 6 -> Optional.of(MAXIMUM_NUMBER_OF_CONCURRENT_RETRANSMISSION_REQUEST_REACHED);
            case 7 -> Optional.of(INVALID_SEQUENCE_NUMBER_RANGE);
            case 8 -> Optional.of(CONTINUOUS_FEED_REQUEST_IN_PROGRESS);
            default -> Optional.empty();
        };
    }
}
