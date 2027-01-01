package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Market Capitalization Type Code KOSPI(0: N/A, 1: Large, 2: Medium, 3: Small) KOSDAQ(0: N/A, 1: Large, 2: Medium, 3: Small).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCapitalizationTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A"),

    /**
     * Large
     */
    LARGE('1', "Large"),

    /**
     * Medium
     */
    MEDIUM('2', "Medium"),

    /**
     * Small
     */
    SMALL('3', "Small");

    private final char wire;

    private final String description;

    MarketCapitalizationTypeCode(char wire, String description) {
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
    public static Optional<MarketCapitalizationTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(LARGE);
            case '2' -> Optional.of(MEDIUM);
            case '3' -> Optional.of(SMALL);
            default -> Optional.empty();
        };
    }
}
