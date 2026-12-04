package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.enums;

/**
 * Login Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' '),

    /**
     * Invalid trading session requested for the Matching Engine
     */
    INVALID_TRADING_SESSION_REQUESTED('S'),

    /**
     * Invalid start sequence number requested for the Matching Engine
     */
    INVALID_START_SEQUENCE_NUMBER_REQUESTED('N'),

    /**
     * No active trading session exists for the Matching Engine, Matching Engine unavailable
     */
    NO_ACTIVE_TRADING_SESSION_EXISTS('U'),

    /**
     * Invalid Username/Computer ID combination
     */
    REJECTED('X'),

    /**
     * Incompatible Session protocol version
     */
    INCOMPATIBLE_SESSION_PROTOCOL_VERSION('I'),

    /**
     * Incompatible Application protocol version
     */
    INCOMPATIBLE_APPLICATION_PROTOCOL_VERSION('A'),

    /**
     * Invalid Number of Matching Engines specified in Login Request
     */
    INVALID_NUMBER_OF_MATCHING_ENGINES_SPECIFIED_IN_LOGIN_REQUEST('C'),

    /**
     * Request rejected because client already logged in
     */
    REQUEST_REJECTED_BECAUSE_CLIENT_ALREADY_LOGGED_IN('L');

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
