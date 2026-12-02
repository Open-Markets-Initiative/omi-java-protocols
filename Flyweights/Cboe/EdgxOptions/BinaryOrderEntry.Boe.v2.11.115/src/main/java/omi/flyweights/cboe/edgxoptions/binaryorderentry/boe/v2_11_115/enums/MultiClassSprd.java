package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the MultiClassSprd values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MultiClassSprd {

    /**
     * (Default) No
     */
    DEFAULT_NO('N'),

    /**
     * Yes
     */
    YES('Y');

    private static final MultiClassSprd[] BY_WIRE = new MultiClassSprd[256];

    static {
        for (MultiClassSprd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MultiClassSprd(char wire) {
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
    public static MultiClassSprd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
