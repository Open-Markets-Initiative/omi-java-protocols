package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Pertains to this side.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityIndicator {

    /**
     * Maker
     */
    MAKER('M', "Maker"),

    /**
     * Taker
     */
    TAKER('T', "Taker"),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) = N/A (Not Applicable)");

    private final char wire;

    private final String description;

    LiquidityIndicator(char wire, String description) {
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
    public static Optional<LiquidityIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'M' -> Optional.of(MAKER);
            case 'T' -> Optional.of(TAKER);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
