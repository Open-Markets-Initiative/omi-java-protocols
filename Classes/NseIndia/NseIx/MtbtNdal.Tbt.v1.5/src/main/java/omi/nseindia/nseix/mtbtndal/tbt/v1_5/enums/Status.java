package omi.nseindia.nseix.mtbtndal.tbt.v1_5.enums;

import java.util.Optional;

/**
 * Market status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Pre Open
     */
    PRE_OPEN((short) 0, "Pre Open"),

    /**
     * Open
     */
    OPEN((short) 1, "Open"),

    /**
     * Closed
     */
    CLOSED((short) 2, "Closed"),

    /**
     * Pre Open End
     */
    PRE_OPEN_END((short) 3, "Pre Open End"),

    /**
     * Pre Close
     */
    PRE_CLOSE((short) 4, "Pre Close"),

    /**
     * Pre Close End
     */
    PRE_CLOSE_END((short) 5, "Pre Close End");

    private final short wire;

    private final String description;

    Status(short wire, String description) {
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
    public static Optional<Status> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(PRE_OPEN);
            case 1 -> Optional.of(OPEN);
            case 2 -> Optional.of(CLOSED);
            case 3 -> Optional.of(PRE_OPEN_END);
            case 4 -> Optional.of(PRE_CLOSE);
            case 5 -> Optional.of(PRE_CLOSE_END);
            default -> Optional.empty();
        };
    }
}
