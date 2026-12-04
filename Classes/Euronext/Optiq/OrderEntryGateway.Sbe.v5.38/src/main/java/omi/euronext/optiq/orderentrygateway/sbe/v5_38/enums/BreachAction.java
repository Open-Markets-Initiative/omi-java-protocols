package omi.euronext.optiq.orderentrygateway.sbe.v5_38.enums;

import java.util.Optional;

/**
 * breachAction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BreachAction {

    /**
     * Ignore
     */
    IGNORE((short) 0, "Ignore"),

    /**
     * Pull
     */
    PULL((short) 1, "Pull"),

    /**
     * breachAction
     */
    NO_VALUE((short) 255, "breachAction");

    private final short wire;

    private final String description;

    BreachAction(short wire, String description) {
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
    public static Optional<BreachAction> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(IGNORE);
            case 1 -> Optional.of(PULL);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
