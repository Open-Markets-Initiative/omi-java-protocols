package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * terminationCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TerminationCode {

    /**
     * UNSPECIFIED
     */
    UNSPECIFIED((short) 0),

    /**
     * FINISHED
     */
    FINISHED((short) 1),

    /**
     * UNNEGOTIATED
     */
    UNNEGOTIATED((short) 2),

    /**
     * NOT_ESTABLISHED
     */
    NOT_ESTABLISHED((short) 3),

    /**
     * SESSION_BLOCKED
     */
    SESSION_BLOCKED((short) 4),

    /**
     * NEGOTIATION_IN_PROGRESS
     */
    NEGOTIATION_IN_PROGRESS((short) 5),

    /**
     * ESTABLISH_IN_PROGRESS
     */
    ESTABLISH_IN_PROGRESS((short) 6),

    /**
     * KEEPALIVE_INTERVAL_LAPSED
     */
    KEEPALIVE_INTERVAL_LAPSED((short) 10),

    /**
     * INVALID_SESSIONID
     */
    INVALID_SESSIONID((short) 11),

    /**
     * INVALID_SESSIONVERID
     */
    INVALID_SESSIONVERID((short) 12),

    /**
     * INVALID_TIMESTAMP
     */
    INVALID_TIMESTAMP((short) 13),

    /**
     * INVALID_NEXTSEQNO
     */
    INVALID_NEXTSEQNO((short) 14),

    /**
     * UNRECOGNIZED_MESSAGE
     */
    UNRECOGNIZED_MESSAGE((short) 15),

    /**
     * INVALID_SOFH
     */
    INVALID_SOFH((short) 16),

    /**
     * DECODING_ERROR
     */
    DECODING_ERROR((short) 17),

    /**
     * TERMINATE_NOT_ALLOWED
     */
    TERMINATE_NOT_ALLOWED((short) 20),

    /**
     * TERMINATE_IN_PROGRESS
     */
    TERMINATE_IN_PROGRESS((short) 21),

    /**
     * PROTOCOL_VERSION_NOT_SUPPORTED
     */
    PROTOCOL_VERSION_NOT_SUPPORTED((short) 23),

    /**
     * BACKUP_TAKEOVER_IN_PROGRESS
     */
    BACKUP_TAKEOVER_IN_PROGRESS((short) 30);

    private static final TerminationCode[] BY_WIRE = new TerminationCode[256];

    static {
        for (TerminationCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TerminationCode(short wire) {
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
    public static TerminationCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
