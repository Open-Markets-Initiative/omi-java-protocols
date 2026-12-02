package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.enums;

/**
 * Current state of short sale restriction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSaleRestriction {

    /**
     * Short Sale Restriction Is In Effect
     */
    SHORT_SALE_RESTRICTION_IS_IN_EFFECT('Y'),

    /**
     * Short Sale Restriction Is Not In Effect
     */
    SHORT_SALE_RESTRICTION_IS_NOT_IN_EFFECT('N');

    private static final ShortSaleRestriction[] BY_WIRE = new ShortSaleRestriction[256];

    static {
        for (ShortSaleRestriction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSaleRestriction(char wire) {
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
    public static ShortSaleRestriction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
