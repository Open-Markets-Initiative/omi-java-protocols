package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Status of the given order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderStatus {

    /**
     * New order( for Mass Quotes -&gt;operation accepted)
     */
    NEW((short) 1, "New order( for Mass Quotes ->operation accepted)"),

    /**
     * Order cancelled (Not applicable to mass quotes)
     */
    CANCELLED((short) 2, "Order cancelled (Not applicable to mass quotes)"),

    /**
     * Order rejected
     */
    REJECTED((short) 3, "Order rejected"),

    /**
     * Order filled (Not applicable to mass quotes)
     */
    FILLED((short) 4, "Order filled (Not applicable to mass quotes)"),

    /**
     * Order partially filled (Not applicable to mass quotes)
     */
    PARTIALLY_FILLED((short) 5, "Order partially filled (Not applicable to mass quotes)"),

    /**
     * Order expired (Not applicable to mass quotes)
     */
    EXPIRED((short) 6, "Order expired (Not applicable to mass quotes)");

    private final short wire;

    private final String description;

    OrderStatus(short wire, String description) {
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
    public static Optional<OrderStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NEW);
            case 2 -> Optional.of(CANCELLED);
            case 3 -> Optional.of(REJECTED);
            case 4 -> Optional.of(FILLED);
            case 5 -> Optional.of(PARTIALLY_FILLED);
            case 6 -> Optional.of(EXPIRED);
            default -> Optional.empty();
        };
    }
}
