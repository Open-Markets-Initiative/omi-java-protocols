package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Designates the capacity of the firm placing the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCapacity {

    /**
     * Agency (mapped to AOTC)
     */
    AGENCY((short) 1, "Agency (mapped to AOTC)"),

    /**
     * Principal (mapped to DEAL)
     */
    PRINCIPAL((short) 2, "Principal (mapped to DEAL)"),

    /**
     * Riskless Principal (mapped to MTCH)
     */
    RISKLESS_PRINCIPAL((short) 3, "Riskless Principal (mapped to MTCH)");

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
            case 1 -> Optional.of(AGENCY);
            case 2 -> Optional.of(PRINCIPAL);
            case 3 -> Optional.of(RISKLESS_PRINCIPAL);
            default -> Optional.empty();
        };
    }
}
