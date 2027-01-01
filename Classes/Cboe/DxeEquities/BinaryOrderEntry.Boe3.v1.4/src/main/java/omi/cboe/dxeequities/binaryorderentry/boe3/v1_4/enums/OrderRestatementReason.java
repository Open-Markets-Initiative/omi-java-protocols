package omi.cboe.dxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * Reason for an Order Restated message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderRestatementReason {

    /**
     * A reserve/iceberg order has replenished its displayed quantity
     */
    RELOAD('L', "A reserve/iceberg order has replenished its displayed quantity"),

    /**
     * The order's liquidity status has changed
     */
    LIQUIDITY('Q', "The order's liquidity status has changed"),

    /**
     * The order's remainder was reduced to prevent a wash trade
     */
    WASH('W', "The order's remainder was reduced to prevent a wash trade");

    private final char wire;

    private final String description;

    OrderRestatementReason(char wire, String description) {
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
    public static Optional<OrderRestatementReason> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(RELOAD);
            case 'Q' -> Optional.of(LIQUIDITY);
            case 'W' -> Optional.of(WASH);
            default -> Optional.empty();
        };
    }
}
