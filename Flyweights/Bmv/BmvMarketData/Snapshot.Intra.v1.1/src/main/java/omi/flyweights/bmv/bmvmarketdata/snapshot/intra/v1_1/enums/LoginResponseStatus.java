package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

/**
 * Login status (Document label: Status)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginResponseStatus {

    /**
     * Accepted Session
     */
    ACCEPTED_SESSION('A'),

    /**
     * Invalid Market Data Group
     */
    INVALID_MARKET_DATA_GROUP('B'),

    /**
     * Login On Another Channel
     */
    LOGIN_ON_ANOTHER_CHANNEL('C'),

    /**
     * Unavailable Service
     */
    UNAVAILABLE_SERVICE('D');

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
