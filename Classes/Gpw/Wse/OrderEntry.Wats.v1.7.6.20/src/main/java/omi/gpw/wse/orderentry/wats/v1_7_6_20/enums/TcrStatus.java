package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Status of the given order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TcrStatus {

    /**
     * New
     */
    NEW((short) 1, "New"),

    /**
     * Accepted
     */
    ACCEPTED((short) 2, "Accepted"),

    /**
     * Rejected
     */
    REJECTED((short) 3, "Rejected"),

    /**
     * Cancelled
     */
    CANCELLED((short) 4, "Cancelled");

    private final short wire;

    private final String description;

    TcrStatus(short wire, String description) {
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
    public static Optional<TcrStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NEW);
            case 2 -> Optional.of(ACCEPTED);
            case 3 -> Optional.of(REJECTED);
            case 4 -> Optional.of(CANCELLED);
            default -> Optional.empty();
        };
    }
}
