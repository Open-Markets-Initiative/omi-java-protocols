package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Indicates single-leg, multi-leg, or individual leg execution
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultilegReportingType {

    /**
     * Single-leg security
     */
    SINGLE_LEG_SECURITY((short) 1, "Single-leg security"),

    /**
     * Individual leg of a multi-leg security
     */
    INDIVIDUAL_LEG_OF_MULTI_LEG_SECURITY((short) 2, "Individual leg of a multi-leg security"),

    /**
     * Multi-leg security
     */
    MULTI_LEG_SECURITY((short) 3, "Multi-leg security");

    private final short wire;

    private final String description;

    MultilegReportingType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<MultilegReportingType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SINGLE_LEG_SECURITY);
            case 2 -> Optional.of(INDIVIDUAL_LEG_OF_MULTI_LEG_SECURITY);
            case 3 -> Optional.of(MULTI_LEG_SECURITY);
            default -> Optional.empty();
        };
    }
}
