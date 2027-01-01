package omi.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums;

import java.util.Optional;

/**
 * Additional order attributes
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Market
     */
    MARKET((short) 1, "Market"),

    /**
     * Limit
     */
    LIMIT((short) 2, "Limit"),

    /**
     * Market to Limit – M2L
     */
    MARKET_TO_LIMIT((short) 3, "Market to Limit \u2013 M2L");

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
            case 1 -> Optional.of(MARKET);
            case 2 -> Optional.of(LIMIT);
            case 3 -> Optional.of(MARKET_TO_LIMIT);
            default -> Optional.empty();
        };
    }
}
