package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Identifies exposed or covered side of this order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CoveredOrUncovered {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0, "Not Applicable"),

    /**
     * Exposed
     */
    EXPOSED((short) 1, "Exposed"),

    /**
     * Covered
     */
    COVERED((short) 2, "Covered");

    private final short wire;

    private final String description;

    CoveredOrUncovered(short wire, String description) {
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
    public static Optional<CoveredOrUncovered> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(EXPOSED);
            case 2 -> Optional.of(COVERED);
            default -> Optional.empty();
        };
    }
}
