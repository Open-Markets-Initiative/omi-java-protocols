package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Platform state
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PlatformState {

    /**
     * Pre Open
     */
    PRE_OPEN(0, "Pre Open"),

    /**
     * Open
     */
    OPEN(2, "Open"),

    /**
     * Halt
     */
    HALT(3, "Halt"),

    /**
     * Close
     */
    CLOSE(4, "Close");

    private final int wire;

    private final String description;

    PlatformState(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<PlatformState> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(PRE_OPEN);
            case 2 -> Optional.of(OPEN);
            case 3 -> Optional.of(HALT);
            case 4 -> Optional.of(CLOSE);
            default -> Optional.empty();
        };
    }
}
