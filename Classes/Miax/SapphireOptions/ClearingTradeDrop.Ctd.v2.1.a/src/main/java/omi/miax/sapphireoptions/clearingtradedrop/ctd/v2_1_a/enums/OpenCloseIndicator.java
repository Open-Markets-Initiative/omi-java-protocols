package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Option leg: Open/Close Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenCloseIndicator {

    /**
     * Opening Position
     */
    OPENING_POSITION('O', "Opening Position"),

    /**
     * Closing Position
     */
    CLOSING_POSITION('C', "Closing Position"),

    /**
     * Stock leg: ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' ', "Stock leg: \u2018 \u2018 (space) = N/A (Not Applicable)");

    private final char wire;

    private final String description;

    OpenCloseIndicator(char wire, String description) {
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
    public static Optional<OpenCloseIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPENING_POSITION);
            case 'C' -> Optional.of(CLOSING_POSITION);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
