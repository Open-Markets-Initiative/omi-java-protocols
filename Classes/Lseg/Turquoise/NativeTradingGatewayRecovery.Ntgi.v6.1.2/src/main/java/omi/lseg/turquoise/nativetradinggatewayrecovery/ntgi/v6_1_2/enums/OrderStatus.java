package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * The status of the order.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrderStatus {

    /**
     * New
     */
    NEW((byte) 0, "New"),

    /**
     * Partially Filled
     */
    PARTIALLY_FILLED((byte) 1, "Partially Filled"),

    /**
     * Filled
     */
    FILLED((byte) 2, "Filled"),

    /**
     * Cancelled
     */
    CANCELLED((byte) 4, "Cancelled"),

    /**
     * Expired
     */
    EXPIRED((byte) 6, "Expired"),

    /**
     * Rejected
     */
    REJECTED((byte) 8, "Rejected"),

    /**
     * Pending Cancel
     */
    PENDING_CANCEL((byte) 13, "Pending Cancel");

    private final byte wire;

    private final String description;

    OrderStatus(byte wire, String description) {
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
    public static Optional<OrderStatus> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(NEW);
            case 1 -> Optional.of(PARTIALLY_FILLED);
            case 2 -> Optional.of(FILLED);
            case 4 -> Optional.of(CANCELLED);
            case 6 -> Optional.of(EXPIRED);
            case 8 -> Optional.of(REJECTED);
            case 13 -> Optional.of(PENDING_CANCEL);
            default -> Optional.empty();
        };
    }
}
