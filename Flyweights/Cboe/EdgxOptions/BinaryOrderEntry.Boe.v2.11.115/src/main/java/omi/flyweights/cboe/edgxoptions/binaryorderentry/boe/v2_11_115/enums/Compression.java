package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the Compression values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Compression {

    /**
     * (Default) No
     */
    DEFAULT_NO('N'),

    /**
     * Yes When CrossType (549) = 4, this field should not be specified.
     */
    YES('Y');

    private static final Compression[] BY_WIRE = new Compression[256];

    static {
        for (Compression value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Compression(char wire) {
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
    public static Compression get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
