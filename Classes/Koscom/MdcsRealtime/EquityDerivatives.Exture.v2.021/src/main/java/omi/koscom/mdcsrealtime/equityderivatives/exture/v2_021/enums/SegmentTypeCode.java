package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * KOSDAQ Market Segment type code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SegmentTypeCode {

    /**
     * Kosdaq Global
     */
    KOSDAQ_GLOBAL('1', "Kosdaq Global"),

    /**
     * General
     */
    GENERAL('2', "General");

    private final char wire;

    private final String description;

    SegmentTypeCode(char wire, String description) {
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
    public static Optional<SegmentTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(KOSDAQ_GLOBAL);
            case '2' -> Optional.of(GENERAL);
            default -> Optional.empty();
        };
    }
}
