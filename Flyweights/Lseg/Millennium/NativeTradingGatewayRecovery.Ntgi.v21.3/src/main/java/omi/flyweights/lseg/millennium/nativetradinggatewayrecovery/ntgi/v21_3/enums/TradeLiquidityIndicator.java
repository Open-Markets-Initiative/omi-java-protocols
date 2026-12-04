package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums;

/**
 * Whether the order added or removed liquidity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeLiquidityIndicator {

    /**
     * Added Liquidity
     */
    ADDED_LIQUIDITY('A'),

    /**
     * Removed Liquidity
     */
    REMOVED_LIQUIDITY('R'),

    /**
     * Auction
     */
    AUCTION('C');

    private static final TradeLiquidityIndicator[] BY_WIRE = new TradeLiquidityIndicator[256];

    static {
        for (TradeLiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeLiquidityIndicator(char wire) {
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
    public static TradeLiquidityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
