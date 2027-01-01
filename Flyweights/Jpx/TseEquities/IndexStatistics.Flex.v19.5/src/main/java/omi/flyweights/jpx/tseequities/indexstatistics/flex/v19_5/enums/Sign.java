package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums;

/**
 * Indicates the sign of Day-on-day comparison.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Sign {

    /**
     * Set on a value, and on a Day-on-day comparison that rose.
     */
    POSITIVE('+'),

    /**
     * Set on a Day-on-day comparison that fell.
     */
    NEGATIVE('-'),

    /**
     * When the numerical part is all-space, the sign will be space.
     */
    NO_SIGN(' ');

    private static final Sign[] BY_WIRE = new Sign[256];

    static {
        for (Sign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Sign(char wire) {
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
    public static Sign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
