package omi.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Action to take when a risk limit breach occurs
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BreachActionRequest {

    /**
     * No breach action
     */
    NOT_APPLICABLE((short) 0, "No breach action"),

    /**
     * Send notifications only
     */
    NOTIFICATIONS_ONLY((short) 1, "Send notifications only"),

    /**
     * Cancel non-auction orders and block further activity
     */
    CANCEL_AND_BLOCK((short) 2, "Cancel non-auction orders and block further activity"),

    /**
     * Block further activity only
     */
    BLOCK_ONLY((short) 3, "Block further activity only");

    private final short wire;

    private final String description;

    BreachActionRequest(short wire, String description) {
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
    public static Optional<BreachActionRequest> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(NOTIFICATIONS_ONLY);
            case 2 -> Optional.of(CANCEL_AND_BLOCK);
            case 3 -> Optional.of(BLOCK_ONLY);
            default -> Optional.empty();
        };
    }
}
