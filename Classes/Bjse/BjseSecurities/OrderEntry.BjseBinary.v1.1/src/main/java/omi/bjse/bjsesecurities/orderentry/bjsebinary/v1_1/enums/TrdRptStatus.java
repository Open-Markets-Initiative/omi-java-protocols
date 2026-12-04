package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Trade report status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TrdRptStatus {

    /**
     * Accepted
     */
    ACCEPTED((short) 0, "Accepted"),

    /**
     * Rejected
     */
    REJECTED((short) 1, "Rejected"),

    /**
     * Cancelled
     */
    CANCELLED((short) 2, "Cancelled"),

    /**
     * Unmatched
     */
    UNMATCHED((short) 100, "Unmatched"),

    /**
     * Matched
     */
    MATCHED((short) 101, "Matched");

    private final short wire;

    private final String description;

    TrdRptStatus(short wire, String description) {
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
    public static Optional<TrdRptStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(ACCEPTED);
            case 1 -> Optional.of(REJECTED);
            case 2 -> Optional.of(CANCELLED);
            case 100 -> Optional.of(UNMATCHED);
            case 101 -> Optional.of(MATCHED);
            default -> Optional.empty();
        };
    }
}
