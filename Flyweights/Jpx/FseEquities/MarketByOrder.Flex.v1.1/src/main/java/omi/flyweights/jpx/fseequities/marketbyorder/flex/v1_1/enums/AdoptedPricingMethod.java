package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_1.enums;

/**
 * Indicates the pricing method in place when the execution occurred
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AdoptedPricingMethod {

    /**
     * Itayose Method
     */
    ITAYOSE_METHOD((short) 1),

    /**
     * Quote Displayed
     */
    QUOTE_DISPLAYED((short) 2);

    private static final AdoptedPricingMethod[] BY_WIRE = new AdoptedPricingMethod[256];

    static {
        for (AdoptedPricingMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AdoptedPricingMethod(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AdoptedPricingMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
