package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * A direction of a price limit to expand, if it expands by several stages. X: N/A F: Forward B: Backward T: Two-way.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DirectionOfPriceLimitExpansionTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('X', "N/A"),

    /**
     * Forward
     */
    FORWARD('F', "Forward"),

    /**
     * Backward
     */
    BACKWARD('B', "Backward"),

    /**
     * Two Way
     */
    TWO_WAY('T', "Two Way");

    private final char wire;

    private final String description;

    DirectionOfPriceLimitExpansionTypeCode(char wire, String description) {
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
    public static Optional<DirectionOfPriceLimitExpansionTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'X' -> Optional.of(NOT_APPLICABLE);
            case 'F' -> Optional.of(FORWARD);
            case 'B' -> Optional.of(BACKWARD);
            case 'T' -> Optional.of(TWO_WAY);
            default -> Optional.empty();
        };
    }
}
