package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * MB_Type Code 1:Offering Regional Bond 2:Regional Development Bond 3:City Railroad Bond 4:Other MB 5:Others
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MbTypeCode {

    /**
     * Offering Regional Bond
     */
    OFFERING_REGIONAL_BOND('1', "Offering Regional Bond"),

    /**
     * Regional Development Bond
     */
    REGIONAL_DEVELOPMENT_BOND('2', "Regional Development Bond"),

    /**
     * City Railroad Bond
     */
    CITY_RAILROAD_BOND('3', "City Railroad Bond"),

    /**
     * Other Mb
     */
    OTHER_MB('4', "Other Mb"),

    /**
     * Others
     */
    OTHERS('5', "Others"),

    /**
     * Mb Type Code null sentinel
     */
    NO_VALUE(' ', "Mb Type Code null sentinel");

    private final char wire;

    private final String description;

    MbTypeCode(char wire, String description) {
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
    public static Optional<MbTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(OFFERING_REGIONAL_BOND);
            case '2' -> Optional.of(REGIONAL_DEVELOPMENT_BOND);
            case '3' -> Optional.of(CITY_RAILROAD_BOND);
            case '4' -> Optional.of(OTHER_MB);
            case '5' -> Optional.of(OTHERS);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
