package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * A code to expand price limit range for Base Issue D: descending U: Up X: N/A.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceLimitRangeExpansionForBaseIssueTypeCode {

    /**
     * Descending
     */
    DESCENDING('D', "Descending"),

    /**
     * Up
     */
    UP('U', "Up"),

    /**
     * N/A
     */
    NOT_APPLICABLE('X', "N/A");

    private final char wire;

    private final String description;

    PriceLimitRangeExpansionForBaseIssueTypeCode(char wire, String description) {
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
    public static Optional<PriceLimitRangeExpansionForBaseIssueTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DESCENDING);
            case 'U' -> Optional.of(UP);
            case 'X' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
