package omi.bmv.bmvmarketdata.product26.intra.v1_1.enums;

import java.util.Optional;

/**
 * Type of Price sent. See Catalogue of types of price on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Reference
     */
    REFERENCE('R', "Reference"),

    /**
     * Closing Price
     */
    CLOSING_PRICE('C', "Closing Price"),

    /**
     * INAV (for ITCH INDEX only)
     */
    INAV('I', "INAV (for ITCH INDEX only)"),

    /**
     * Volume Weighted Average Price
     */
    VOLUME_WEIGHTED_AVERAGE_PRICE('V', "Volume Weighted Average Price");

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
            case 'R' -> Optional.of(REFERENCE);
            case 'C' -> Optional.of(CLOSING_PRICE);
            case 'I' -> Optional.of(INAV);
            case 'V' -> Optional.of(VOLUME_WEIGHTED_AVERAGE_PRICE);
            default -> Optional.empty();
        };
    }
}
