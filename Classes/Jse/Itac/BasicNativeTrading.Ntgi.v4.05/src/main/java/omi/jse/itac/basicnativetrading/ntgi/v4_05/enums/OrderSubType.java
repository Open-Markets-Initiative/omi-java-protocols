package omi.jse.itac.basicnativetrading.ntgi.v4_05.enums;

import java.util.Optional;

/**
 * Whether the order is a pegged order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderSubType {

    /**
     * Order
     */
    ORDER((short) 0, "Order"),

    /**
     * Pegged To Mid
     */
    PEGGED_TO_MID((short) 50, "Pegged To Mid"),

    /**
     * Pegged To Bid
     */
    PEGGED_TO_BID((short) 51, "Pegged To Bid"),

    /**
     * Pegged To Offer
     */
    PEGGED_TO_OFFER((short) 52, "Pegged To Offer");

    private final short wire;

    private final String description;

    OrderSubType(short wire, String description) {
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
    public static Optional<OrderSubType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(ORDER);
            case 50 -> Optional.of(PEGGED_TO_MID);
            case 51 -> Optional.of(PEGGED_TO_BID);
            case 52 -> Optional.of(PEGGED_TO_OFFER);
            default -> Optional.empty();
        };
    }
}
