package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Mass cancel request type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRequestType {

    /**
     * Cancel orders for a security
     */
    CANCEL_FOR_SECURITY((short) 1, "Cancel orders for a security"),

    /**
     * Cancel all orders
     */
    CANCEL_ALL_ORDERS((short) 7, "Cancel all orders"),

    /**
     * Cancel orders for a market segment
     */
    CANCEL_ORDERS_FOR_MARKET_SEGMENT((short) 9, "Cancel orders for a market segment");

    private final short wire;

    private final String description;

    MassCancelRequestType(short wire, String description) {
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
    public static Optional<MassCancelRequestType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CANCEL_FOR_SECURITY);
            case 7 -> Optional.of(CANCEL_ALL_ORDERS);
            case 9 -> Optional.of(CANCEL_ORDERS_FOR_MARKET_SEGMENT);
            default -> Optional.empty();
        };
    }
}
