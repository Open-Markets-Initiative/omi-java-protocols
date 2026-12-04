package omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.enums;

/**
 * Status of the session.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionStatus {

    /**
     * Session Active
     */
    SESSION_ACTIVE((short) 0),

    /**
     * Session Password Changed
     */
    SESSION_PASSWORD_CHANGED((short) 1),

    /**
     * Session Password Due To Expire
     */
    SESSION_PASSWORD_DUE_TO_EXPIRE((short) 2),

    /**
     * New Session Password Does Not Comply With Policy
     */
    NEW_SESSION_PASSWORD_DOES_NOT_COMPLY_WITH_POLICY((short) 3),

    /**
     * Invalid Username Or Password
     */
    INVALID_USERNAME_OR_PASSWORD((short) 5),

    /**
     * Account Locked
     */
    ACCOUNT_LOCKED((short) 6),

    /**
     * Password Expired
     */
    PASSWORD_EXPIRED((short) 8),

    /**
     * Session Active Refresh Required
     */
    SESSION_ACTIVE_REFRESH_REQUIRED((short) 101),

    /**
     * Logon From Second Connection
     */
    LOGON_FROM_SECOND_CONNECTION((short) 102),

    /**
     * Heartbeat Timeout
     */
    HEARTBEAT_TIMEOUT((short) 103),

    /**
     * Already Connected
     */
    ALREADY_CONNECTED((short) 104),

    /**
     * Client Public Key Generation Issue
     */
    CLIENT_PUBLIC_KEY_GENERATION_ISSUE((short) 105);

    private static final SessionStatus[] BY_WIRE = new SessionStatus[256];

    static {
        for (SessionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionStatus(short wire) {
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
    public static SessionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
