package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums;

/**
 * The code for the rejection type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginRejectCode {

    /**
     * Malformed Token
     */
    MALFORMED_TOKEN('T'),

    /**
     * Token type unsupported (by this server)
     */
    TOKEN_TYPE_UNSUPPORTED('U'),

    /**
     * Token Type invalid (on any server)
     */
    TOKEN_TYPE_INVALID('V'),

    /**
     * Authorization failed
     */
    AUTHORIZATION_FAILED('A');

    private static final LoginRejectCode[] BY_WIRE = new LoginRejectCode[256];

    static {
        for (LoginRejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LoginRejectCode(char wire) {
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
    public static LoginRejectCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
