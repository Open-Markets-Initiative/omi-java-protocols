package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

import java.util.Optional;

/**
 * Indicates the action that should be undertaken by the trading system in case of a potential self-match
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SmpMethod {

    /**
     * Empty
     */
    EMPTY((short) 0, "Empty"),

    /**
     * Cancel Aggressive
     */
    CANCEL_AGGRESSIVE((short) 1, "Cancel Aggressive"),

    /**
     * Cancel Passive
     */
    CANCEL_PASSIVE((short) 2, "Cancel Passive"),

    /**
     * Cancel Both
     */
    CANCEL_BOTH((short) 3, "Cancel Both");

    private final short wire;

    private final String description;

    SmpMethod(short wire, String description) {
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
    public static Optional<SmpMethod> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(EMPTY);
            case 1 -> Optional.of(CANCEL_AGGRESSIVE);
            case 2 -> Optional.of(CANCEL_PASSIVE);
            case 3 -> Optional.of(CANCEL_BOTH);
            default -> Optional.empty();
        };
    }
}
