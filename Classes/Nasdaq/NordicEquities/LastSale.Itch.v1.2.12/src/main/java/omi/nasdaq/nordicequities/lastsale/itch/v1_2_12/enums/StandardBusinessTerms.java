package omi.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

import java.util.Optional;

/**
 * Whether the trade is on standard business terms
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StandardBusinessTerms {

    /**
     * Yes Standard Business Terms
     */
    YES_STANDARD_BUSINESS_TERMS('Y', "Yes Standard Business Terms"),

    /**
     * No Non Standard Business Terms
     */
    NO_NON_STANDARD_BUSINESS_TERMS('N', "No Non Standard Business Terms");

    private final char wire;

    private final String description;

    StandardBusinessTerms(char wire, String description) {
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
    public static Optional<StandardBusinessTerms> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(YES_STANDARD_BUSINESS_TERMS);
            case 'N' -> Optional.of(NO_NON_STANDARD_BUSINESS_TERMS);
            default -> Optional.empty();
        };
    }
}
