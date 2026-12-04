package omi.athex.athexderivatives.relaxed.ids.v5_2.enums;

import java.util.Optional;

/**
 * Whether the market for the instrument is liquid
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteLiquidity {

    /**
     * Liquid market for instrument
     */
    LIQUID_MARKET('1', "Liquid market for instrument"),

    /**
     * Illiquid market for instrument
     */
    ILLIQUID_MARKET('2', "Illiquid market for instrument");

    private final char wire;

    private final String description;

    QuoteLiquidity(char wire, String description) {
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
    public static Optional<QuoteLiquidity> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(LIQUID_MARKET);
            case '2' -> Optional.of(ILLIQUID_MARKET);
            default -> Optional.empty();
        };
    }
}
