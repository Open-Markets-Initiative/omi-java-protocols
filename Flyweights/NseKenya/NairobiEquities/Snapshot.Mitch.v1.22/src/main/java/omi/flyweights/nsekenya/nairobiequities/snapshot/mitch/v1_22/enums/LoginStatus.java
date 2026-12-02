package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Status of the login request. The document names this field Status.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginStatus {

    /**
     * Login Accepted
     */
    LOGIN_ACCEPTED('A'),

    /**
     * Comp Id Inactive Locked
     */
    COMP_ID_INACTIVE_LOCKED('a'),

    /**
     * Login Limit Reached
     */
    LOGIN_LIMIT_REACHED('b'),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE('c'),

    /**
     * Concurrent Limit Reached
     */
    CONCURRENT_LIMIT_REACHED('d'),

    /**
     * Failed Other
     */
    FAILED_OTHER('e');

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
