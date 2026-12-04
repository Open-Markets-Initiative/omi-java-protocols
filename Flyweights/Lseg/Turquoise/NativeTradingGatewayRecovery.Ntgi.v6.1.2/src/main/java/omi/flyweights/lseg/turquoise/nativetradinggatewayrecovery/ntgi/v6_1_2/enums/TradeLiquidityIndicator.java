package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Whether the order added or removed liquidity. Only considered if Exec Type is Trade (F) or Trade Cancel (H).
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
     * Turquoise Dark Uncross Or Periodic Auctions Execution
     */
    TURQUOISE_DARK_UNCROSS_OR_PERIODIC_AUCTIONS_EXECUTION('C'),

    /**
     * Turquoise Block Discovery Execution Turquoise Dark Uncross
     */
    TURQUOISE_BLOCK_DISCOVERY_EXECUTION_TURQUOISE_DARK_UNCROSS('S'),

    /**
     * Btf Trade
     */
    BTF_TRADE('B');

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
