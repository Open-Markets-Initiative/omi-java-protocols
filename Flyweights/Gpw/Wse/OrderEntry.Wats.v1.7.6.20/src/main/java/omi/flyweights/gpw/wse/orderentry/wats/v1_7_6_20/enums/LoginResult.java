package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Login response status code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LoginResult {

    /**
     * Successful login
     */
    OK((short) 1),

    /**
     * User not found
     */
    NOT_FOUND((short) 2),

    /**
     * Authorization failure
     */
    INVALID_TOKEN((short) 3),

    /**
     * Already logged in
     */
    ALREADY_LOGGED_IN((short) 4),

    /**
     * Account locked
     */
    ACCOUNT_LOCKED((short) 5),

    /**
     * Login is currently unavailable due to reasons such as service unavailability
     */
    LOGIN_NOT_ALLOWED((short) 6),

    /**
     * The login parameters, such as the connection ID, are invalid
     */
    INVALID_LOGIN_PARAMETERS((short) 7),

    /**
     * The login attempt failed due to exceeding the anti-flooding threshold
     */
    THROTTLING_TEMPORARY_LOCK((short) 8),

    /**
     * Other errors
     */
    OTHER((short) 9);

    private static final LoginResult[] BY_WIRE = new LoginResult[256];

    static {
        for (LoginResult value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LoginResult(short wire) {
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
    public static LoginResult get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
