package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Status of the given mass quote order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassQuoteStatus {

    /**
     * Mass quote acknowledged by system
     */
    ACCEPTED((short) 1, "Mass quote acknowledged by system"),

    /**
     * Mass quote rejected
     */
    REJECTED((short) 2, "Mass quote rejected");

    private final short wire;

    private final String description;

    MassQuoteStatus(short wire, String description) {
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
    public static Optional<MassQuoteStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ACCEPTED);
            case 2 -> Optional.of(REJECTED);
            default -> Optional.empty();
        };
    }
}
