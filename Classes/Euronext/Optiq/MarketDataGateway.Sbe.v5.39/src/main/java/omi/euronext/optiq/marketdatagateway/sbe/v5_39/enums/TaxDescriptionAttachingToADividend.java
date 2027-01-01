package omi.euronext.optiq.marketdatagateway.sbe.v5_39.enums;

import java.util.Optional;

/**
 * taxDescriptionAttachingToADividend
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TaxDescriptionAttachingToADividend {

    /**
     * Deduced_at_Source
     */
    DEDUCED_AT_SOURCE('D', "Deduced_at_Source"),

    /**
     * taxDescriptionAttachingToADividend
     */
    NO_VALUE('0', "taxDescriptionAttachingToADividend");

    private final char wire;

    private final String description;

    TaxDescriptionAttachingToADividend(char wire, String description) {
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
    public static Optional<TaxDescriptionAttachingToADividend> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DEDUCED_AT_SOURCE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
