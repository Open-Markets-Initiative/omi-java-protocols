package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: N/A 1: Designation Alert 2: Designation 3: Extension of Designation(Delay in lifting).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortTermOverheatIssueTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A"),

    /**
     * Designation Alert
     */
    DESIGNATION_ALERT('1', "Designation Alert"),

    /**
     * Designation
     */
    DESIGNATION('2', "Designation"),

    /**
     * Extension of Designation(Delay in lifting)
     */
    EXTENSION_OF_DESIGNATION('3', "Extension of Designation(Delay in lifting)");

    private final char wire;

    private final String description;

    ShortTermOverheatIssueTypeCode(char wire, String description) {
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
    public static Optional<ShortTermOverheatIssueTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(DESIGNATION_ALERT);
            case '2' -> Optional.of(DESIGNATION);
            case '3' -> Optional.of(EXTENSION_OF_DESIGNATION);
            default -> Optional.empty();
        };
    }
}
