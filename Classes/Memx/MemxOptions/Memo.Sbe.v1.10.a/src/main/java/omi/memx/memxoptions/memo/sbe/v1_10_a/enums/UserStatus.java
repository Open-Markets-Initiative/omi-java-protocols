package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Reason for notification.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserStatus {

    /**
     * SessionShutdownWarning
     */
    SESSION_SHUTDOWN_WARNING((short) 8, "SessionShutdownWarning"),

    /**
     * EndOfEventsForSession
     */
    END_OF_EVENTS_FOR_SESSION((short) 100, "EndOfEventsForSession"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    UserStatus(short wire, String description) {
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
    public static Optional<UserStatus> fromWire(short wire) {
        return switch (wire) {
            case 8 -> Optional.of(SESSION_SHUTDOWN_WARNING);
            case 100 -> Optional.of(END_OF_EVENTS_FOR_SESSION);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
