package omi.flyweights.cboe.neoequities.spinserver.pitch.v1_0_14.enums;

/**
 * Accepted or reason for reject.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Accepted Login Accepted
     */
    ACCEPTED_LOGIN_ACCEPTED('A'),

    /**
     * Not Authorized Invalid Username Password
     */
    NOT_AUTHORIZED_INVALID_USERNAME_PASSWORD('N'),

    /**
     * Session In Use
     */
    SESSION_IN_USE('B'),

    /**
     * Out Of Range
     */
    OUT_OF_RANGE('O'),

    /**
     * Invalid Session Spin Already In Progress
     */
    INVALID_SESSION_SPIN_ALREADY_IN_PROGRESS('S');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
