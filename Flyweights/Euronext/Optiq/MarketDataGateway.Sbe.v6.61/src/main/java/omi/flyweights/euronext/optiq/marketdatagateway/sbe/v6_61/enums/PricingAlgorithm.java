package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.enums;

/**
 * pricingAlgorithm
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PricingAlgorithm {

    /**
     * Standard
     */
    STANDARD((short) 0),

    /**
     * Total_Return_Future
     */
    TOTAL_RETURN_FUTURE((short) 1),

    /**
     * Market_On_Close
     */
    MARKET_ON_CLOSE((short) 2),

    /**
     * Standard_with_Negative_Prices
     */
    STANDARD_WITH_NEGATIVE_PRICES((short) 3),

    /**
     * Trading_At_Settlement
     */
    TRADING_AT_SETTLEMENT((short) 4);

    private static final PricingAlgorithm[] BY_WIRE = new PricingAlgorithm[256];

    static {
        for (PricingAlgorithm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PricingAlgorithm(short wire) {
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
    public static PricingAlgorithm get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
