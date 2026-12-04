package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * Indicates whether the trade added or removed liquidity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BaseLiquidityIndicator {

    /**
     * Added Liquidity
     */
    ADDED_LIQUIDITY('A'),

    /**
     * Removed Liquidity
     */
    REMOVED_LIQUIDITY('R'),

    /**
     * Routed To Another Market
     */
    ROUTED_TO_ANOTHER_MARKET('X'),

    /**
     * Auction Uncrossing
     */
    AUCTION_UNCROSSING('C'),

    /**
     * Waiting for execution at pre-market time as dictated by TimeInForce value and "Hold Early to 7am" port setting. Only applied on the initial order acknowledgment.
     */
    WAITING_FOR_EXECUTION_AT_PRE_MARKET_TIME('W');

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
