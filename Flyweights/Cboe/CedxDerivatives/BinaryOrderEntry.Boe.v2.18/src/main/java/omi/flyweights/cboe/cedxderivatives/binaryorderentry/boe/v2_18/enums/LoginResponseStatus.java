package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_18.enums;

/**
 * Accepted, or the reason for the rejection. A = Login Accepted N = Not authorized (invalid user- name/password) D = Session is disabled B = Session in use S = Invalid session Q = Sequence ahead in Login message I = Invalid unit given in Login message F = Invalid return bitfield in login message M = Invalid Login Request message structure
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginResponseStatus {

    /**
     * Login Accepted
     */
    LOGIN_ACCEPTED('A'),

    /**
     * Not authorized (invalid user- name/password)
     */
    NOT_AUTHORIZED('N'),

    /**
     * Session is disabled
     */
    SESSION_IS_DISABLED('D'),

    /**
     * Session in use
     */
    SESSION_IN_USE('B'),

    /**
     * Invalid session
     */
    INVALID_SESSION('S'),

    /**
     * Sequence ahead in Login message
     */
    SEQUENCE_AHEAD_IN_LOGIN_MESSAGE('Q'),

    /**
     * Invalid unit given in Login message
     */
    INVALID_UNIT_GIVEN_IN_LOGIN_MESSAGE('I'),

    /**
     * Invalid return bitfield in login message
     */
    INVALID_RETURN_BITFIELD_IN_LOGIN_MESSAGE('F'),

    /**
     * Invalid Login Request message structure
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
