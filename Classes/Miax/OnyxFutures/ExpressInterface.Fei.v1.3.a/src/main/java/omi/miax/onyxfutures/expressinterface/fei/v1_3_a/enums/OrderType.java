package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Order Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderType {

    /**
     * Limit Order
     */
    LIMIT_ORDER('1', "Limit Order"),

    /**
     * Stop Limit Order
     */
    STOP_LIMIT_ORDER('2', "Stop Limit Order"),

    /**
     * Market Order
     */
    MARKET_ORDER('3', "Market Order"),

    /**
     * Stop Market Order
     */
    STOP_MARKET_ORDER('4', "Stop Market Order"),

    /**
     * Market Order With Protection
     */
    MARKET_ORDER_WITH_PROTECTION('5', "Market Order With Protection"),

    /**
     * Market Limit Order
     */
    MARKET_LIMIT_ORDER('6', "Market Limit Order"),

    /**
     * Stop Market Order With Protection
     */
    STOP_MARKET_ORDER_WITH_PROTECTION('7', "Stop Market Order With Protection");

    private final char wire;

    private final String description;

    OrderType(char wire, String description) {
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
    public static Optional<OrderType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(LIMIT_ORDER);
            case '2' -> Optional.of(STOP_LIMIT_ORDER);
            case '3' -> Optional.of(MARKET_ORDER);
            case '4' -> Optional.of(STOP_MARKET_ORDER);
            case '5' -> Optional.of(MARKET_ORDER_WITH_PROTECTION);
            case '6' -> Optional.of(MARKET_LIMIT_ORDER);
            case '7' -> Optional.of(STOP_MARKET_ORDER_WITH_PROTECTION);
            default -> Optional.empty();
        };
    }
}
