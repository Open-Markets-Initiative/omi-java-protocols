package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums;

/**
 * The reason the login was rejected.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectCode {

    /**
     * Not Authorized
     */
    NOT_AUTHORIZED('A'),

    /**
     * Maximum Server Connections Reached
     */
    MAXIMUM_SERVER_CONNECTIONS_REACHED('M'),

    /**
     * Invalid Subscription
     */
    INVALID_SUBSCRIPTION('R'),

    /**
     * Invalid Sequence
     */
    INVALID_SEQUENCE('S'),

    /**
     * Timeout
     */
    TIMEOUT('T');

    private static final RejectCode[] BY_WIRE = new RejectCode[256];

    static {
        for (RejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectCode(char wire) {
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
    public static RejectCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
