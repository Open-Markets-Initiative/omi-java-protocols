package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Liquidity indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiquidityIndicator {

    /**
     * Buy order execution
     */
    BUY_ORDER_EXECUTION((short) 1),

    /**
     * Sell order execution
     */
    SELL_ORDER_EXECUTION((short) 2),

    /**
     * Auction execution
     */
    AUCTION_EXECUTION((short) 3),

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 4);

    private static final LiquidityIndicator[] BY_WIRE = new LiquidityIndicator[256];

    static {
        for (LiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LiquidityIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LiquidityIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
