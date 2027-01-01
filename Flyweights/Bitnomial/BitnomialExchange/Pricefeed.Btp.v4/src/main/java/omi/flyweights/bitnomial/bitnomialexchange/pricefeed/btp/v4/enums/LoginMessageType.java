package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

/**
 * Login message type, the character every Login message opens with
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginMessageType {

    /**
     * Login request. The Bitnomial trading system requires a Connection to be provisioned in order to login; ConnectionIDs are provided as a hex-encoded byte string that must be converted into a single uint64, and AuthTokens as hex-encoded byte strings
     */
    LOGIN_REQUEST('L'),

    /**
     * Logout request
     */
    LOGOUT_REQUEST('K'),

    /**
     * Login/out reply: the login or logout is acknowledged
     */
    LOGIN_LOGOUT_ACK('A'),

    /**
     * Login/out reply: the login or logout is rejected
     */
    LOGIN_LOGOUT_REJECT('R');

    private static final LoginMessageType[] BY_WIRE = new LoginMessageType[256];

    static {
        for (LoginMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LoginMessageType(char wire) {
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
    public static LoginMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
