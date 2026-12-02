package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * ‘Y’/’N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsFinal {

    /**
     * Final
     */
    YES('Y'),

    /**
     * Not Final
     */
    NO('N');

    private static final IsFinal[] BY_WIRE = new IsFinal[256];

    static {
        for (IsFinal value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsFinal(char wire) {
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
    public static IsFinal get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
