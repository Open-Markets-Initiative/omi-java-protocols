package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_55.enums;

/**
 * Indicates whether the trade added or removed liquidity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BaseLiquidityIndicator {

    /**
     * Added Liquidity
     */
    ADDED_LIQUIDITY('A'),

    /**
     * Auction Uncrossing
     */
    AUCTION_UNCROSSING('C'),

    /**
     * Removed Liquidity
     */
    REMOVED_LIQUIDITY('R'),

    /**
     * Waiting For Execution At Pre Market Time
     */
    WAITING_FOR_EXECUTION_AT_PRE_MARKET_TIME('W'),

    /**
     * Routed To Another Market
     */
    ROUTED_TO_ANOTHER_MARKET('X');

    private static final BaseLiquidityIndicator[] BY_WIRE = new BaseLiquidityIndicator[256];

    static {
        for (BaseLiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BaseLiquidityIndicator(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BaseLiquidityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
