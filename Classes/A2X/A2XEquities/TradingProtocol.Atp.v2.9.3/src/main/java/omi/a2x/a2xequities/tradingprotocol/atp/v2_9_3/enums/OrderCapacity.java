package omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.enums;

import java.util.Optional;

/**
 * Order capacity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCapacity {

    /**
     * Unchanged
     */
    UNCHANGED((short) 0, "Unchanged"),

    /**
     * Agency
     */
    AGENCY((short) 1, "Agency"),

    /**
     * Principal
     */
    PRINCIPAL((short) 2, "Principal");

    private final short wire;

    private final String description;

    OrderCapacity(short wire, String description) {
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
    public static Optional<OrderCapacity> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(UNCHANGED);
            case 1 -> Optional.of(AGENCY);
            case 2 -> Optional.of(PRINCIPAL);
            default -> Optional.empty();
        };
    }
}
