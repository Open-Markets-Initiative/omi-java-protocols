package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Error code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorCode {

    /**
     * Unknown Message Type
     */
    UNKNOWN_MESSAGE_TYPE((short) 1),

    /**
     * Invalid Message Length
     */
    INVALID_MESSAGE_LENGTH((short) 2),

    /**
     * Invalid Characters
     */
    INVALID_CHARACTERS((short) 3),

    /**
     * Invalid Protocol Version
     */
    INVALID_PROTOCOL_VERSION((short) 4),

    /**
     * Invalid Line Name
     */
    INVALID_LINE_NAME((short) 5),

    /**
     * Maximum Number Of Concurrent Retransmission Request Reached
     */
    MAXIMUM_NUMBER_OF_CONCURRENT_RETRANSMISSION_REQUEST_REACHED((short) 6),

    /**
     * Invalid Sequence Number Range
     */
    INVALID_SEQUENCE_NUMBER_RANGE((short) 7),

    /**
     * Continuous Feed Request In Progress
     */
    CONTINUOUS_FEED_REQUEST_IN_PROGRESS((short) 8);

    private static final ErrorCode[] BY_WIRE = new ErrorCode[256];

    static {
        for (ErrorCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ErrorCode(short wire) {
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
    public static ErrorCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
