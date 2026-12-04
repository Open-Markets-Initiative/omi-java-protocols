package omi.memx.memxequities.memo.sbe.v1_8.enums;

import java.util.Optional;

/**
 * Designates the capacity of the firm placing the order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCapacity {

    /**
     * Agency
     */
    AGENCY((short) 1, "Agency"),

    /**
     * Principal
     */
    PRINCIPAL((short) 2, "Principal"),

    /**
     * RisklessPrincipal
     */
    RISKLESS_PRINCIPAL((short) 3, "RisklessPrincipal"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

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
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
