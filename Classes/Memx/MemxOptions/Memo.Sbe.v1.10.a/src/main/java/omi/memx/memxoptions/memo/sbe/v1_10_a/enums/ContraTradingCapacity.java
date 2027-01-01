package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * TradingCapacity of the contra order. This field is provided for MEMX exchange executions. This field will not be provided for executions on remote exchanges.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraTradingCapacity {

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
     * ContraTradingCapacity
     */
    NO_VALUE((short) 255, "ContraTradingCapacity");

    private final short wire;

    private final String description;

    ContraTradingCapacity(short wire, String description) {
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
    public static Optional<ContraTradingCapacity> fromWire(short wire) {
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
