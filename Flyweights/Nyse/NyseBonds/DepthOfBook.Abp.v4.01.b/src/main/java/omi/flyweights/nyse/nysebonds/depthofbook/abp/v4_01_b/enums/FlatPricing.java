package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums;

/**
 * Whether flat pricing or interest pricing is in effect.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FlatPricing {

    /**
     * Flat Pricing Is In Effect
     */
    FLAT_PRICING_IS_IN_EFFECT('F');

    private static final FlatPricing[] BY_WIRE = new FlatPricing[256];

    static {
        for (FlatPricing value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FlatPricing(char wire) {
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
    public static FlatPricing get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
