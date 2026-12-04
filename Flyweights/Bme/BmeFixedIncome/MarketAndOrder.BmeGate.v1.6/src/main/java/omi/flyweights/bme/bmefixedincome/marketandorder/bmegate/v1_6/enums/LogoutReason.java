package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Logout reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LogoutReason {

    /**
     * Termination After A Solicited Logout Request
     */
    TERMINATION_AFTER_A_SOLICITED_LOGOUT_REQUEST((short) 0),

    /**
     * End Of Session Termination In Recovery Server End Of Recovery Snapshot
     */
    END_OF_SESSION_TERMINATION_IN_RECOVERY_SERVER_END_OF_RECOVERY_SNAPSHOT((short) 1),

    /**
     * Timeout Connection Lost
     */
    TIMEOUT_CONNECTION_LOST((short) 2),

    /**
     * Lack Of Heartbeat
     */
    LACK_OF_HEARTBEAT((short) 3),

    /**
     * Invalid Username Or Password
     */
    INVALID_USERNAME_OR_PASSWORD((short) 16),

    /**
     * Invalid Expected Sequence Number
     */
    INVALID_EXPECTED_SEQUENCE_NUMBER((short) 17),

    /**
     * Invalid Protocol Version
     */
    INVALID_PROTOCOL_VERSION((short) 18),

    /**
     * New Connection From User
     */
    NEW_CONNECTION_FROM_USER((short) 19);

    private static final LogoutReason[] BY_WIRE = new LogoutReason[256];

    static {
        for (LogoutReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LogoutReason(short wire) {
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
    public static LogoutReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
