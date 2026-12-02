package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums;

/**
 * Defines the SubLiquidityIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

    /**
     * Trade added RPI liquidity (BYX and EDGX)
     */
    TRADE_ADDED_RPI_LIQUIDITY('E'),

    /**
     * Trade added hidden liquidity
     */
    TRADE_ADDED_HIDDEN_LIQUIDITY('H'),

    /**
     * Trade added hidden liquidity that was price improved
     */
    TRADE_ADDED_HIDDEN_LIQUIDITY_THAT_WAS_PRICE_IMPROVED('I'),

    /**
     * Execution from first order to join the NBBO
     */
    EXECUTION_FROM_FIRST_ORDER_TO_JOIN_THE_NBBO('J'),

    /**
     * Periodic Auction (BYX Only)
     */
    PERIODIC_AUCTION('P'),

    /**
     * NBBO-Setter fee eligible
     */
    NBBO_SETTER_FEE_ELIGIBLE('S'),

    /**
     * Visible liquidity add trade that was price improved
     */
    VISIBLE_LIQUIDITY_ADD_TRADE_THAT_WAS_PRICE_IMPROVED('V'),

    /**
     * Midpoint peg order
     */
    MIDPOINT_PEG_ORDER('m'),

    /**
     * Order set the NBBO but is not fee eligible
     */
    ORDER_SET_THE_NBBO_BUT_IS_NOT_FEE_ELIGIBLE('s');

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
