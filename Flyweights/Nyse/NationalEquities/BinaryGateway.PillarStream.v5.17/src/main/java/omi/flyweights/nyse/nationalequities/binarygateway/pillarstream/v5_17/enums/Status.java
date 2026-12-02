package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Pillar Status Code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Request processed successfully
     */
    REQUEST_PROCESSED_SUCCESSFULLY((short) 0),

    /**
     * Not logged in
     */
    NOT_LOGGED_IN((short) 18),

    /**
     * Invalid login details
     */
    INVALID_LOGIN_DETAILS((short) 24),

    /**
     * Already logged in
     */
    ALREADY_LOGGED_IN((short) 27),

    /**
     * Heartbeat timeout
     */
    HEARTBEAT_TIMEOUT((short) 28),

    /**
     * Login timed out
     */
    LOGIN_TIMED_OUT((short) 29),

    /**
     * Invalid message
     */
    INVALID_MESSAGE((short) 33),

    /**
     * No stream permission
     */
    NO_STREAM_PERMISSION((short) 54),

    /**
     * Invalid protocol version
     */
    INVALID_PROTOCOL_VERSION((short) 81),

    /**
     * Message out of sequence
     */
    MESSAGE_OUT_OF_SEQUENCE((short) 82),

    /**
     * Invalid stream
     */
    INVALID_STREAM((short) 84),

    /**
     * Stream not open
     */
    STREAM_NOT_OPEN((short) 85),

    /**
     * Invalid timestamp
     */
    INVALID_TIMESTAMP((short) 86),

    /**
     * Denial of service
     */
    DENIAL_OF_SERVICE((short) 89),

    /**
     * Write permission revoked
     */
    WRITE_PERMISSION_REVOKED((short) 90),

    /**
     * Invalid Multi-message
     */
    INVALID_MULTIMESSAGE((short) 93);

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Status(short wire) {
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
    public static Status get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
