package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_25.enums;

import java.util.Optional;

/**
 * Indicates whether working price differs from display price
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WorkingAwayFromDisplay {

    /**
     * Working price equals display price
     */
    EQUAL_TO_DISPLAY_PRICE((short) 0, "Working price equals display price"),

    /**
     * Working price differs from display price
     */
    AWAY_FROM_DISPLAY_PRICE((short) 1, "Working price differs from display price");

    private final short wire;

    private final String description;

    WorkingAwayFromDisplay(short wire, String description) {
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
    public static Optional<WorkingAwayFromDisplay> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(EQUAL_TO_DISPLAY_PRICE);
            case 1 -> Optional.of(AWAY_FROM_DISPLAY_PRICE);
            default -> Optional.empty();
        };
    }
}
