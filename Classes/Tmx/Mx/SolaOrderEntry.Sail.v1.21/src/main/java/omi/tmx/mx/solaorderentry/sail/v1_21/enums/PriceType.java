package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Committed
     */
    COMMITTED('C', "Committed"),

    /**
     * Limit Price Set In Message
     */
    LIMIT_PRICE_SET_IN_MESSAGE('L', "Limit Price Set In Message"),

    /**
     * At Opening Price
     */
    AT_OPENING_PRICE('O', "At Opening Price"),

    /**
     * At Best Opposite Price Top Order
     */
    AT_BEST_OPPOSITE_PRICE_TOP_ORDER('M', "At Best Opposite Price Top Order");

    private final char wire;

    private final String description;

    PriceType(char wire, String description) {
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
    public static Optional<PriceType> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(COMMITTED);
            case 'L' -> Optional.of(LIMIT_PRICE_SET_IN_MESSAGE);
            case 'O' -> Optional.of(AT_OPENING_PRICE);
            case 'M' -> Optional.of(AT_BEST_OPPOSITE_PRICE_TOP_ORDER);
            default -> Optional.empty();
        };
    }
}
