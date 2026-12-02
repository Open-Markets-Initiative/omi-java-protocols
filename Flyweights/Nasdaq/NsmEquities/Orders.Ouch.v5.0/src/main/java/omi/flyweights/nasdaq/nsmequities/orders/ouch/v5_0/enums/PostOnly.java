package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * PostOnly
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PostOnly {

    /**
     * Post Only (Mid-point Post Only not available on BX)
     */
    POST_ONLY('P'),

    /**
     * No (default)
     */
    NO('N');

    private static final PostOnly[] BY_WIRE = new PostOnly[256];

    static {
        for (PostOnly value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PostOnly(char wire) {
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
    public static PostOnly get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
