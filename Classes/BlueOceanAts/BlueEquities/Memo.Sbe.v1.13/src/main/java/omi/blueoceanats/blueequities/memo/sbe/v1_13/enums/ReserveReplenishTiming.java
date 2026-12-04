package omi.blueoceanats.blueequities.memo.sbe.v1_13.enums;

import java.util.Optional;

/**
 * Defines the replenishment timing behavior for a reserve order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReserveReplenishTiming {

    /**
     * Immediate
     */
    IMMEDIATE((short) 1, "Immediate"),

    /**
     * Random
     */
    RANDOM((short) 2, "Random"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * ReserveReplenishTiming
     */
    NO_VALUE((short) 255, "ReserveReplenishTiming");

    private final short wire;

    private final String description;

    ReserveReplenishTiming(short wire, String description) {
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
    public static Optional<ReserveReplenishTiming> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(IMMEDIATE);
            case 2 -> Optional.of(RANDOM);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
