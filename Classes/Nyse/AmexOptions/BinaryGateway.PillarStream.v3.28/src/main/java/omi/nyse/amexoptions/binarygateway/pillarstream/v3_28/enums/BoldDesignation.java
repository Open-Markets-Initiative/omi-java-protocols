package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Session-level default BOLD designation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BoldDesignation {

    /**
     * Not applicable or do not change default
     */
    NOT_APPLICABLE((short) 0, "Not applicable or do not change default"),

    /**
     * BOLD expose order information only
     */
    EXPOSE_ORDER_INFO_ONLY((short) 4, "BOLD expose order information only"),

    /**
     * BOLD expose order information and capacity
     */
    EXPOSE_ORDER_INFO_AND_CAPACITY((short) 5, "BOLD expose order information and capacity"),

    /**
     * BOLD expose order information and participant ID
     */
    EXPOSE_ORDER_INFO_AND_PARTICIPANT_ID((short) 6, "BOLD expose order information and participant ID"),

    /**
     * BOLD expose order information, capacity, and participant ID
     */
    EXPOSE_ORDER_INFO_CAPACITY_AND_PARTICIPANT_ID((short) 7, "BOLD expose order information, capacity, and participant ID"),

    /**
     * No BOLD designation defaulting
     */
    NO_BOLD_DEFAULTING((short) 8, "No BOLD designation defaulting");

    private final short wire;

    private final String description;

    BoldDesignation(short wire, String description) {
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
    public static Optional<BoldDesignation> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 4 -> Optional.of(EXPOSE_ORDER_INFO_ONLY);
            case 5 -> Optional.of(EXPOSE_ORDER_INFO_AND_CAPACITY);
            case 6 -> Optional.of(EXPOSE_ORDER_INFO_AND_PARTICIPANT_ID);
            case 7 -> Optional.of(EXPOSE_ORDER_INFO_CAPACITY_AND_PARTICIPANT_ID);
            case 8 -> Optional.of(NO_BOLD_DEFAULTING);
            default -> Optional.empty();
        };
    }
}
