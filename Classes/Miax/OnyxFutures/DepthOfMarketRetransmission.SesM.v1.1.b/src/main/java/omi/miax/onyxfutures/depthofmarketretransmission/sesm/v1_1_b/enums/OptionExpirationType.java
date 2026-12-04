package omi.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.enums;

import java.util.Optional;

/**
 * Defines the OptionExpirationType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionExpirationType {

    /**
     * American Style Options
     */
    AMERICAN_STYLE_OPTIONS('A', "American Style Options"),

    /**
     * European Style Options
     */
    EUROPEAN_STYLE_OPTIONS('E', "European Style Options"),

    /**
     * Na When Instrument Type Not Equal To O
     */
    NA_WHEN_INSTRUMENT_TYPE_NOT_EQUAL_TO_O('N', "Na When Instrument Type Not Equal To O");

    private final char wire;

    private final String description;

    OptionExpirationType(char wire, String description) {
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
    public static Optional<OptionExpirationType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AMERICAN_STYLE_OPTIONS);
            case 'E' -> Optional.of(EUROPEAN_STYLE_OPTIONS);
            case 'N' -> Optional.of(NA_WHEN_INSTRUMENT_TYPE_NOT_EQUAL_TO_O);
            default -> Optional.empty();
        };
    }
}
