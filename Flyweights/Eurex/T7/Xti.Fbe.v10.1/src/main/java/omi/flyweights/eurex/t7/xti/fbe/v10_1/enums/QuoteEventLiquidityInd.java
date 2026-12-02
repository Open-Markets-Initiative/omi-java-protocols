package omi.flyweights.eurex.t7.xti.fbe.v10_1.enums;

/**
 * Defines the QuoteEventLiquidityInd values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEventLiquidityInd {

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
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteEventLiquidityInd[] BY_WIRE = new QuoteEventLiquidityInd[256];

    static {
        for (QuoteEventLiquidityInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteEventLiquidityInd(short wire) {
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
    public static QuoteEventLiquidityInd get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
