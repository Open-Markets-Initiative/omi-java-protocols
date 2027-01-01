package omi.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

import java.util.Optional;

/**
 * This field identifies which vendor this mapping applies to:
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Vendor {

    /**
     * Comstock
     */
    COMSTOCK((short) 0, "Comstock"),

    /**
     * Bloomberg
     */
    BLOOMBERG((short) 1, "Bloomberg");

    private final short wire;

    private final String description;

    Vendor(short wire, String description) {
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
    public static Optional<Vendor> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(COMSTOCK);
            case 1 -> Optional.of(BLOOMBERG);
            default -> Optional.empty();
        };
    }
}
