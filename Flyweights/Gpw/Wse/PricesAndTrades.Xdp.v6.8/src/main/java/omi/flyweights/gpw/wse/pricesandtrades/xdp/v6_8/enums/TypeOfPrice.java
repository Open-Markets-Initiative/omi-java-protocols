package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums;

/**
 * Market- Code identifying the type of price that is updated
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfPrice {

    /**
     * Bid Price
     */
    BID_PRICE(2),

    /**
     * Ask Price
     */
    ASK_PRICE(3),

    /**
     * First Traded Price Of The Day
     */
    FIRST_TRADED_PRICE_OF_THE_DAY(30),

    /**
     * New Last Price
     */
    NEW_LAST_PRICE(33),

    /**
     * New Previous Days Closing Price The Last Adjusted Closing Price Or Lp Midpoint
     */
    NEW_PREVIOUS_DAYS_CLOSING_PRICE_THE_LAST_ADJUSTED_CLOSING_PRICE_OR_LP_MIDPOINT(34),

    /**
     * Daily Settlement Price
     */
    DAILY_SETTLEMENT_PRICE(35),

    /**
     * Final Settlement Price
     */
    FINAL_SETTLEMENT_PRICE(36),

    /**
     * Theoretical Price
     */
    THEORETICAL_PRICE(37),

    /**
     * Alternative Indicative Price Aip
     */
    ALTERNATIVE_INDICATIVE_PRICE_AIP(51);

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
