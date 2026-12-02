package omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums;

/**
 * Retail Pricing Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetailPricingIndicator {

    /**
     * No Retail Interest
     */
    NO_RETAIL_INTEREST((short) 0),

    /**
     * Retail Interest on the Bid side
     */
    RETAIL_INTEREST_ON_THE_BID_SIDE((short) 1),

    /**
     * Retail Interest on the Ask side
     */
    RETAIL_INTEREST_ON_THE_ASK_SIDE((short) 2),

    /**
     * Combination of Retail Interest on Bid and Ask side
     */
    COMBINATION_OF_RETAIL_INTEREST_ON_BID_AND_ASK_SIDE((short) 3);

    private static final RetailPricingIndicator[] BY_WIRE = new RetailPricingIndicator[256];

    static {
        for (RetailPricingIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetailPricingIndicator(short wire) {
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
    public static RetailPricingIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
