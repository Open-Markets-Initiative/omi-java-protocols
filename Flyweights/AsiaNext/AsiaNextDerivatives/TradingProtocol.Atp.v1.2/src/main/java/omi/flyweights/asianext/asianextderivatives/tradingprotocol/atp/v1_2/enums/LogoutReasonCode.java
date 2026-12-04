package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

/**
 * Reason code for logout
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LogoutReasonCode {

    /**
     * User Requested
     */
    USER_REQUESTED((short) 0),

    /**
     * Admin (Market Operations)
     */
    ADMIN((short) 1),

    /**
     * Disconnect
     */
    DISCONNECT((short) 2),

    /**
     * End Of Day
     */
    END_OF_DAY((short) 3),

    /**
     * Inactivity Timeout
     */
    INACTIVITY_TIMEOUT((short) 4),

    /**
     * Protocol Error
     */
    PROTOCOL_ERROR((short) 5),

    /**
     * Sequence Number Error
     */
    SEQUENCE_NUMBER_ERROR((short) 6),

    /**
     * Maintenance
     */
    MAINTENANCE((short) 8);

    private static final LogoutReasonCode[] BY_WIRE = new LogoutReasonCode[256];

    static {
        for (LogoutReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LogoutReasonCode(short wire) {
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
    public static LogoutReasonCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
