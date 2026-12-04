package omi.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums;

import java.util.Optional;

/**
 * Order capacity of the sell side
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SellOrderCapacity {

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

    SellOrderCapacity(short wire, String description) {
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
    public static Optional<SellOrderCapacity> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(AGENCY);
            case 2 -> Optional.of(PRINCIPAL);
            default -> Optional.empty();
        };
    }
}
