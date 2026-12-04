package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Message priority
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessagePriority {

    /**
     * Low Priority
     */
    LOW_PRIORITY((short) 1, "Low Priority"),

    /**
     * Medium Priority
     */
    MEDIUM_PRIORITY((short) 2, "Medium Priority"),

    /**
     * High Priority
     */
    HIGH_PRIORITY((short) 3, "High Priority"),

    /**
     * Critical Priority
     */
    CRITICAL_PRIORITY((short) 4, "Critical Priority");

    private final short wire;

    private final String description;

    MessagePriority(short wire, String description) {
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
    public static Optional<MessagePriority> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LOW_PRIORITY);
            case 2 -> Optional.of(MEDIUM_PRIORITY);
            case 3 -> Optional.of(HIGH_PRIORITY);
            case 4 -> Optional.of(CRITICAL_PRIORITY);
            default -> Optional.empty();
        };
    }
}
