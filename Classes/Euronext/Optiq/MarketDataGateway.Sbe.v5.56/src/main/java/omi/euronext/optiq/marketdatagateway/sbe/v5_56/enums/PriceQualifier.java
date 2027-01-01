package omi.euronext.optiq.marketdatagateway.sbe.v5_56.enums;

import java.util.Optional;

/**
 * priceQualifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceQualifier {

    /**
     * Last_Adjusted_Closing_Price
     */
    LAST_ADJUSTED_CLOSING_PRICE((short) 1, "Last_Adjusted_Closing_Price"),

    /**
     * Last_Traded_Price
     */
    LAST_TRADED_PRICE((short) 2, "Last_Traded_Price"),

    /**
     * Volume_Weighted_Average_Price
     */
    VOLUME_WEIGHTED_AVERAGE_PRICE((short) 3, "Volume_Weighted_Average_Price"),

    /**
     * Closing_Uncrossing_Price
     */
    CLOSING_UNCROSSING_PRICE((short) 4, "Closing_Uncrossing_Price"),

    /**
     * Valuation_Price
     */
    VALUATION_PRICE((short) 5, "Valuation_Price"),

    /**
     * Average_of_BBO
     */
    AVERAGE_OF_BBO((short) 6, "Average_of_BBO"),

    /**
     * Average_of_Best_Bid
     */
    AVERAGE_OF_BEST_BID((short) 7, "Average_of_Best_Bid"),

    /**
     * Updated_by_Market_Operations
     */
    UPDATED_BY_MARKET_OPERATIONS((short) 8, "Updated_by_Market_Operations"),

    /**
     * Closing_Price_of_Reference_Market
     */
    CLOSING_PRICE_OF_REFERENCE_MARKET((short) 9, "Closing_Price_of_Reference_Market"),

    /**
     * priceQualifier
     */
    NO_VALUE((short) 255, "priceQualifier");

    private final short wire;

    private final String description;

    PriceQualifier(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<PriceQualifier> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LAST_ADJUSTED_CLOSING_PRICE);
            case 2 -> Optional.of(LAST_TRADED_PRICE);
            case 3 -> Optional.of(VOLUME_WEIGHTED_AVERAGE_PRICE);
            case 4 -> Optional.of(CLOSING_UNCROSSING_PRICE);
            case 5 -> Optional.of(VALUATION_PRICE);
            case 6 -> Optional.of(AVERAGE_OF_BBO);
            case 7 -> Optional.of(AVERAGE_OF_BEST_BID);
            case 8 -> Optional.of(UPDATED_BY_MARKET_OPERATIONS);
            case 9 -> Optional.of(CLOSING_PRICE_OF_REFERENCE_MARKET);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
