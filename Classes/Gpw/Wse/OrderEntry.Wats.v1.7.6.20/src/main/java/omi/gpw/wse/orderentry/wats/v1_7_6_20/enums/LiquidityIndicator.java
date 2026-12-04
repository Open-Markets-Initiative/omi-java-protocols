package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Liquidity indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiquidityIndicator {

    /**
     * Buy order execution
     */
    BUY_ORDER_EXECUTION((short) 1, "Buy order execution"),

    /**
     * Sell order execution
     */
    SELL_ORDER_EXECUTION((short) 2, "Sell order execution"),

    /**
     * Auction execution
     */
    AUCTION_EXECUTION((short) 3, "Auction execution"),

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 4, "Not applicable");

    private final short wire;

    private final String description;

    LiquidityIndicator(short wire, String description) {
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
    public static Optional<LiquidityIndicator> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(BUY_ORDER_EXECUTION);
            case 2 -> Optional.of(SELL_ORDER_EXECUTION);
            case 3 -> Optional.of(AUCTION_EXECUTION);
            case 4 -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
