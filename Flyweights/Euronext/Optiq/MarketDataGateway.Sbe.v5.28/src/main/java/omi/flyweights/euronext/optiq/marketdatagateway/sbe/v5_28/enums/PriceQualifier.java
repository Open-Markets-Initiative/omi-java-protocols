package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums;

/**
 * priceQualifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceQualifier {

    /**
     * Last_Adjusted_Closing_Price
     */
    LAST_ADJUSTED_CLOSING_PRICE((short) 1),

    /**
     * Last_Traded_Price
     */
    LAST_TRADED_PRICE((short) 2),

    /**
     * Volume_Weighted_Average_Price
     */
    VOLUME_WEIGHTED_AVERAGE_PRICE((short) 3),

    /**
     * Closing_Uncrossing_Price
     */
    CLOSING_UNCROSSING_PRICE((short) 4),

    /**
     * Valuation_Price
     */
    VALUATION_PRICE((short) 5),

    /**
     * Average_of_BBO
     */
    AVERAGE_OF_BBO((short) 6),

    /**
     * Average_of_Best_Bid
     */
    AVERAGE_OF_BEST_BID((short) 7),

    /**
     * Updated_by_Market_Operations
     */
    UPDATED_BY_MARKET_OPERATIONS((short) 8),

    /**
     * Closing_Price_of_Reference_Market
     */
    CLOSING_PRICE_OF_REFERENCE_MARKET((short) 9),

    /**
     * priceQualifier
     */
    NO_VALUE((short) 255);

    private static final PriceQualifier[] BY_WIRE = new PriceQualifier[256];

    static {
        for (PriceQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceQualifier(short wire) {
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
    public static PriceQualifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
