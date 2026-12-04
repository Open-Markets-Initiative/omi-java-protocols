package omi.blueoceanats.blueequities.memo.sbe.v1_13.enums;

import java.util.Optional;

/**
 * Defines the reprice behavior when the market is locked or crossed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepriceBehavior {

    /**
     * RepriceLockCancelCross
     */
    REPRICE_LOCK_CANCEL_CROSS((short) 1, "RepriceLockCancelCross"),

    /**
     * RepriceLockRepriceCross
     */
    REPRICE_LOCK_REPRICE_CROSS((short) 2, "RepriceLockRepriceCross"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * RepriceBehavior
     */
    NO_VALUE((short) 255, "RepriceBehavior");

    private final short wire;

    private final String description;

    RepriceBehavior(short wire, String description) {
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
    public static Optional<RepriceBehavior> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(REPRICE_LOCK_CANCEL_CROSS);
            case 2 -> Optional.of(REPRICE_LOCK_REPRICE_CROSS);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
