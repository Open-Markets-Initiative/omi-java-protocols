package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Indicates the order type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Limit order type
     */
    LIMIT((short) 1, "Limit order type"),

    /**
     * Market order type
     */
    MARKET((short) 2, "Market order type"),

    /**
     * Market to limit order type
     */
    MARKET_TO_LIMIT((short) 3, "Market to limit order type"),

    /**
     * Iceberg order type
     */
    ICEBERG((short) 4, "Iceberg order type"),

    /**
     * Stop limit order type
     */
    STOP_LIMIT((short) 5, "Stop limit order type"),

    /**
     * Stop loss order type
     */
    STOP_LOSS((short) 6, "Stop loss order type");

    private final short wire;

    private final String description;

    OrderType(short wire, String description) {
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
    public static Optional<OrderType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LIMIT);
            case 2 -> Optional.of(MARKET);
            case 3 -> Optional.of(MARKET_TO_LIMIT);
            case 4 -> Optional.of(ICEBERG);
            case 5 -> Optional.of(STOP_LIMIT);
            case 6 -> Optional.of(STOP_LOSS);
            default -> Optional.empty();
        };
    }
}
