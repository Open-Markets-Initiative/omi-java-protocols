package omi.euronext.optiq.marketdatagateway.sbe.v4_10.enums;

import java.util.Optional;

/**
 * referencePriceOriginInTradingInterruption
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReferencePriceOriginInTradingInterruption {

    /**
     * Internal
     */
    INTERNAL((short) 1, "Internal"),

    /**
     * External
     */
    EXTERNAL((short) 2, "External"),

    /**
     * External_BBO
     */
    EXTERNAL_BBO((short) 3, "External_BBO"),

    /**
     * Opening_Call_Price
     */
    OPENING_CALL_PRICE((short) 4, "Opening_Call_Price"),

    /**
     * Mid_BBO_or_Fair_Value
     */
    MID_BB_OOR_FAIR_VALUE((short) 5, "Mid_BBO_or_Fair_Value"),

    /**
     * Fair_Value
     */
    FAIR_VALUE((short) 6, "Fair_Value"),

    /**
     * Future_Market_Price
     */
    FUTURE_MARKET_PRICE((short) 7, "Future_Market_Price"),

    /**
     * referencePriceOriginInTradingInterruption
     */
    NO_VALUE((short) 255, "referencePriceOriginInTradingInterruption");

    private final short wire;

    private final String description;

    ReferencePriceOriginInTradingInterruption(short wire, String description) {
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
    public static Optional<ReferencePriceOriginInTradingInterruption> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(INTERNAL);
            case 2 -> Optional.of(EXTERNAL);
            case 3 -> Optional.of(EXTERNAL_BBO);
            case 4 -> Optional.of(OPENING_CALL_PRICE);
            case 5 -> Optional.of(MID_BB_OOR_FAIR_VALUE);
            case 6 -> Optional.of(FAIR_VALUE);
            case 7 -> Optional.of(FUTURE_MARKET_PRICE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
