package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.enums;

/**
 * Additional information about an execution or an order acknowledgement; the meaning depends on the message and on BaseLiquidityIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

    /**
     * Order Acknowledgement: GTC/GTD order reinstated from a previous day
     */
    CARRIED('R'),

    /**
     * Added or removed: Liquidity A-LPS BBO
     */
    LIQUIDITY_A_LPS_BBO('S'),

    /**
     * Added: joined the Cboe best price
     */
    JOINED_BEST_PRICE('J'),

    /**
     * Added: add liquidity from Hidden Reserve (Iceberg) order
     */
    HIDDEN_RESERVE('K'),

    /**
     * Added: hidden order executed at an improved price
     */
    HIDDEN_PRICE_IMPROVED('I'),

    /**
     * Added: visible order executed at an improved price. Auction trade: Volatility Auction
     */
    VISIBLE_PRICE_IMPROVED_OR_VOLATILITY_AUCTION('V'),

    /**
     * Added or removed: Cboe Dark Pool Execution
     */
    DARK_POOL_EXECUTION('D'),

    /**
     * Removed: removed liquidity from the Cboe Dark Pool by IOC order
     */
    DARK_POOL_IOC('T'),

    /**
     * Auction trade: Periodic Auction (including Broker Preferencing)
     */
    PERIODIC_AUCTION('P'),

    /**
     * Auction trade: Cboe Closing Cross (including Broker Preferencing)
     */
    CLOSING_CROSS('C'),

    /**
     * Auction trade: Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Auction trade: Closing Auction
     */
    CLOSING_AUCTION('e'),

    /**
     * Auction trade: Halt Auction
     */
    HALT_AUCTION('h'),

    /**
     * NULL (0x00), No Additional Information
     */
    NO_ADDITIONAL_INFORMATION('0');

    private static final SubLiquidityIndicator[] BY_WIRE = new SubLiquidityIndicator[256];

    static {
        for (SubLiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubLiquidityIndicator(char wire) {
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
    public static SubLiquidityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
