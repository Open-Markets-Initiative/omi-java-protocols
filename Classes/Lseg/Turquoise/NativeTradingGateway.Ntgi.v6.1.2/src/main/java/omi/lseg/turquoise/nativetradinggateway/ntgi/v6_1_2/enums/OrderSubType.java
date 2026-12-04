package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Used to specify the order sub type.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrderSubType {

    /**
     * Order
     */
    ORDER((byte) 0, "Order"),

    /**
     * Bi
     */
    BI((byte) 1, "Bi"),

    /**
     * Order Bdn
     */
    ORDER_BDN((byte) 3, "Order Bdn"),

    /**
     * Pegged Order
     */
    PEGGED_ORDER((byte) 5, "Pegged Order"),

    /**
     * Random
     */
    RANDOM((byte) 51, "Random");

    private final byte wire;

    private final String description;

    OrderSubType(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<OrderSubType> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(ORDER);
            case 1 -> Optional.of(BI);
            case 3 -> Optional.of(ORDER_BDN);
            case 5 -> Optional.of(PEGGED_ORDER);
            case 51 -> Optional.of(RANDOM);
            default -> Optional.empty();
        };
    }
}
