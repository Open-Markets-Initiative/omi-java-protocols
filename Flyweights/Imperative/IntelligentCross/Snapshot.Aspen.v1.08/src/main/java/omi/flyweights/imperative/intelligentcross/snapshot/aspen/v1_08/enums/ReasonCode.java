package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.enums;

/**
 * Reject Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReasonCode {

    /**
     * Invalid User/Password
     */
    INVALID_USER_PASSWORD('A'),

    /**
     * Invalid Sequence
     */
    INVALID_SEQUENCE('B'),

    /**
     * Invalid Market Day/Feed Id
     */
    INVALID_MARKET_DAY_FEED_ID('S');

    private static final ReasonCode[] BY_WIRE = new ReasonCode[256];

    static {
        for (ReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReasonCode(char wire) {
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
    public static ReasonCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
