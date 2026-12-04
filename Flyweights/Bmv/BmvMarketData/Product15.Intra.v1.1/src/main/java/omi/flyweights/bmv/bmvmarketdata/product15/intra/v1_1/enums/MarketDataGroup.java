package omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.enums;

/**
 * See Market Data Groups Catalog
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MarketDataGroup {

    /**
     * in-depth local market
     */
    INDEPTH_LOCAL_MARKET((byte) 1),

    /**
     * in-depth global market
     */
    INDEPTH_GLOBAL_MARKET((byte) 2),

    /**
     * 20 price levels of local market
     */
    TWENTY_PRICE_LEVELS_OF_LOCAL_MARKET((byte) 3),

    /**
     * 20 price levels of global market
     */
    TWENTY_PRICE_LEVELS_OF_GLOBAL_MARKET((byte) 4),

    /**
     * Best offers of local market
     */
    BEST_OFFERS_OF_LOCAL_MARKET((byte) 5),

    /**
     * Best offers of global market
     */
    BEST_OFFERS_OF_GLOBAL_MARKET((byte) 6),

    /**
     * 10 price levels of derivative futures
     */
    TEN_PRICE_LEVELS_OF_DERIVATIVE_FUTURES((byte) 7),

    /**
     * 10 price levels of derivative options
     */
    TEN_PRICE_LEVELS_OF_DERIVATIVE_OPTIONS((byte) 8),

    /**
     * Best offers for derivative futures
     */
    BEST_OFFERS_FOR_DERIVATIVE_FUTURES((byte) 9),

    /**
     * Best offers for derivative options
     */
    BEST_OFFERS_FOR_DERIVATIVE_OPTIONS((byte) 10),

    /**
     * Money market
     */
    MONEY_MARKET((byte) 11),

    /**
     * Indices Components
     */
    INDICES_COMPONENTS((byte) 12),

    /**
     * Level of Indices
     */
    LEVEL_OF_INDICES((byte) 13),

    /**
     * Levels of INAV's
     */
    LEVELS_OF_INAVS((byte) 14),

    /**
     * In-depth local and global market
     */
    INDEPTH_LOCAL_AND_GLOBAL_MARKET((byte) 15),

    /**
     * 20 price levels of local and global market
     */
    TWENTY_PRICE_LEVELS_OF_LOCAL_AND_GLOBAL_MARKET((byte) 16),

    /**
     * Best offers of local and global market with Money market
     */
    BEST_OFFERS_OF_LOCAL_AND_GLOBAL_MARKET_WITH_MONEY_MARKET((byte) 17),

    /**
     * 20 price levels of local and global Market, Indices components, level of Indices and levels of INAV's
     */
    TWENTY_PRICE_LEVELS_OF_LOCAL_AND_GLOBAL_MARKET_INDICES_COMPONENTS_LEVEL_OF_INDICES_AND_LEVELS_OF_INAVS((byte) 18),

    /**
     * 10 price levels of derivate futures and derivative options
     */
    TEN_PRICE_LEVELS_OF_DERIVATIVE_FUTURES_AND_DERIVATIVE_OPTIONS((byte) 19),

    /**
     * Best offers for derivative futures and derivative options
     */
    BEST_OFFERS_FOR_DERIVATIVE_FUTURES_AND_DERIVATIVE_OPTIONS((byte) 20),

    /**
     * Added Value with Benchmark
     */
    ADDED_VALUE_WITH_BENCHMARK((byte) 21),

    /**
     * Added Value with Capitalization Rules
     */
    ADDED_VALUE_WITH_CAPITALIZATION_RULES((byte) 22),

    /**
     * Indices Levels with delay
     */
    INDICES_LEVELS_WITH_DELAY((byte) 23),

    /**
     * Local and Global market with Money market best positions with delay
     */
    LOCAL_AND_GLOBAL_MARKET_WITH_MONEY_MARKET_BEST_POSITIONS_WITH_DELAY((byte) 24),

    /**
     * Equities market trades, Consolidated Feed
     */
    EQUITIES_MARKET_TRADES_CONSOLIDATED_FEED((byte) 25),

    /**
     * Best bid of the equities market, Consolidated Feed
     */
    BEST_BID_OF_THE_EQUITIES_MARKET_CONSOLIDATED_FEED((byte) 26),

    /**
     * Full depth, Consolidated Feed
     */
    FULL_DEPTH_CONSOLIDATED_FEED((byte) 27),

    /**
     * Closing price origin
     */
    CLOSING_PRICE_ORIGIN((byte) 28),

    /**
     * Analytics Price and Market Depth
     */
    ANALYTICS_PRICE_AND_MARKET_DEPTH((byte) 29),

    /**
     * Analytics Market Quality
     */
    ANALYTICS_MARKET_QUALITY((byte) 32),

    /**
     * Analytics Spread Performance
     */
    ANALYTICS_SPREAD_PERFORMANCE((byte) 33),

    /**
     * Analytics Negotiation
     */
    ANALYTICS_NEGOTIATION((byte) 34),

    /**
     * Indices Components (Strategy)
     */
    INDICES_COMPONENTS_STRATEGY((byte) 35),

    /**
     * Indices Components (ESG)
     */
    INDICES_COMPONENTS_ESG((byte) 36),

    /**
     * MOC local and global market
     */
    MOC_LOCAL_AND_GLOBAL_MARKET((byte) 37),

    /**
     * Channel Zero (catalogs)
     */
    CHANNEL_ZERO_CATALOGS((byte) 40);

    private static final MarketDataGroup[] BY_WIRE = new MarketDataGroup[256];

    static {
        for (MarketDataGroup value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MarketDataGroup(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MarketDataGroup get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
