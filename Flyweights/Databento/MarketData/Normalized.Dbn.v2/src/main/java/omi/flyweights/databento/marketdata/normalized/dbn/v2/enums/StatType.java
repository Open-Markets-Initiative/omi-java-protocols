package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * The type of statistic value contained in the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum StatType {

    /**
     * Opening Price
     */
    OPENING_PRICE(1),

    /**
     * Indicative Opening Price
     */
    INDICATIVE_OPENING_PRICE(2),

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE(3),

    /**
     * Trading Session Low Price
     */
    TRADING_SESSION_LOW_PRICE(4),

    /**
     * Trading Session High Price
     */
    TRADING_SESSION_HIGH_PRICE(5),

    /**
     * Cleared Volume
     */
    CLEARED_VOLUME(6),

    /**
     * Lowest Offer
     */
    LOWEST_OFFER(7),

    /**
     * Highest Bid
     */
    HIGHEST_BID(8),

    /**
     * Open Interest
     */
    OPEN_INTEREST(9),

    /**
     * Fixing Price
     */
    FIXING_PRICE(10),

    /**
     * Close Price
     */
    CLOSE_PRICE(11),

    /**
     * Net Change
     */
    NET_CHANGE(12),

    /**
     * Vwap
     */
    VWAP(13),

    /**
     * Volatility
     */
    VOLATILITY(14),

    /**
     * Delta
     */
    DELTA(15),

    /**
     * Uncrossing Price
     */
    UNCROSSING_PRICE(16),

    /**
     * Upper Price Limit
     */
    UPPER_PRICE_LIMIT(17),

    /**
     * Lower Price Limit
     */
    LOWER_PRICE_LIMIT(18),

    /**
     * Block Volume
     */
    BLOCK_VOLUME(19),

    /**
     * Indicative Close Price
     */
    INDICATIVE_CLOSE_PRICE(20),

    /**
     * Mwcb Level1
     */
    MWCB_LEVEL_1(21),

    /**
     * Mwcb Level2
     */
    MWCB_LEVEL_2(22),

    /**
     * Mwcb Level3
     */
    MWCB_LEVEL_3(23),

    /**
     * Auction Collar Reference Price
     */
    AUCTION_COLLAR_REFERENCE_PRICE(24),

    /**
     * Auction Collar Upper Price
     */
    AUCTION_COLLAR_UPPER_PRICE(25),

    /**
     * Auction Collar Lower Price
     */
    AUCTION_COLLAR_LOWER_PRICE(26),

    /**
     * Venue Specific Volume1
     */
    VENUE_SPECIFIC_VOLUME_1(10001),

    /**
     * Venue Specific Price1
     */
    VENUE_SPECIFIC_PRICE_1(10002);

    private static final StatType[] VALUES = values();

    private final int wire;

    StatType(int wire) {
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
    public static StatType get(int wire) {
        for (StatType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
