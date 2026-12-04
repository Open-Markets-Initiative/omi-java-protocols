package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Market- Code identifying the type of price that is updated
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfPrice {

    /**
     * Trade Cancellation
     */
    TRADE_CANCELLATION(0),

    /**
     * Ask Price
     */
    ASK_PRICE(2),

    /**
     * Bid Price
     */
    BID_PRICE(3),

    /**
     * First Traded Price One Quotation Only
     */
    FIRST_TRADED_PRICE_ONE_QUOTATION_ONLY(4),

    /**
     * Market Imbalance Ask Price
     */
    MARKET_IMBALANCE_ASK_PRICE(5),

    /**
     * Market Imbalance Bid Price
     */
    MARKET_IMBALANCE_BID_PRICE(6),

    /**
     * Change Of First Price
     */
    CHANGE_OF_FIRST_PRICE(30),

    /**
     * New High Price
     */
    NEW_HIGH_PRICE(31),

    /**
     * New Low Price
     */
    NEW_LOW_PRICE(32),

    /**
     * New Last Price
     */
    NEW_LAST_PRICE(33),

    /**
     * New Previous Days Closing Price
     */
    NEW_PREVIOUS_DAYS_CLOSING_PRICE(34),

    /**
     * Warrant Opening Indicative Value
     */
    WARRANT_OPENING_INDICATIVE_VALUE(41),

    /**
     * Warrant Closing Indicative Value
     */
    WARRANT_CLOSING_INDICATIVE_VALUE(42),

    /**
     * Indicative Price
     */
    INDICATIVE_PRICE(51);

    private static final TypeOfPrice[] VALUES = values();

    private final int wire;

    TypeOfPrice(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TypeOfPrice get(int wire) {
        for (TypeOfPrice value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
