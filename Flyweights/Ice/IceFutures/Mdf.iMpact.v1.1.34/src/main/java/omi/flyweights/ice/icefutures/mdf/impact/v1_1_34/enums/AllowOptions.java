package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * Indicate if the market supports option markets, ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllowOptions {

    /**
     * Supports Option Markets
     */
    YES('Y'),

    /**
     * Does Not Support Option Markets
     */
    NO('N');

    private static final AllowOptions[] BY_WIRE = new AllowOptions[256];

    static {
        for (AllowOptions value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllowOptions(char wire) {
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
    public static AllowOptions get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
