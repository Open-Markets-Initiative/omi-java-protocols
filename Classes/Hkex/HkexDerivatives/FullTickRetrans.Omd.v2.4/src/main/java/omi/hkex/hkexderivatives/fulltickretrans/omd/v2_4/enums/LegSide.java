package omi.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums;

import java.util.Optional;

/**
 * Identifies the leg side within the combination
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LegSide {

    /**
     * Same Direction
     */
    SAME_DIRECTION((short) 0, "Same Direction"),

    /**
     * Opposite Direction
     */
    OPPOSITE_DIRECTION((short) 1, "Opposite Direction");

    private final short wire;

    private final String description;

    LegSide(short wire, String description) {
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
    public static Optional<LegSide> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SAME_DIRECTION);
            case 1 -> Optional.of(OPPOSITE_DIRECTION);
            default -> Optional.empty();
        };
    }
}
