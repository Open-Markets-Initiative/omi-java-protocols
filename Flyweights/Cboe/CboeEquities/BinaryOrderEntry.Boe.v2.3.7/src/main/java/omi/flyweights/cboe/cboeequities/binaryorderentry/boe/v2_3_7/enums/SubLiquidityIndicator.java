package omi.flyweights.cboe.cboeequities.binaryorderentry.boe.v2_3_7.enums;

/**
 * Defines the SubLiquidityIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

    /**
     * Trade Added Rpi Liquidity
     */
    TRADE_ADDED_RPI_LIQUIDITY('E'),

    /**
     * Trade Added Hidden Liquidity
     */
    TRADE_ADDED_HIDDEN_LIQUIDITY('H'),

    /**
     * Trade Added Hidden Liquidity That Was Price Improved
     */
    TRADE_ADDED_HIDDEN_LIQUIDITY_THAT_WAS_PRICE_IMPROVED('I'),

    /**
     * Midpoint Peg Order
     */
    MIDPOINT_PEG_ORDER('m'),

    /**
     * Execution From First Order To Join The Nbbo
     */
    EXECUTION_FROM_FIRST_ORDER_TO_JOIN_THE_NBBO('J'),

    /**
     * Execution From Order That Set The Nbbo
     */
    EXECUTION_FROM_ORDER_THAT_SET_THE_NBBO('S'),

    /**
     * Visible Liquidity Add Trade That Was Price Improved
     */
    VISIBLE_LIQUIDITY_ADD_TRADE_THAT_WAS_PRICE_IMPROVED('V');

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
