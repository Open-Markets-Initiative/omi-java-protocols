package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.enums;

/**
 * Category of the reference price. The specification names this field Category; it is qualified here because the Reference FX Rate message gives a Category of its own carrying a different set of values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferencePriceCategory {

    /**
     * Instrument
     */
    INSTRUMENT('I'),

    /**
     * Product
     */
    PRODUCT('P');

    private static final ReferencePriceCategory[] BY_WIRE = new ReferencePriceCategory[256];

    static {
        for (ReferencePriceCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReferencePriceCategory(char wire) {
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
    public static ReferencePriceCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
