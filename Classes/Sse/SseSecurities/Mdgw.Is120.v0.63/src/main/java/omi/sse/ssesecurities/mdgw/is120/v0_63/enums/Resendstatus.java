package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Valid only in retransmission reply messages.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Resendstatus {

    /**
     * All complete
     */
    ALL_COMPLETE((short) 1, "All complete"),

    /**
     * Partially complete (part of the requested data was not returned)
     */
    PARTIALLY_COMPLETE_PART_OF_THE_REQUESTED_DATA_WAS_NOT_RETURNED((short) 2, "Partially complete (part of the requested data was not returned)"),

    /**
     * No permission
     */
    NO_PERMISSION((short) 3, "No permission"),

    /**
     * Data not available
     */
    DATA_NOT_AVAILABLE((short) 4, "Data not available"),

    /**
     * A retransmission request is being processed
     */
    A_RETRANSMISSION_REQUEST_IS_BEING_PROCESSED((short) 5, "A retransmission request is being processed"),

    /**
     * Other
     */
    OTHER((short) 99, "Other");

    private final short wire;

    private final String description;

    Resendstatus(short wire, String description) {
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
    public static Optional<Resendstatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ALL_COMPLETE);
            case 2 -> Optional.of(PARTIALLY_COMPLETE_PART_OF_THE_REQUESTED_DATA_WAS_NOT_RETURNED);
            case 3 -> Optional.of(NO_PERMISSION);
            case 4 -> Optional.of(DATA_NOT_AVAILABLE);
            case 5 -> Optional.of(A_RETRANSMISSION_REQUEST_IS_BEING_PROCESSED);
            case 99 -> Optional.of(OTHER);
            default -> Optional.empty();
        };
    }
}
