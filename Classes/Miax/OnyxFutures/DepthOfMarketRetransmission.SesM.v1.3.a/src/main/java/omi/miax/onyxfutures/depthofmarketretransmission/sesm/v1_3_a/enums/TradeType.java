package omi.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

import java.util.Optional;

/**
 * Defines the TradeType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Outright Trade Between Two Simple Orders
     */
    OUTRIGHT_TRADE_BETWEEN_TWO_SIMPLE_ORDERS('O', "Outright Trade Between Two Simple Orders"),

    /**
     * Strategy Match Net Level Trade
     */
    STRATEGY_MATCH_NET_LEVEL_TRADE('S', "Strategy Match Net Level Trade"),

    /**
     * Strategy Match Component Leg Trade
     */
    STRATEGY_MATCH_COMPONENT_LEG_TRADE('M', "Strategy Match Component Leg Trade"),

    /**
     * Complex Legging Derived Net Level Trade
     */
    COMPLEX_LEGGING_DERIVED_NET_LEVEL_TRADE('C', "Complex Legging Derived Net Level Trade"),

    /**
     * Complex Legging Derived Component Leg Trade
     */
    COMPLEX_LEGGING_DERIVED_COMPONENT_LEG_TRADE('L', "Complex Legging Derived Component Leg Trade"),

    /**
     * Adjusted Late Manual Trade
     */
    ADJUSTED_LATE_MANUAL_TRADE('A', "Adjusted Late Manual Trade");

    private final char wire;

    private final String description;

    TradeType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<TradeType> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OUTRIGHT_TRADE_BETWEEN_TWO_SIMPLE_ORDERS);
            case 'S' -> Optional.of(STRATEGY_MATCH_NET_LEVEL_TRADE);
            case 'M' -> Optional.of(STRATEGY_MATCH_COMPONENT_LEG_TRADE);
            case 'C' -> Optional.of(COMPLEX_LEGGING_DERIVED_NET_LEVEL_TRADE);
            case 'L' -> Optional.of(COMPLEX_LEGGING_DERIVED_COMPONENT_LEG_TRADE);
            case 'A' -> Optional.of(ADJUSTED_LATE_MANUAL_TRADE);
            default -> Optional.empty();
        };
    }
}
