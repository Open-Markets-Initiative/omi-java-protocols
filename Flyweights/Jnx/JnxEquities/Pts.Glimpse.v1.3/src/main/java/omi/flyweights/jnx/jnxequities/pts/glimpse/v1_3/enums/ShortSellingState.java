package omi.flyweights.jnx.jnxequities.pts.glimpse.v1_3.enums;

/**
 * Current short selling price restriction state; values: 0 = No price restriction, 1 = Price restriction in effect.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSellingState {

    /**
     * No price restriction
     */
    NO_PRICE_RESTRICTION('0'),

    /**
     * Price restriction in effect
     */
    PRICE_RESTRICTION_IN_EFFECT('1');

    private static final ShortSellingState[] BY_WIRE = new ShortSellingState[256];

    static {
        for (ShortSellingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSellingState(char wire) {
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
    public static ShortSellingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
