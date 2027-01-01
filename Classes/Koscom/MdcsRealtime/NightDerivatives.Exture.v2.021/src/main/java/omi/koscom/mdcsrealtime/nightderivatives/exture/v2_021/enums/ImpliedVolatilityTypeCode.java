package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Yesterday's final data 2: Today's temporary data 3: Today's final data.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ImpliedVolatilityTypeCode {

    /**
     * Yesterdays Final Data
     */
    YESTERDAYS_FINAL_DATA('1', "Yesterdays Final Data"),

    /**
     * Todays Temporary Data
     */
    TODAYS_TEMPORARY_DATA('2', "Todays Temporary Data"),

    /**
     * Todays Final Data
     */
    TODAYS_FINAL_DATA('3', "Todays Final Data");

    private final char wire;

    private final String description;

    ImpliedVolatilityTypeCode(char wire, String description) {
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
    public static Optional<ImpliedVolatilityTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(YESTERDAYS_FINAL_DATA);
            case '2' -> Optional.of(TODAYS_TEMPORARY_DATA);
            case '3' -> Optional.of(TODAYS_FINAL_DATA);
            default -> Optional.empty();
        };
    }
}
