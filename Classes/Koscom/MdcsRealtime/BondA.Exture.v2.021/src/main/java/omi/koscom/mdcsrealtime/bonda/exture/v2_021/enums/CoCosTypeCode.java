package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: Not applicable 1: Conversion 2: Write-off
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CoCosTypeCode {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0', "Not Applicable"),

    /**
     * Conversion
     */
    CONVERSION('1', "Conversion"),

    /**
     * Write Off
     */
    WRITE_OFF('2', "Write Off");

    private final char wire;

    private final String description;

    CoCosTypeCode(char wire, String description) {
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
    public static Optional<CoCosTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(CONVERSION);
            case '2' -> Optional.of(WRITE_OFF);
            default -> Optional.empty();
        };
    }
}
