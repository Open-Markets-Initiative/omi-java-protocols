package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Trade added or removed liquidity indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BaseLiquidityIndicator {

    /**
     * Trade Added Liquidity
     */
    TRADE_ADDED_LIQUIDITY('A'),

    /**
     * Trade Removed Liquidity
     */
    TRADE_REMOVED_LIQUIDITY('R'),

    /**
     * Auction Trade
     */
    AUCTION_TRADE('C');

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
