package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.enums;

/**
 * efficientMMTTradingMode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtTradingMode {

    /**
     * Undefined_Auction_equal_Uncrossing
     */
    UNDEFINED_AUCTION_EQUAL_UNCROSSING('1'),

    /**
     * Continuous_Trading
     */
    CONTINUOUS_TRADING('2'),

    /**
     * At_Market_Close_Trading
     */
    AT_MARKET_CLOSE_TRADING('3'),

    /**
     * Out_of_Main_Session_Trading
     */
    OUT_OF_MAIN_SESSION_TRADING('4'),

    /**
     * Trade_Reporting_On_Exchange
     */
    TRADE_REPORTING_ON_EXCHANGE('5'),

    /**
     * Trade_Reporting_Off_Exchange
     */
    TRADE_REPORTING_OFF_EXCHANGE('6'),

    /**
     * Trade_Reporting_Systematic_Internaliser
     */
    TRADE_REPORTING_SYSTEMATIC_INTERNALISER('7'),

    /**
     * Scheduled_Intraday_Auction_equal_Uncrossing
     */
    SCHEDULED_INTRADAY_AUCTION_EQUAL_UNCROSSING('I'),

    /**
     * Scheduled_Closing_Auction_equal_Uncrossing
     */
    SCHEDULED_CLOSING_AUCTION_EQUAL_UNCROSSING('K'),

    /**
     * Scheduled_Opening_Auction_equal_Uncrossing
     */
    SCHEDULED_OPENING_AUCTION_EQUAL_UNCROSSING('O'),

    /**
     * Unscheduled_Auction_equal_Uncrossing
     */
    UNSCHEDULED_AUCTION_EQUAL_UNCROSSING('U'),

    /**
     * On_Demand_Auction_equal_Frequent_Batched_Auction
     */
    ON_DEMAND_AUCTION_EQUAL_FREQUENT_BATCHED_AUCTION('P'),

    /**
     * efficientMMTTradingMode
     */
    NO_VALUE('0');

    private static final EfficientMmtTradingMode[] BY_WIRE = new EfficientMmtTradingMode[256];

    static {
        for (EfficientMmtTradingMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtTradingMode(char wire) {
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
    public static EfficientMmtTradingMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
