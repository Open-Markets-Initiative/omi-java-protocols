package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_41.enums;

/**
 * Additional information about an execution. Cboe may add additional values without no- tice. Participants must gracefully ignore un- known values. ASCII NUL (0x00) = No Additional Information D = Cboe Dark Pool Execution T = Removed liquidity from the Cboe Dark Pool by IOC order H = Trade added hidden liquidity I = Trade added hidden liquidity that was price improved P = Periodic Auction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

    /**
     * Cboe Dark Pool Execution
     */
    CBOE_DARK_POOL_EXECUTION('D'),

    /**
     * Removed liquidity from the Cboe Dark Pool by IOC order
     */
    REMOVED_LIQUIDITY_FROM_THE_CBOE_DARK_POOL_BY_IOC_ORDER('T'),

    /**
     * Trade added hidden liquidity
     */
    TRADE_ADDED_HIDDEN_LIQUIDITY('H'),

    /**
     * Trade added hidden liquidity that was price improved
     */
    TRADE_ADDED_HIDDEN_LIQUIDITY_THAT_WAS_PRICE_IMPROVED('I'),

    /**
     * Periodic Auction
     */
    PERIODIC_AUCTION('P');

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
