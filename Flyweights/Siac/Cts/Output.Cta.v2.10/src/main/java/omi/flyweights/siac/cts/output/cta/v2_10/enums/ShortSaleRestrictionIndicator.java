package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Identifies whether or not a Short Sale Restriction is in effect for a security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSaleRestrictionIndicator {

    /**
     * Not In Effect
     */
    NOT_IN_EFFECT(' '),

    /**
     * Activated
     */
    ACTIVATED('A'),

    /**
     * Continued
     */
    CONTINUED('C'),

    /**
     * Deactivated
     */
    DEACTIVATED('D'),

    /**
     * Restriction In Effect
     */
    RESTRICTION_IN_EFFECT('E');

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
