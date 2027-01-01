package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * OrdStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrdStatus {

    /**
     * New
     */
    NEW((byte) 0, "New"),

    /**
     * Partially filled
     */
    P_FILLED((byte) 1, "Partially filled"),

    /**
     * Filled
     */
    FILLED((byte) 2, "Filled"),

    /**
     * Canceled
     */
    CANCELED((byte) 4, "Canceled"),

    /**
     * Pending Cancel (i.e. result of Order Cancel Request)
     */
    P_CANCELED((byte) 6, "Pending Cancel (i.e. result of Order Cancel Request)"),

    /**
     * Suspended
     */
    SUSPENDED((byte) 9, "Suspended");

    private final byte wire;

    private final String description;

    OrdStatus(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<OrdStatus> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(NEW);
            case 1 -> Optional.of(P_FILLED);
            case 2 -> Optional.of(FILLED);
            case 4 -> Optional.of(CANCELED);
            case 6 -> Optional.of(P_CANCELED);
            case 9 -> Optional.of(SUSPENDED);
            default -> Optional.empty();
        };
    }
}
