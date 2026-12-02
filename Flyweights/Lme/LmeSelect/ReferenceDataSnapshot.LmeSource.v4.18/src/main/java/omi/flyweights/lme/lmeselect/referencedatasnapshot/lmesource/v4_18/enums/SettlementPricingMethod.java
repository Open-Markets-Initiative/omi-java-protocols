package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums;

/**
 * Settlement Pricing Method.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementPricingMethod {

    /**
     * Daily
     */
    DAILY('D'),

    /**
     * Monthly Average
     */
    MONTHLY_AVERAGE('M');

    private static final SettlementPricingMethod[] BY_WIRE = new SettlementPricingMethod[256];

    static {
        for (SettlementPricingMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlementPricingMethod(char wire) {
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
    public static SettlementPricingMethod get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
