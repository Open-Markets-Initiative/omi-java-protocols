package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums;

/**
 * Indicate if the contract is tradable. ‘Y’ or ‘N’.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsTradable {

    /**
     * Indicates The Contract Is Tradable
     */
    YES('Y'),

    /**
     * Indicates The Contract Is Not Tradable
     */
    NO('N');

    private static final IsTradable[] BY_WIRE = new IsTradable[256];

    static {
        for (IsTradable value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsTradable(char wire) {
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
    public static IsTradable get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
