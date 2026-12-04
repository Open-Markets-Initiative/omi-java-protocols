package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Clearing member's clearing identifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingMemberClearingIdentifier {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 33, "Not Applicable"),

    /**
     * Legal Entity Identifier
     */
    LEI((short) 78, "Legal Entity Identifier"),

    /**
     * Custom clearing identifier
     */
    CUSTOM((short) 68, "Custom clearing identifier");

    private final short wire;

    private final String description;

    ClearingMemberClearingIdentifier(short wire, String description) {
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
    public static Optional<ClearingMemberClearingIdentifier> fromWire(short wire) {
        return switch (wire) {
            case 33 -> Optional.of(NOT_APPLICABLE);
            case 78 -> Optional.of(LEI);
            case 68 -> Optional.of(CUSTOM);
            default -> Optional.empty();
        };
    }
}
