package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Identifies whether or not a Short Sale Restriction is in effect for a security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSaleRestrictionIndicator {

    /**
     * Short Sale Restriction Not In Effect
     */
    SHORT_SALE_RESTRICTION_NOT_IN_EFFECT(' '),

    /**
     * Short Sale Restriction Activated
     */
    SHORT_SALE_RESTRICTION_ACTIVATED('A'),

    /**
     * Short Sale Restriction Continued
     */
    SHORT_SALE_RESTRICTION_CONTINUED('C'),

    /**
     * Short Sale Restriction Deactivated
     */
    SHORT_SALE_RESTRICTION_DEACTIVATED('D'),

    /**
     * Short Sale Restriction In Effect
     */
    SHORT_SALE_RESTRICTION_IN_EFFECT('E');

    private static final ShortSaleRestrictionIndicator[] BY_WIRE = new ShortSaleRestrictionIndicator[256];

    static {
        for (ShortSaleRestrictionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSaleRestrictionIndicator(char wire) {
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
    public static ShortSaleRestrictionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
