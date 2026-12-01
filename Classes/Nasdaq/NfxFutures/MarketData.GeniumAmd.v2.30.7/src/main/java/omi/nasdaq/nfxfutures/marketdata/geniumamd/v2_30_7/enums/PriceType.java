package omi.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.enums;

import java.util.Optional;

/**
 * Type of price published. Valid values: “P” = Preliminary Settlement Price “F” = Final Settlement Price “I” = Index Price “U” = Underlying Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Preliminary Settlement Price
     */
    PRELIMINARY_SETTLEMENT_PRICE('P', "Preliminary Settlement Price"),

    /**
     * Final Settlement Price
     */
    FINAL_SETTLEMENT_PRICE('F', "Final Settlement Price"),

    /**
     * Index Price
     */
    INDEX_PRICE('I', "Index Price"),

    /**
     * Underlying Price
     */
    UNDERLYING_PRICE('U', "Underlying Price");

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
            case 'P' -> Optional.of(PRELIMINARY_SETTLEMENT_PRICE);
            case 'F' -> Optional.of(FINAL_SETTLEMENT_PRICE);
            case 'I' -> Optional.of(INDEX_PRICE);
            case 'U' -> Optional.of(UNDERLYING_PRICE);
            default -> Optional.empty();
        };
    }
}
