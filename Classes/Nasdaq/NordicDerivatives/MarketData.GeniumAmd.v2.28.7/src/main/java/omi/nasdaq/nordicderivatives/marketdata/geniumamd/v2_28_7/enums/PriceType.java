package omi.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums;

import java.util.Optional;

/**
 * Type of price published. Valid values: “S” = Settlement Price “I” = Indicative “M” = Margin Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE('S', "Settlement Price"),

    /**
     * Indicative
     */
    INDICATIVE('I', "Indicative"),

    /**
     * Margin Price
     */
    MARGIN_PRICE('M', "Margin Price");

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
            case 'S' -> Optional.of(SETTLEMENT_PRICE);
            case 'I' -> Optional.of(INDICATIVE);
            case 'M' -> Optional.of(MARGIN_PRICE);
            default -> Optional.empty();
        };
    }
}
