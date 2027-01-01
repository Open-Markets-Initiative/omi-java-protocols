package omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.enums;

import java.util.Optional;

/**
 * Trade State
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeState {

    /**
     * Cancelled
     */
    CANCELLED((short) 1, "Cancelled"),

    /**
     * Amended
     */
    AMENDED((short) 2, "Amended"),

    /**
     * Partial Cancelled
     */
    PARTIAL_CANCELLED((short) 3, "Partial Cancelled");

    private final short wire;

    private final String description;

    TradeState(short wire, String description) {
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
    public static Optional<TradeState> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CANCELLED);
            case 2 -> Optional.of(AMENDED);
            case 3 -> Optional.of(PARTIAL_CANCELLED);
            default -> Optional.empty();
        };
    }
}
