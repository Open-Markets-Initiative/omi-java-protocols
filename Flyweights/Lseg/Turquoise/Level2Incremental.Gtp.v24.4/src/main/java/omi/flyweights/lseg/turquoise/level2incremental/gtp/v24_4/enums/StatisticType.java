package omi.flyweights.lseg.turquoise.level2incremental.gtp.v24_4.enums;

/**
 * The statistic that is disseminated with this message instance:
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum StatisticType {

    /**
     * Indicative Auction Uncrossing Data
     */
    INDICATIVE_AUCTION_UNCROSSING_DATA(1),

    /**
     * Trade High On Book
     */
    TRADE_HIGH_ON_BOOK(4),

    /**
     * Trade Low On Book
     */
    TRADE_LOW_ON_BOOK(5),

    /**
     * Trade High All Trades
     */
    TRADE_HIGH_ALL_TRADES(6),

    /**
     * Trade Low All Trades
     */
    TRADE_LOW_ALL_TRADES(7),

    /**
     * Fifty Two Week Trade High All Trades
     */
    FIFTY_TWO_WEEK_TRADE_HIGH_ALL_TRADES(8),

    /**
     * Fifty Two Week Trade Low All Trades
     */
    FIFTY_TWO_WEEK_TRADE_LOW_ALL_TRADES(9);

    private static final StatisticType[] VALUES = values();

    private final int wire;

    StatisticType(int wire) {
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
    public static StatisticType get(int wire) {
        for (StatisticType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
