package omi.flyweights.eurex.t7.xti.fbe.v11_0.enums;

/**
 * Defines the SideLiquidityInd values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SideLiquidityInd {

    /**
     * Added liquidity (passive)
     */
    ADDED_LIQUIDITY((short) 1),

    /**
     * Removed liquidity (aggressive, includes triggered orders)
     */
    REMOVED_LIQUIDITY((short) 2),

    /**
     * Auction (includes VDO matching at midpoint)
     */
    AUCTION((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SideLiquidityInd[] BY_WIRE = new SideLiquidityInd[256];

    static {
        for (SideLiquidityInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SideLiquidityInd(short wire) {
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
    public static SideLiquidityInd get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
