package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * If true, indicates an undisclosed order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Undisclosed {

    /**
     * True
     */
    TRUE('Y'),

    /**
     * False
     */
    FALSE('N');

    private static final Undisclosed[] BY_WIRE = new Undisclosed[256];

    static {
        for (Undisclosed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Undisclosed(char wire) {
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
    public static Undisclosed get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
