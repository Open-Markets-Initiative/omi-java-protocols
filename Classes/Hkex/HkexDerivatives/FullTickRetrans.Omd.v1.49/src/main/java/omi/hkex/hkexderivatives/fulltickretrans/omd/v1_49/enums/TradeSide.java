package omi.hkex.hkexderivatives.fulltickretrans.omd.v1_49.enums;

import java.util.Optional;

/**
 * Side of Orderbook ID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeSide {

    /**
     * Not Available
     */
    NOT_AVAILABLE((short) 0, "Not Available"),

    /**
     * Not Defined
     */
    NOT_DEFINED((short) 1, "Not Defined"),

    /**
     * Buy Order
     */
    BUY_ORDER((short) 2, "Buy Order"),

    /**
     * Sell Order
     */
    SELL_ORDER((short) 3, "Sell Order");

    private final short wire;

    private final String description;

    TradeSide(short wire, String description) {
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
    public static Optional<TradeSide> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_AVAILABLE);
            case 1 -> Optional.of(NOT_DEFINED);
            case 2 -> Optional.of(BUY_ORDER);
            case 3 -> Optional.of(SELL_ORDER);
            default -> Optional.empty();
        };
    }
}
