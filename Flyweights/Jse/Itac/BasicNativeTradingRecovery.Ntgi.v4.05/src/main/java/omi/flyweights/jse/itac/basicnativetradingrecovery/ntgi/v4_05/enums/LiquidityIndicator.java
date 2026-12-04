package omi.flyweights.jse.itac.basicnativetradingrecovery.ntgi.v4_05.enums;

/**
 * Whether the fill was a result of a liquidity provider providing or a liquidity taker taking the liquidity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiquidityIndicator {

    /**
     * Unset
     */
    UNSET((short) 0),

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
    AUCTION((short) 4);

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
