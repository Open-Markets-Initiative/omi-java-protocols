package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Confirmation of achieving the intended action. If the action (e.g., Buy Only state) has already been achieved before the command, the result will be positive
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CommandResult {

    /**
     * Success
     */
    SUCCESS((short) 1, "Success"),

    /**
     * Failure
     */
    FAILURE((short) 2, "Failure");

    private final short wire;

    private final String description;

    CommandResult(short wire, String description) {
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
    public static Optional<CommandResult> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SUCCESS);
            case 2 -> Optional.of(FAILURE);
            default -> Optional.empty();
        };
    }
}
