package omi.flyweights.eurex.t7.xti.fbe.v14_0.enums;

/**
 * Defines the FillLiquidityInd values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FillLiquidityInd {

    /**
     * Added Liquidity
     */
    ADDED_LIQUIDITY((short) 1),

    /**
     * Removed Liquidity
     */
    REMOVED_LIQUIDITY((short) 2),

    /**
     * Auction
     */
    AUCTION((short) 4),

    /**
     * Triggered Stop Order
     */
    TRIGGERED_STOP_ORDER((short) 5),

    /**
     * Triggered OCO Order
     */
    TRIGGERED_OCO_ORDER((short) 6),

    /**
     * Triggered Market Order
     */
    TRIGGERED_MARKET_ORDER((short) 7),

    /**
     * Added Liquidity Midpoint
     */
    ADDED_LIQUIDITY_MIDPOINT((short) 100),

    /**
     * Removed Liquidity Midpoint
     */
    REMOVED_LIQUIDITY_MIDPOINT((short) 101),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final FillLiquidityInd[] BY_WIRE = new FillLiquidityInd[256];

    static {
        for (FillLiquidityInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FillLiquidityInd(short wire) {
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
    public static FillLiquidityInd get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
