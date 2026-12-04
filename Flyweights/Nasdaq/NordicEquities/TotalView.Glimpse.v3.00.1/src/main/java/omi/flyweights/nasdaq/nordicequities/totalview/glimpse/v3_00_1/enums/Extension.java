package omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.enums;

/**
 * Whether the cross has been extended
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Extension {

    /**
     * Cross Extension
     */
    CROSS_EXTENSION('E');

    private static final Extension[] BY_WIRE = new Extension[256];

    static {
        for (Extension value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Extension(char wire) {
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
    public static Extension get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
