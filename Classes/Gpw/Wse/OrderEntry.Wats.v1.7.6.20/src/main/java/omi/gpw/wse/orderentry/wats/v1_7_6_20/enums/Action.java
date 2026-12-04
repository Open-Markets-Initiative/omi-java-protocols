package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * The action for the Market Maker command request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Action {

    /**
     * Change To Hybrid Buy Only
     */
    CHANGE_TO_HYBRID_BUY_ONLY((short) 1, "Change To Hybrid Buy Only"),

    /**
     * Change To Knock Out
     */
    CHANGE_TO_KNOCK_OUT((short) 2, "Change To Knock Out"),

    /**
     * Revoke Knock Out
     */
    REVOKE_KNOCK_OUT((short) 3, "Revoke Knock Out");

    private final short wire;

    private final String description;

    Action(short wire, String description) {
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
    public static Optional<Action> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CHANGE_TO_HYBRID_BUY_ONLY);
            case 2 -> Optional.of(CHANGE_TO_KNOCK_OUT);
            case 3 -> Optional.of(REVOKE_KNOCK_OUT);
            default -> Optional.empty();
        };
    }
}
