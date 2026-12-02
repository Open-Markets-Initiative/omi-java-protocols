package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * Status.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginStatus {

    /**
     * Always "Y". An invalid user id or password is signalled by the exchange closing the socket after 5 seconds without sending a login response
     */
    LOGIN_ACCEPTED('Y');

    private static final LoginStatus[] BY_WIRE = new LoginStatus[256];

    static {
        for (LoginStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LoginStatus(char wire) {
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
    public static LoginStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
