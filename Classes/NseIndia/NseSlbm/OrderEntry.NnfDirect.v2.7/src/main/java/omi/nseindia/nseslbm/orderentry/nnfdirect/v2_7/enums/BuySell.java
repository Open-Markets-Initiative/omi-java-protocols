package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Whether the order is a buy or a sell; for SLBM buy is borrow and sell is lend
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BuySell {

    /**
     * Buy order
     */
    BUY((short) 1, "Buy order"),

    /**
     * Sell order
     */
    SELL((short) 2, "Sell order");

    private final short wire;

    private final String description;

    BuySell(short wire, String description) {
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
    public static Optional<BuySell> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(BUY);
            case 2 -> Optional.of(SELL);
            default -> Optional.empty();
        };
    }
}
