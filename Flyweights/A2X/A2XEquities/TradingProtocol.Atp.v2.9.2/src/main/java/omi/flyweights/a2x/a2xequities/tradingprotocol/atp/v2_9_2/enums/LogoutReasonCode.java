package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums;

/**
 * Reason code for logout
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LogoutReasonCode {

    /**
     * User requested
     */
    USER_REQUESTED((short) 0),

    /**
     * Admin (market operations)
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
     * Inactivity timeout
     */
    INACTIVITY_TIMEOUT((short) 4),

    /**
     * Protocol error
     */
    PROTOCOL_ERROR((short) 5),

    /**
     * Sequence number error
     */
    SEQUENCE_NUMBER_ERROR((short) 6);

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
