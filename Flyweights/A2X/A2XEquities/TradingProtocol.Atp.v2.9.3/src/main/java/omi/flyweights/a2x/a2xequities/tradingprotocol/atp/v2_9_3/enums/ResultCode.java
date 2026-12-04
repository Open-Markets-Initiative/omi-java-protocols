package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_3.enums;

/**
 * Login result code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResultCode {

    /**
     * Successful login
     */
    SUCCESSFUL_LOGIN((short) 0),

    /**
     * Already logged in
     */
    ALREADY_LOGGED_IN((short) 1),

    /**
     * Sequence number error
     */
    SEQUENCE_NUMBER_ERROR((short) 2),

    /**
     * Unsupported protocol
     */
    UNSUPPORTED_PROTOCOL((short) 3),

    /**
     * Failed authentication (incorrect password)
     */
    FAILED_AUTHENTICATION((short) 4),

    /**
     * Unknown Source Network
     */
    UNKNOWN_SOURCE_NETWORK((short) 5);

    private static final ResultCode[] BY_WIRE = new ResultCode[256];

    static {
        for (ResultCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ResultCode(short wire) {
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
    public static ResultCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
