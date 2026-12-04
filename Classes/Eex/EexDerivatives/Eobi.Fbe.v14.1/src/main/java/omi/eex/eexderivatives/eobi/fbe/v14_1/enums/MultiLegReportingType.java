package omi.eex.eexderivatives.eobi.fbe.v14_1.enums;

import java.util.Optional;

/**
 * Defines the MultiLegReportingType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MultiLegReportingType {

    /**
     * Single Security
     */
    SINGLE_SECURITY((short) 1, "Single Security"),

    /**
     * Individual Leg Of A Multi Leg Security
     */
    INDIVIDUAL_LEG_OF_A_MULTI_LEG_SECURITY((short) 2, "Individual Leg Of A Multi Leg Security"),

    /**
     * Multi Leg Security
     */
    MULTI_LEG_SECURITY((short) 3, "Multi Leg Security"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    MultiLegReportingType(short wire, String description) {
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
    public static Optional<MultiLegReportingType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SINGLE_SECURITY);
            case 2 -> Optional.of(INDIVIDUAL_LEG_OF_A_MULTI_LEG_SECURITY);
            case 3 -> Optional.of(MULTI_LEG_SECURITY);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
