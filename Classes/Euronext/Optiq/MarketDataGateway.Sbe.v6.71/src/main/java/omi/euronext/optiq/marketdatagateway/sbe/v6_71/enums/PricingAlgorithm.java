package omi.euronext.optiq.marketdatagateway.sbe.v6_71.enums;

import java.util.Optional;

/**
 * pricingAlgorithm
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PricingAlgorithm {

    /**
     * Standard
     */
    STANDARD((short) 0, "Standard"),

    /**
     * Total_Return_Future
     */
    TOTAL_RETURN_FUTURE((short) 1, "Total_Return_Future"),

    /**
     * Market_On_Close
     */
    MARKET_ON_CLOSE((short) 2, "Market_On_Close"),

    /**
     * Standard_with_Negative_Prices
     */
    STANDARD_WITH_NEGATIVE_PRICES((short) 3, "Standard_with_Negative_Prices"),

    /**
     * Trading_At_Settlement
     */
    TRADING_AT_SETTLEMENT((short) 4, "Trading_At_Settlement");

    private final short wire;

    private final String description;

    PricingAlgorithm(short wire, String description) {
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
    public static Optional<PricingAlgorithm> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(STANDARD);
            case 1 -> Optional.of(TOTAL_RETURN_FUTURE);
            case 2 -> Optional.of(MARKET_ON_CLOSE);
            case 3 -> Optional.of(STANDARD_WITH_NEGATIVE_PRICES);
            case 4 -> Optional.of(TRADING_AT_SETTLEMENT);
            default -> Optional.empty();
        };
    }
}
