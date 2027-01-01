package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums;

/**
 * priceType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceType {

    /**
     * Official_Daily
     */
    OFFICIAL_DAILY((short) 2),

    /**
     * Official_Market_Close
     */
    OFFICIAL_MARKET_CLOSE((short) 4),

    /**
     * Official_Expiry
     */
    OFFICIAL_EXPIRY((short) 6),

    /**
     * Provisional_Intraday
     */
    PROVISIONAL_INTRADAY((short) 7),

    /**
     * Official_Intraday
     */
    OFFICIAL_INTRADAY((short) 8),

    /**
     * Official_YDSP
     */
    OFFICIAL_YDSP((short) 9),

    /**
     * NAV_for_the_instruments_eligible_to_the_NAV_Trading_Facility
     */
    NAV_FOR_THE_INSTRUMENTS_ELIGIBLE_TO_THE_NAV_TRADING_FACILITY((short) 10),

    /**
     * Adjusted_Closing_Price
     */
    ADJUSTED_CLOSING_PRICE((short) 12),

    /**
     * Subscription_Price
     */
    SUBSCRIPTION_PRICE((short) 13),

    /**
     * Indicative_Matching_Price
     */
    INDICATIVE_MATCHING_PRICE((short) 14),

    /**
     * Min_Price_Out_of_Session_Trades
     */
    MIN_PRICE_OUT_OF_SESSION_TRADES((short) 19),

    /**
     * Max_Price_Out_of_Session_Trades
     */
    MAX_PRICE_OUT_OF_SESSION_TRADES((short) 20),

    /**
     * Min_Price_Out_of_Session_Block_Trades
     */
    MIN_PRICE_OUT_OF_SESSION_BLOCK_TRADES((short) 21),

    /**
     * Max_Price_Out_of_Session_Block_Trades
     */
    MAX_PRICE_OUT_OF_SESSION_BLOCK_TRADES((short) 22),

    /**
     * Valuation_Price
     */
    VALUATION_PRICE((short) 23),

    /**
     * Fund_Subscription
     */
    FUND_SUBSCRIPTION((short) 24),

    /**
     * Fund_Redemption
     */
    FUND_REDEMPTION((short) 25),

    /**
     * Uncrossing_Price
     */
    UNCROSSING_PRICE((short) 26),

    /**
     * Last_Traded_Price
     */
    LAST_TRADED_PRICE((short) 27),

    /**
     * AIP
     */
    AIP((short) 28),

    /**
     * Net_Asset_Value
     */
    NET_ASSET_VALUE((short) 30),

    /**
     * External_Reference_Price
     */
    EXTERNAL_REFERENCE_PRICE((short) 31),

    /**
     * Closing_Price
     */
    CLOSING_PRICE((short) 33),

    /**
     * Life_Time_Lowest_Price
     */
    LIFE_TIME_LOWEST_PRICE((short) 34),

    /**
     * Life_Time_Highest_Price
     */
    LIFE_TIME_HIGHEST_PRICE((short) 35),

    /**
     * Daily_Lowest_Price
     */
    DAILY_LOWEST_PRICE((short) 36),

    /**
     * Daily_Highest_Price
     */
    DAILY_HIGHEST_PRICE((short) 37),

    /**
     * Breached_Dynamic_Collar
     */
    BREACHED_DYNAMIC_COLLAR((short) 38),

    /**
     * Breached_Static_Collar
     */
    BREACHED_STATIC_COLLAR((short) 39),

    /**
     * Life_Time_Contract_Highest_Price
     */
    LIFE_TIME_CONTRACT_HIGHEST_PRICE((short) 41),

    /**
     * Life_Time_Contract_Lowest_Price
     */
    LIFE_TIME_CONTRACT_LOWEST_PRICE((short) 42);

    private static final PriceType[] BY_WIRE = new PriceType[256];

    static {
        for (PriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
