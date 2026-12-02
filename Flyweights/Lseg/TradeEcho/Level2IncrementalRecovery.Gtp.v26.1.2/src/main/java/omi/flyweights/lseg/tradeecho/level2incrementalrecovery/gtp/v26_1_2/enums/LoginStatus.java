package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums;

/**
 * Status of the login request.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginStatus {

    /**
     * Login Accepted
     */
    LOGIN_ACCEPTED('A'),

    /**
     * Comp Id Inactive Or Suspended
     */
    COMP_ID_INACTIVE_OR_SUSPENDED('a'),

    /**
     * Login Limit Reached
     */
    LOGIN_LIMIT_REACHED('b'),

    /**
     * Service Unavailable
     */
    SERVICE_UNAVAILABLE('c'),

    /**
     * Maximum Connections Limit Reached
     */
    MAXIMUM_CONNECTIONS_LIMIT_REACHED('d'),

    /**
     * Failed Other
     */
    FAILED_OTHER('e'),

    /**
     * Invalid Comp Id Or Ip Address
     */
    INVALID_COMP_ID_OR_IP_ADDRESS('f');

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
