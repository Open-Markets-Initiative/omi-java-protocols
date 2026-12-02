package omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.enums;

/**
 * Login Reject Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectReasonCode {

    /**
     * Invalid username/password
     */
    INVALID_USERNAME_OR_PASSWORD('A'),

    /**
     * Invalid session
     */
    INVALID_SESSION('S');

    private static final RejectReasonCode[] BY_WIRE = new RejectReasonCode[256];

    static {
        for (RejectReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectReasonCode(char wire) {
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
    public static RejectReasonCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
