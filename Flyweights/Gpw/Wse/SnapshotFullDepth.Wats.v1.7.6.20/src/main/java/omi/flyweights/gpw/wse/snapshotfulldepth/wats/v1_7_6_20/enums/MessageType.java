package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Type of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Trading week plan
     */
    WEEK_PLAN(33),

    /**
     * Upcoming calendar day exception
     */
    CALENDAR_EXCEPTION(35),

    /**
     * Tick size definition
     */
    TICK_TABLE_ENTRY(32),

    /**
     * Collar table definition
     */
    COLLAR_TABLE_ENTRY(108),

    /**
     * Trading phase definition
     */
    TRADING_PHASE_SCHEDULE_ENTRY(27),

    /**
     * Messages defining the Trading Venue’s market structure
     */
    MARKET_STRUCTURE(275),

    /**
     * Message defining a collar group
     */
    COLLAR_GROUP(299),

    /**
     * The message contains a list of underlyings not traded in WATS. It concerns underlyings for derivatives and structured products
     */
    EXTERNAL_UNDERLYING(806),

    /**
     * Definition of a financial instrument
     */
    INSTRUMENT(279),

    /**
     * Message describing an accrued interest table entry
     */
    ACCRUED_INTEREST_TABLE_ENTRY(36),

    /**
     * Message describing an indexation table entry
     */
    INDEXATION_TABLE_ENTRY(37),

    /**
     * The metadata message for the given index
     */
    INDEX_PARAMS(503),

    /**
     * The message contains information about a product providing the index portfolio
     */
    INDEX_PORTFOLIO_ENTRY(502),

    /**
     * Auction summary, including auction price and quantity
     */
    AUCTION_SUMMARY(270),

    /**
     * Updates IMP/IMV and BBO during an auction
     */
    AUCTION_UPDATE(268),

    /**
     * BBO price levels and volumes
     */
    PRICE_LEVEL_SNAPSHOT(257),

    /**
     * BBO Level 1
     */
    TOP_PRICE_LEVEL_UPDATE(256),

    /**
     * Enriched trade report
     */
    TRADE(38),

    /**
     * Report of open positions
     */
    POSITION_REPORT(801),

    /**
     * Start of a new trading phase
     */
    INSTRUMENT_STATUS_CHANGE(26),

    /**
     * New order price collars
     */
    ORDER_COLLARS(272),

    /**
     * New trade price collars
     */
    TRADE_COLLARS(273),

    /**
     * Provides brief instrument summary
     */
    INSTRUMENT_SUMMARY(671),

    /**
     * Session day product summary
     */
    PRODUCT_SUMMARY(672),

    /**
     * Message indicating a price or YTM update
     */
    PRICE_UPDATE(271),

    /**
     * News message
     */
    NEWS(517),

    /**
     * Message providing real-time index values for instruments
     */
    REAL_TIME_INDEX(500),

    /**
     * The index summary message provides a summary of the data calculated in a stock index for a given day
     */
    INDEX_SUMMARY(501),

    /**
     * The Trading Session Status provides information on the status of a market and on a trading day events
     */
    TRADING_SESSION_STATUS(23),

    /**
     * A message type used to check connectivity
     */
    HEARTBEAT(1),

    /**
     * Test event
     */
    TEST_EVENT(8192),

    /**
     * New (limit) order added to order book
     */
    ORDER_ADD(9),

    /**
     * Encryption key and ID
     */
    ENCRYPTION_KEY(24),

    /**
     * Login message to the Snapshot service
     */
    LOGIN(667),

    /**
     * Response to a Login message
     */
    LOGIN_RESPONSE(668),

    /**
     * A Logout message is sent by the client to initiate disconnection from the service
     */
    LOGOUT(669),

    /**
     * Marks the end of a snapshot
     */
    END_OF_SNAPSHOT(670);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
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
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
