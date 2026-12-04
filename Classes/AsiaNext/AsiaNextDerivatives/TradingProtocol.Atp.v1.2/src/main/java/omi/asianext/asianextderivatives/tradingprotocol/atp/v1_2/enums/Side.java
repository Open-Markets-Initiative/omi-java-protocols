package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

import java.util.Optional;

/**
 * 1 = Buy Order, 2 = Sell Order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Side {

    /**
     * Quote Request only
     */
    NO_SIDE_SPECIFIED((short) 0, "Quote Request only"),

    /**
     * Buy Order
     */
    BUY_ORDER((short) 1, "Buy Order"),

    /**
     * Sell Order
     */
    SELL_ORDER((short) 2, "Sell Order");

    private final short wire;

    private final String description;

    Side(short wire, String description) {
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
    public static Optional<Side> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_SIDE_SPECIFIED);
            case 1 -> Optional.of(BUY_ORDER);
            case 2 -> Optional.of(SELL_ORDER);
            default -> Optional.empty();
        };
    }
}
