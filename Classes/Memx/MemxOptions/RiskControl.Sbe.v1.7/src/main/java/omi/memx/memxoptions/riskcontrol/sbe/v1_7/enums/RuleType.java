package omi.memx.memxoptions.riskcontrol.sbe.v1_7.enums;

import java.util.Optional;

/**
 * RuleType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RuleType {

    /**
     * ContractVolume
     */
    CONTRACT_VOLUME((short) 1, "ContractVolume"),

    /**
     * NotionalExecuted
     */
    NOTIONAL_EXECUTED((short) 2, "NotionalExecuted"),

    /**
     * TotalTradesExecuted
     */
    TOTAL_TRADES_EXECUTED((short) 3, "TotalTradesExecuted"),

    /**
     * PercentExecuted
     */
    PERCENT_EXECUTED((short) 4, "PercentExecuted"),

    /**
     * NumberOfBreaches
     */
    NUMBER_OF_BREACHES((short) 5, "NumberOfBreaches"),

    /**
     * AllowISOOrders
     */
    ALLOW_ISO_ORDERS((short) 6, "AllowISOOrders"),

    /**
     * AllowOrdersInCrossedMarket
     */
    ALLOW_ORDERS_IN_CROSSED_MARKET((short) 7, "AllowOrdersInCrossedMarket"),

    /**
     * MaxNotional
     */
    MAX_NOTIONAL((short) 8, "MaxNotional"),

    /**
     * MaxContracts
     */
    MAX_CONTRACTS((short) 9, "MaxContracts"),

    /**
     * GrossNotional
     */
    GROSS_NOTIONAL((short) 10, "GrossNotional"),

    /**
     * MarketOrderGrossNotional
     */
    MARKET_ORDER_GROSS_NOTIONAL((short) 11, "MarketOrderGrossNotional"),

    /**
     * NetNotional
     */
    NET_NOTIONAL((short) 12, "NetNotional"),

    /**
     * MarketOrderNetNotional
     */
    MARKET_ORDER_NET_NOTIONAL((short) 13, "MarketOrderNetNotional"),

    /**
     * DuplicateOrder
     */
    DUPLICATE_ORDER((short) 14, "DuplicateOrder"),

    /**
     * OrderRate
     */
    ORDER_RATE((short) 15, "OrderRate"),

    /**
     * AllowMarketOrders
     */
    ALLOW_MARKET_ORDERS((short) 16, "AllowMarketOrders"),

    /**
     * RestrictedUnderlier
     */
    RESTRICTED_UNDERLIER((short) 17, "RestrictedUnderlier"),

    /**
     * TriggeredBreach
     */
    TRIGGERED_BREACH((short) 254, "TriggeredBreach");

    private final short wire;

    private final String description;

    RuleType(short wire, String description) {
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
    public static Optional<RuleType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CONTRACT_VOLUME);
            case 2 -> Optional.of(NOTIONAL_EXECUTED);
            case 3 -> Optional.of(TOTAL_TRADES_EXECUTED);
            case 4 -> Optional.of(PERCENT_EXECUTED);
            case 5 -> Optional.of(NUMBER_OF_BREACHES);
            case 6 -> Optional.of(ALLOW_ISO_ORDERS);
            case 7 -> Optional.of(ALLOW_ORDERS_IN_CROSSED_MARKET);
            case 8 -> Optional.of(MAX_NOTIONAL);
            case 9 -> Optional.of(MAX_CONTRACTS);
            case 10 -> Optional.of(GROSS_NOTIONAL);
            case 11 -> Optional.of(MARKET_ORDER_GROSS_NOTIONAL);
            case 12 -> Optional.of(NET_NOTIONAL);
            case 13 -> Optional.of(MARKET_ORDER_NET_NOTIONAL);
            case 14 -> Optional.of(DUPLICATE_ORDER);
            case 15 -> Optional.of(ORDER_RATE);
            case 16 -> Optional.of(ALLOW_MARKET_ORDERS);
            case 17 -> Optional.of(RESTRICTED_UNDERLIER);
            case 254 -> Optional.of(TRIGGERED_BREACH);
            default -> Optional.empty();
        };
    }
}
