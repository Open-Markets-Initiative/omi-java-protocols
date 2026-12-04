package omi.jse.itac.basicnativetradingrecovery.ntgi.v4_05.enums;

import java.util.Optional;

/**
 * The type of the Cross Order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CrossType {

    /**
     * Internal Cross
     */
    INTERNAL_CROSS((short) 5, "Internal Cross"),

    /**
     * Internal Cross Price Adjustable
     */
    INTERNAL_CROSS_PRICE_ADJUSTABLE((short) 50, "Internal Cross Price Adjustable");

    private final short wire;

    private final String description;

    CrossType(short wire, String description) {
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
    public static Optional<CrossType> fromWire(short wire) {
        return switch (wire) {
            case 5 -> Optional.of(INTERNAL_CROSS);
            case 50 -> Optional.of(INTERNAL_CROSS_PRICE_ADJUSTABLE);
            default -> Optional.empty();
        };
    }
}
