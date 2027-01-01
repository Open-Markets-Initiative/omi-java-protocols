package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Allocation transaction type being requested (New or Replace)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AllocTransType {

    /**
     * New
     */
    NEW((short) 0, "New"),

    /**
     * Replace
     */
    REPLACE((short) 1, "Replace"),

    /**
     * Cancel
     */
    CANCEL((short) 2, "Cancel"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    AllocTransType(short wire, String description) {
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
    public static Optional<AllocTransType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NEW);
            case 1 -> Optional.of(REPLACE);
            case 2 -> Optional.of(CANCEL);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
