package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

/**
 * Roll convention of the derivative
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RollConvention {

    /**
     * Stdx
     */
    STDX('S'),

    /**
     * Immx
     */
    IMMX('I');

    private static final RollConvention[] BY_WIRE = new RollConvention[256];

    static {
        for (RollConvention value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RollConvention(char wire) {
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
    public static RollConvention get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
