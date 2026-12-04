package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Controls inclusion or exclusion of IOC and GTX orders in activity-based calculations and cancellations
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IocAttribution {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 0, "Not applicable"),

    /**
     * Include IOC and GTX orders in activity-based calculations and cancellations
     */
    INCLUDE_IOC((short) 1, "Include IOC and GTX orders in activity-based calculations and cancellations"),

    /**
     * Exclude IOC and GTX orders from activity-based calculations and cancellations
     */
    EXCLUDE_IOC((short) 2, "Exclude IOC and GTX orders from activity-based calculations and cancellations");

    private final short wire;

    private final String description;

    IocAttribution(short wire, String description) {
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
    public static Optional<IocAttribution> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(INCLUDE_IOC);
            case 2 -> Optional.of(EXCLUDE_IOC);
            default -> Optional.empty();
        };
    }
}
