package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.enums;

/**
 * Accepted, or the reason for the rejection.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginResponseStatus {

    /**
     * Login Accepted
     */
    LOGIN_ACCEPTED('A'),

    /**
     * Not Authorized Invalid Usernamepassword
     */
    NOT_AUTHORIZED_INVALID_USERNAMEPASSWORD('N'),

    /**
     * Session Is Disabled
     */
    SESSION_IS_DISABLED('D'),

    /**
     * Session In Use
     */
    SESSION_IN_USE('B'),

    /**
     * Invalid Session
     */
    INVALID_SESSION('S'),

    /**
     * Sequence Ahead In Login Message
     */
    SEQUENCE_AHEAD_IN_LOGIN_MESSAGE('Q'),

    /**
     * Invalid Unit Given In Login Message
     */
    INVALID_UNIT_GIVEN_IN_LOGIN_MESSAGE('I'),

    /**
     * Invalid Return Bit Field In Login Message
     */
    INVALID_RETURN_BIT_FIELD_IN_LOGIN_MESSAGE('F'),

    /**
     * Invalid Login Request Message Structure
     */
    INVALID_LOGIN_REQUEST_MESSAGE_STRUCTURE('M');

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
