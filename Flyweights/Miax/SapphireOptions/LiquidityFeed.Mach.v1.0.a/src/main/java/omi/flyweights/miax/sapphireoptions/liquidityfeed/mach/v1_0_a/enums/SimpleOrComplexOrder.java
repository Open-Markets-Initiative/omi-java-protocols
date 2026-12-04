package omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.enums;

/**
 * Simple or Complex Order indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleOrComplexOrder {

    /**
     * Simple Order
     */
    SIMPLE_ORDER('F'),

    /**
     * Complex Order
     */
    COMPLEX_ORDER('R');

    private static final SimpleOrComplexOrder[] BY_WIRE = new SimpleOrComplexOrder[256];

    static {
        for (SimpleOrComplexOrder value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SimpleOrComplexOrder(char wire) {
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
    public static SimpleOrComplexOrder get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
