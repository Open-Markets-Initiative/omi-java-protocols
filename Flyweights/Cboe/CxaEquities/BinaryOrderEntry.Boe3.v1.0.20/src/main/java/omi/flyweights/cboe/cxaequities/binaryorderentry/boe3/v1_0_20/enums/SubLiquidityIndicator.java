package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Additional information about the liquidity of an order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

    /**
     * Added Hidden Liquidity That Was Price Improved
     */
    ADDED_HIDDEN_LIQUIDITY_THAT_WAS_PRICE_IMPROVED('I'),

    /**
     * Added Liquidity Nbbo Joiner
     */
    ADDED_LIQUIDITY_NBBO_JOINER('J'),

    /**
     * Added Liquidity From The Hidden Reserve Portion Of An Iceberg Order
     */
    ADDED_LIQUIDITY_FROM_THE_HIDDEN_RESERVE_PORTION_OF_AN_ICEBERG_ORDER('K'),

    /**
     * Added Liquidity Nbbo Setter
     */
    ADDED_LIQUIDITY_NBBO_SETTER('S'),

    /**
     * Opening Auction Or Intraday Auction Trade
     */
    OPENING_AUCTION_OR_INTRADAY_AUCTION_TRADE('O'),

    /**
     * Closing Auction Trade
     */
    CLOSING_AUCTION_TRADE('e'),

    /**
     * Halt Auction Re Opening
     */
    HALT_AUCTION_RE_OPENING('h'),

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
