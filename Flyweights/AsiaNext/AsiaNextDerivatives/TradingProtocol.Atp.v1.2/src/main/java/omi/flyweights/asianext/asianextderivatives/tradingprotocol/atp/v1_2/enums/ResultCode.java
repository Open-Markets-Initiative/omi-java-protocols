package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

/**
 * Set to 0 for successful login
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResultCode {

    /**
     * Successful Login
     */
    SUCCESSFUL_LOGIN((short) 0),

    /**
     * Already Logged In
     */
    ALREADY_LOGGED_IN((short) 1),

    /**
     * Sequence Number Error
     */
    SEQUENCE_NUMBER_ERROR((short) 2),

    /**
     * Unsupported Protocol
     */
    UNSUPPORTED_PROTOCOL((short) 3),

    /**
     * Failed Authentication (incorrect password)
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
