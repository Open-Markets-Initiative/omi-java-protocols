package omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.enums;

/**
 * Accepted or reason for reject. A = Login accepted, N = Not authorized (invalid username/password), B = Session in use, S = Invalid session.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginResponseStatus {

    /**
     * Login Accepted
     */
    LOGIN_ACCEPTED('A'),

    /**
     * Not Authorized Invalid Username Password
     */
    NOT_AUTHORIZED_INVALID_USERNAME_PASSWORD('N'),

    /**
     * Session In Use
     */
    SESSION_IN_USE('B'),

    /**
     * Invalid Session
     */
    INVALID_SESSION('S');

    private static final LoginResponseStatus[] BY_WIRE = new LoginResponseStatus[256];

    static {
        for (LoginResponseStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LoginResponseStatus(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LoginResponseStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
