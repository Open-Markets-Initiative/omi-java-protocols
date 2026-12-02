package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums;

/**
 * negotiationRejectCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NegotiationRejectCode {

    /**
     * UNSPECIFIED
     */
    UNSPECIFIED((short) 0),

    /**
     * CREDENTIALS
     */
    CREDENTIALS((short) 1),

    /**
     * FLOWTYPE_NOT_SUPPORTED
     */
    FLOWTYPE_NOT_SUPPORTED((short) 2),

    /**
     * ALREADY_NEGOTIATED
     */
    ALREADY_NEGOTIATED((short) 3),

    /**
     * SESSION_BLOCKED
     */
    SESSION_BLOCKED((short) 4),

    /**
     * INVALID_SESSIONID
     */
    INVALID_SESSIONID((short) 5),

    /**
     * INVALID_SESSIONVERID
     */
    INVALID_SESSIONVERID((short) 6),

    /**
     * INVALID_TIMESTAMP
     */
    INVALID_TIMESTAMP((short) 7),

    /**
     * INVALID_FIRM
     */
    INVALID_FIRM((short) 8),

    /**
     * NEGOTIATE_NOT_ALLOWED
     */
    NEGOTIATE_NOT_ALLOWED((short) 20),

    /**
     * DUPLICATE_SESSION_CONNECTION
     */
    DUPLICATE_SESSION_CONNECTION((short) 21),

    /**
     * AUTHENTICATION_IN_PROGRESS
     */
    AUTHENTICATION_IN_PROGRESS((short) 22),

    /**
     * PROTOCOL_VERSION_NOT_SUPPORTED
     */
    PROTOCOL_VERSION_NOT_SUPPORTED((short) 23);

    private static final NegotiationRejectCode[] BY_WIRE = new NegotiationRejectCode[256];

    static {
        for (NegotiationRejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NegotiationRejectCode(short wire) {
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
    public static NegotiationRejectCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
