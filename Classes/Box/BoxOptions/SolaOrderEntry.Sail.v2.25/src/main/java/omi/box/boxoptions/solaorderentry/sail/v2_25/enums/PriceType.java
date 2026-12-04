package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * For regular order: L: Limit (price set in message) O: At Opening price W: At any price (Market Order)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Limit Price Set In Message
     */
    LIMIT_PRICE_SET_IN_MESSAGE('L', "Limit Price Set In Message"),

    /**
     * At Opening Price
     */
    AT_OPENING_PRICE('O', "At Opening Price"),

    /**
     * At Any Price Market Order
     */
    AT_ANY_PRICE_MARKET_ORDER('W', "At Any Price Market Order");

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
            case 'L' -> Optional.of(LIMIT_PRICE_SET_IN_MESSAGE);
            case 'O' -> Optional.of(AT_OPENING_PRICE);
            case 'W' -> Optional.of(AT_ANY_PRICE_MARKET_ORDER);
            default -> Optional.empty();
        };
    }
}
