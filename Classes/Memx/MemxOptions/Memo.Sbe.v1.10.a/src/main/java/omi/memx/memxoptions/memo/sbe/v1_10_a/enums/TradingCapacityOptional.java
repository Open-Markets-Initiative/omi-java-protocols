package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Trading Capacity of allocation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCapacityOptional {

    /**
     * Customer
     */
    CUSTOMER((short) 1, "Customer"),

    /**
     * ProfessionalCustomer
     */
    PROFESSIONAL_CUSTOMER((short) 2, "ProfessionalCustomer"),

    /**
     * BrokerDealer
     */
    BROKER_DEALER((short) 3, "BrokerDealer"),

    /**
     * BrokerDealerCustomer
     */
    BROKER_DEALER_CUSTOMER((short) 4, "BrokerDealerCustomer"),

    /**
     * Firm
     */
    FIRM((short) 5, "Firm"),

    /**
     * MarketMaker
     */
    MARKET_MAKER((short) 6, "MarketMaker"),

    /**
     * AwayMarketMaker
     */
    AWAY_MARKET_MAKER((short) 7, "AwayMarketMaker"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * TradingCapacity
     */
    NO_VALUE((short) 255, "TradingCapacity");

    private final short wire;

    private final String description;

    TradingCapacityOptional(short wire, String description) {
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
    public static Optional<TradingCapacityOptional> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CUSTOMER);
            case 2 -> Optional.of(PROFESSIONAL_CUSTOMER);
            case 3 -> Optional.of(BROKER_DEALER);
            case 4 -> Optional.of(BROKER_DEALER_CUSTOMER);
            case 5 -> Optional.of(FIRM);
            case 6 -> Optional.of(MARKET_MAKER);
            case 7 -> Optional.of(AWAY_MARKET_MAKER);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
