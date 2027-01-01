package omi.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums;

import java.util.Optional;

/**
 * 1st character: MPID Filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MpidFilter {

    /**
     * No filtering by MPID is performed
     */
    NO_FILTERING_BY_MPID('A', "No filtering by MPID is performed"),

    /**
     * All orders that were sent under the clearing relationship specified in ClearingFirm field
     */
    SPECIFIED_CLEARING_FIRM('F', "All orders that were sent under the clearing relationship specified in ClearingFirm field");

    private final char wire;

    private final String description;

    MpidFilter(char wire, String description) {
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
    public static Optional<MpidFilter> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NO_FILTERING_BY_MPID);
            case 'F' -> Optional.of(SPECIFIED_CLEARING_FIRM);
            default -> Optional.empty();
        };
    }
}
