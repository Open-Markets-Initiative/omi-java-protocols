package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.enums;

/**
 * Cboe may add additional values without notice. Members must gracefully ignore unknown values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

    /**
     * No Additional Information
     */
    NO_ADDITIONAL_INFORMATION(' '),

    /**
     * Trade Added Rpi Liquidity Byx And Edgx
     */
    TRADE_ADDED_RPI_LIQUIDITY_BYX_AND_EDGX('E'),

    /**
     * Trade Added Hidden Liquidity
     */
    TRADE_ADDED_HIDDEN_LIQUIDITY('H'),

    /**
     * Trade Added Hidden Liquidity That Was Price Improved
     */
    TRADE_ADDED_HIDDEN_LIQUIDITY_THAT_WAS_PRICE_IMPROVED('I'),

    /**
     * Execution From First Order To Join The Nbbo
     */
    EXECUTION_FROM_FIRST_ORDER_TO_JOIN_THE_NBBO('J'),

    /**
     * Periodic Auction Byx Only
     */
    PERIODIC_AUCTION_BYX_ONLY('P'),

    /**
     * Nbbo Setter Fee Eligible
     */
    NBBO_SETTER_FEE_ELIGIBLE('S'),

    /**
     * Visible Liquidity Add Trade That Was Price Improved
     */
    VISIBLE_LIQUIDITY_ADD_TRADE_THAT_WAS_PRICE_IMPROVED('V'),

    /**
     * Midpoint Peg Order
     */
    MIDPOINT_PEG_ORDER('m'),

    /**
     * Order Set The Nbbo But Is Not Fee Eligible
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
