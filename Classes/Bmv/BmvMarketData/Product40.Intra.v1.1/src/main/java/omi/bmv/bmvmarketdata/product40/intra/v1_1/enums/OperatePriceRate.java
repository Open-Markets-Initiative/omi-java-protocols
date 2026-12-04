package omi.bmv.bmvmarketdata.product40.intra.v1_1.enums;

import java.util.Optional;

/**
 * T - Rate P - Price " " - Default
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OperatePriceRate {

    /**
     * Rate
     */
    RATE('T', "Rate"),

    /**
     * Price
     */
    PRICE('P', "Price"),

    /**
     * Default
     */
    DEFAULT(' ', "Default");

    private final char wire;

    private final String description;

    OperatePriceRate(char wire, String description) {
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
    public static Optional<OperatePriceRate> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(RATE);
            case 'P' -> Optional.of(PRICE);
            case ' ' -> Optional.of(DEFAULT);
            default -> Optional.empty();
        };
    }
}
