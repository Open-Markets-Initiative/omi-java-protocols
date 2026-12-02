package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * Indicates if flexible strikes can be created for the option market. ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FlexAllowed {

    /**
     * Flexible strikes can be created for the option market
     */
    YES('Y'),

    /**
     * Flexible strikes cannot be created for the option market
     */
    NO('N');

    private static final FlexAllowed[] BY_WIRE = new FlexAllowed[256];

    static {
        for (FlexAllowed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FlexAllowed(char wire) {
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
    public static FlexAllowed get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
