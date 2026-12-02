package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_57.enums;

/**
 * Defines the BaseLiquidityIndicator values.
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
     * Routed to Another Market
     */
    ROUTED_TO_ANOTHER_MARKET('X'),

    /**
     * Auction Trade
     */
    AUCTION_TRADE('C'),

    /**
     * Self Match (opt-in)
     */
    SELF_MATCH('S');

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
