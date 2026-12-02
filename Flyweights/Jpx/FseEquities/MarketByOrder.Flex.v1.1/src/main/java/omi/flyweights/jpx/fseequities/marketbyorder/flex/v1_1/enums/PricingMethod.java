package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_1.enums;

/**
 * Indicates method of pricing or status of quote display after the tag is delivered
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PricingMethod {

    /**
     * Itayose Method
     */
    ITAYOSE_METHOD((short) 1),

    /**
     * Zaraba Method
     */
    ZARABA_METHOD((short) 2),

    /**
     * Sell Special Quote Displayed
     */
    SELL_SPECIAL_QUOTE_DISPLAYED((short) 3),

    /**
     * Buy Special Quote Displayed
     */
    BUY_SPECIAL_QUOTE_DISPLAYED((short) 4),

    /**
     * Sell Sequential Trade Quote Displayed
     */
    SELL_SEQUENTIAL_TRADE_QUOTE_DISPLAYED((short) 5),

    /**
     * Buy Sequential Trade Quote Displayed
     */
    BUY_SEQUENTIAL_TRADE_QUOTE_DISPLAYED((short) 6),

    /**
     * Other Than The Above
     */
    OTHER_THAN_THE_ABOVE((short) 0);

    private static final PricingMethod[] BY_WIRE = new PricingMethod[256];

    static {
        for (PricingMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PricingMethod(short wire) {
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
    public static PricingMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
