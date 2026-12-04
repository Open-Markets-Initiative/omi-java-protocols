package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

import java.util.Optional;

/**
 * Threshold level that was breached.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ThresholdBreachLevel {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0, "Not Applicable"),

    /**
     * Greater Than 100 Percent
     */
    GREATER_THAN_100_PERCENT((short) 4, "Greater Than 100 Percent");

    private final short wire;

    private final String description;

    ThresholdBreachLevel(short wire, String description) {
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
    public static Optional<ThresholdBreachLevel> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 4 -> Optional.of(GREATER_THAN_100_PERCENT);
            default -> Optional.empty();
        };
    }
}
