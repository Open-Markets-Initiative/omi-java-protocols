package omi.flyweights.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

/**
 * Market- Code identifying the type of price that is updated
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfPrice {

    /**
     * Bid Price The Indicative Sell Price Of Instrument Calculated In Accordance With The Regulation For Treasury Securities Fixing Determined By Nbp
     */
    BID_PRICE_THE_INDICATIVE_SELL_PRICE_OF_INSTRUMENT_CALCULATED_IN_ACCORDANCE_WITH_THE_REGULATION_FOR_TREASURY_SECURITIES_FIXING_DETERMINED_BY_NBP(2),

    /**
     * Ask Price The Indicative Buy Price Of Instrument Calculated In Accordance With The Regulation For Treasury Securities Fixing Determined By Nbp
     */
    ASK_PRICE_THE_INDICATIVE_BUY_PRICE_OF_INSTRUMENT_CALCULATED_IN_ACCORDANCE_WITH_THE_REGULATION_FOR_TREASURY_SECURITIES_FIXING_DETERMINED_BY_NBP(3),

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
     * Reference Price
     */
    REFERENCE_PRICE(34),

    /**
     * Fixing Price Calculated As The Arithmetic Mean Of The Indicative Buy Price And The Indicative Sell Price Of A Given Treasury Security
     */
    FIXING_PRICE_CALCULATED_AS_THE_ARITHMETIC_MEAN_OF_THE_INDICATIVE_BUY_PRICE_AND_THE_INDICATIVE_SELL_PRICE_OF_A_GIVEN_TREASURY_SECURITY(50),

    /**
     * Reference Price Tbsp Price
     */
    REFERENCE_PRICE_TBSP_PRICE(77),

    /**
     * Reference Price Tbs Pfix Price
     */
    REFERENCE_PRICE_TBS_PFIX_PRICE(78),

    /**
     * Mid Price
     */
    MID_PRICE(88),

    /**
     * Treasury Bond Spot Spot Price The Reference Price For Repo Trades For Fixing Instruments
     */
    TREASURY_BOND_SPOT_SPOT_PRICE_THE_REFERENCE_PRICE_FOR_REPO_TRADES_FOR_FIXING_INSTRUMENTS(99);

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
