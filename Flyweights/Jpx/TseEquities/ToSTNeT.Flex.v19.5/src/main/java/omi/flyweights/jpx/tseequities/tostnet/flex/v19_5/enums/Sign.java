package omi.flyweights.jpx.tseequities.tostnet.flex.v19_5.enums;

/**
 * Indicates Sign of Price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Sign {

    /**
     * Set on a trade price.
     */
    POSITIVE('+'),

    /**
     * A space is set for a trading halt and a release from trading halt.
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
