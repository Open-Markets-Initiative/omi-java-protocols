package omi.bmv.bmvmarketdata.product16.intra.v1_1.enums;

import java.util.Optional;

/**
 * See Market Data Groups Catalog
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MarketDataGroup {

    /**
     * in-depth local market
     */
    INDEPTH_LOCAL_MARKET((byte) 1, "in-depth local market"),

    /**
     * in-depth global market
     */
    INDEPTH_GLOBAL_MARKET((byte) 2, "in-depth global market"),

    /**
     * 20 price levels of local market
     */
    TWENTY_PRICE_LEVELS_OF_LOCAL_MARKET((byte) 3, "20 price levels of local market"),

    /**
     * 20 price levels of global market
     */
    TWENTY_PRICE_LEVELS_OF_GLOBAL_MARKET((byte) 4, "20 price levels of global market"),

    /**
     * Best offers of local market
     */
    BEST_OFFERS_OF_LOCAL_MARKET((byte) 5, "Best offers of local market"),

    /**
     * Best offers of global market
     */
    BEST_OFFERS_OF_GLOBAL_MARKET((byte) 6, "Best offers of global market"),

    /**
     * 10 price levels of derivative futures
     */
    TEN_PRICE_LEVELS_OF_DERIVATIVE_FUTURES((byte) 7, "10 price levels of derivative futures"),

    /**
     * 10 price levels of derivative options
     */
    TEN_PRICE_LEVELS_OF_DERIVATIVE_OPTIONS((byte) 8, "10 price levels of derivative options"),

    /**
     * Best offers for derivative futures
     */
    BEST_OFFERS_FOR_DERIVATIVE_FUTURES((byte) 9, "Best offers for derivative futures"),

    /**
     * Best offers for derivative options
     */
    BEST_OFFERS_FOR_DERIVATIVE_OPTIONS((byte) 10, "Best offers for derivative options"),

    /**
     * Money market
     */
    MONEY_MARKET((byte) 11, "Money market"),

    /**
     * Indices Components
     */
    INDICES_COMPONENTS((byte) 12, "Indices Components"),

    /**
     * Level of Indices
     */
    LEVEL_OF_INDICES((byte) 13, "Level of Indices"),

    /**
     * Levels of INAV's
     */
    LEVELS_OF_INAVS((byte) 14, "Levels of INAV's"),

    /**
     * In-depth local and global market
     */
    INDEPTH_LOCAL_AND_GLOBAL_MARKET((byte) 15, "In-depth local and global market"),

    /**
     * 20 price levels of local and global market
     */
    TWENTY_PRICE_LEVELS_OF_LOCAL_AND_GLOBAL_MARKET((byte) 16, "20 price levels of local and global market"),

    /**
     * Best offers of local and global market with Money market
     */
    BEST_OFFERS_OF_LOCAL_AND_GLOBAL_MARKET_WITH_MONEY_MARKET((byte) 17, "Best offers of local and global market with Money market"),

    /**
     * 20 price levels of local and global Market, Indices components, level of Indices and levels of INAV's
     */
    TWENTY_PRICE_LEVELS_OF_LOCAL_AND_GLOBAL_MARKET_INDICES_COMPONENTS_LEVEL_OF_INDICES_AND_LEVELS_OF_INAVS((byte) 18, "20 price levels of local and global Market, Indices components, level of Indices and levels of INAV's"),

    /**
     * 10 price levels of derivate futures and derivative options
     */
    TEN_PRICE_LEVELS_OF_DERIVATIVE_FUTURES_AND_DERIVATIVE_OPTIONS((byte) 19, "10 price levels of derivate futures and derivative options"),

    /**
     * Best offers for derivative futures and derivative options
     */
    BEST_OFFERS_FOR_DERIVATIVE_FUTURES_AND_DERIVATIVE_OPTIONS((byte) 20, "Best offers for derivative futures and derivative options"),

    /**
     * Added Value with Benchmark
     */
    ADDED_VALUE_WITH_BENCHMARK((byte) 21, "Added Value with Benchmark"),

    /**
     * Added Value with Capitalization Rules
     */
    ADDED_VALUE_WITH_CAPITALIZATION_RULES((byte) 22, "Added Value with Capitalization Rules"),

    /**
     * Indices Levels with delay
     */
    INDICES_LEVELS_WITH_DELAY((byte) 23, "Indices Levels with delay"),

    /**
     * Local and Global market with Money market best positions with delay
     */
    LOCAL_AND_GLOBAL_MARKET_WITH_MONEY_MARKET_BEST_POSITIONS_WITH_DELAY((byte) 24, "Local and Global market with Money market best positions with delay"),

    /**
     * Equities market trades, Consolidated Feed
     */
    EQUITIES_MARKET_TRADES_CONSOLIDATED_FEED((byte) 25, "Equities market trades, Consolidated Feed"),

    /**
     * Best bid of the equities market, Consolidated Feed
     */
    BEST_BID_OF_THE_EQUITIES_MARKET_CONSOLIDATED_FEED((byte) 26, "Best bid of the equities market, Consolidated Feed"),

    /**
     * Full depth, Consolidated Feed
     */
    FULL_DEPTH_CONSOLIDATED_FEED((byte) 27, "Full depth, Consolidated Feed"),

    /**
     * Closing price origin
     */
    CLOSING_PRICE_ORIGIN((byte) 28, "Closing price origin"),

    /**
     * Analytics Price and Market Depth
     */
    ANALYTICS_PRICE_AND_MARKET_DEPTH((byte) 29, "Analytics Price and Market Depth"),

    /**
     * Analytics Market Quality
     */
    ANALYTICS_MARKET_QUALITY((byte) 32, "Analytics Market Quality"),

    /**
     * Analytics Spread Performance
     */
    ANALYTICS_SPREAD_PERFORMANCE((byte) 33, "Analytics Spread Performance"),

    /**
     * Analytics Negotiation
     */
    ANALYTICS_NEGOTIATION((byte) 34, "Analytics Negotiation"),

    /**
     * Indices Components (Strategy)
     */
    INDICES_COMPONENTS_STRATEGY((byte) 35, "Indices Components (Strategy)"),

    /**
     * Indices Components (ESG)
     */
    INDICES_COMPONENTS_ESG((byte) 36, "Indices Components (ESG)"),

    /**
     * MOC local and global market
     */
    MOC_LOCAL_AND_GLOBAL_MARKET((byte) 37, "MOC local and global market"),

    /**
     * Channel Zero (catalogs)
     */
    CHANNEL_ZERO_CATALOGS((byte) 40, "Channel Zero (catalogs)");

    private final byte wire;

    private final String description;

    MarketDataGroup(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MarketDataGroup> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(INDEPTH_LOCAL_MARKET);
            case 2 -> Optional.of(INDEPTH_GLOBAL_MARKET);
            case 3 -> Optional.of(TWENTY_PRICE_LEVELS_OF_LOCAL_MARKET);
            case 4 -> Optional.of(TWENTY_PRICE_LEVELS_OF_GLOBAL_MARKET);
            case 5 -> Optional.of(BEST_OFFERS_OF_LOCAL_MARKET);
            case 6 -> Optional.of(BEST_OFFERS_OF_GLOBAL_MARKET);
            case 7 -> Optional.of(TEN_PRICE_LEVELS_OF_DERIVATIVE_FUTURES);
            case 8 -> Optional.of(TEN_PRICE_LEVELS_OF_DERIVATIVE_OPTIONS);
            case 9 -> Optional.of(BEST_OFFERS_FOR_DERIVATIVE_FUTURES);
            case 10 -> Optional.of(BEST_OFFERS_FOR_DERIVATIVE_OPTIONS);
            case 11 -> Optional.of(MONEY_MARKET);
            case 12 -> Optional.of(INDICES_COMPONENTS);
            case 13 -> Optional.of(LEVEL_OF_INDICES);
            case 14 -> Optional.of(LEVELS_OF_INAVS);
            case 15 -> Optional.of(INDEPTH_LOCAL_AND_GLOBAL_MARKET);
            case 16 -> Optional.of(TWENTY_PRICE_LEVELS_OF_LOCAL_AND_GLOBAL_MARKET);
            case 17 -> Optional.of(BEST_OFFERS_OF_LOCAL_AND_GLOBAL_MARKET_WITH_MONEY_MARKET);
            case 18 -> Optional.of(TWENTY_PRICE_LEVELS_OF_LOCAL_AND_GLOBAL_MARKET_INDICES_COMPONENTS_LEVEL_OF_INDICES_AND_LEVELS_OF_INAVS);
            case 19 -> Optional.of(TEN_PRICE_LEVELS_OF_DERIVATIVE_FUTURES_AND_DERIVATIVE_OPTIONS);
            case 20 -> Optional.of(BEST_OFFERS_FOR_DERIVATIVE_FUTURES_AND_DERIVATIVE_OPTIONS);
            case 21 -> Optional.of(ADDED_VALUE_WITH_BENCHMARK);
            case 22 -> Optional.of(ADDED_VALUE_WITH_CAPITALIZATION_RULES);
            case 23 -> Optional.of(INDICES_LEVELS_WITH_DELAY);
            case 24 -> Optional.of(LOCAL_AND_GLOBAL_MARKET_WITH_MONEY_MARKET_BEST_POSITIONS_WITH_DELAY);
            case 25 -> Optional.of(EQUITIES_MARKET_TRADES_CONSOLIDATED_FEED);
            case 26 -> Optional.of(BEST_BID_OF_THE_EQUITIES_MARKET_CONSOLIDATED_FEED);
            case 27 -> Optional.of(FULL_DEPTH_CONSOLIDATED_FEED);
            case 28 -> Optional.of(CLOSING_PRICE_ORIGIN);
            case 29 -> Optional.of(ANALYTICS_PRICE_AND_MARKET_DEPTH);
            case 32 -> Optional.of(ANALYTICS_MARKET_QUALITY);
            case 33 -> Optional.of(ANALYTICS_SPREAD_PERFORMANCE);
            case 34 -> Optional.of(ANALYTICS_NEGOTIATION);
            case 35 -> Optional.of(INDICES_COMPONENTS_STRATEGY);
            case 36 -> Optional.of(INDICES_COMPONENTS_ESG);
            case 37 -> Optional.of(MOC_LOCAL_AND_GLOBAL_MARKET);
            case 40 -> Optional.of(CHANNEL_ZERO_CATALOGS);
            default -> Optional.empty();
        };
    }
}
