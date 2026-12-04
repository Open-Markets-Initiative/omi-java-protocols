package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums;

/**
 * Indicates the Closing Price calculation rule
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ClosingPriceRule {

    /**
     * Ltp Last Traded Price
     */
    LTP_LAST_TRADED_PRICE(1),

    /**
     * Vwap Volume Weighted Average Price Not Provided For Derivatives
     */
    VWAP_VOLUME_WEIGHTED_AVERAGE_PRICE_NOT_PROVIDED_FOR_DERIVATIVES(2);

    private static final ClosingPriceRule[] VALUES = values();

    private final int wire;

    ClosingPriceRule(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ClosingPriceRule get(int wire) {
        for (ClosingPriceRule value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
