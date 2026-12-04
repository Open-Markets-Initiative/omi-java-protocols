package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * OrderCancelRequestAndNewOrderSingleMode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCancelRequestAndNewOrderSingleMode {

    /**
     * StopOnFailure
     */
    STOP_ON_FAILURE((short) 1, "StopOnFailure"),

    /**
     * AllowFailure
     */
    ALLOW_FAILURE((short) 2, "AllowFailure"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable");

    private final short wire;

    private final String description;

    OrderCancelRequestAndNewOrderSingleMode(short wire, String description) {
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
    public static Optional<OrderCancelRequestAndNewOrderSingleMode> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(STOP_ON_FAILURE);
            case 2 -> Optional.of(ALLOW_FAILURE);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
