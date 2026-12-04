package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_49.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The aggregate order book is sent whenever there is a orderbook change
     */
    AGGREGATE_ORDER_BOOK_UPDATE_MESSAGE(353),

    /**
     * The Calculated Opening Price (COP) message indicates an instrument's theoretical opening price during the pre-opening phases of the market prior to an auction
     */
    CALCULATED_OPENING_PRICE_MESSAGE(364),

    /**
     * The Sequence Reset message is sent on each multicast channel at start of day
     */
    SEQUENCE_RESET(100),

    /**
     * The Disaster Recovery Signal message is sent on a dedicated multicast channel whenever a site failover scenario is triggered
     */
    DISASTER_RECOVERY_SIGNAL_MESSAGE(105),

    /**
     * Contains implied volitility
     */
    IMPLIED_VOLATILITY_MESSAGE(367),

    /**
     * The Market Alert message is generated periodically to relay market announcements and alerts
     */
    MARKET_ALERT_MESSAGE(323),

    /**
     * Issued to show the Previous Day settlement price and open interest
     */
    OPEN_INTEREST_MESSAGE(366),

    /**
     * The Add Order message is generated when a new order is inserted into the order book
     */
    ADD_ORDER_MESSAGE(330),

    /**
     * The Modify Order message is generated when an existing order identified by the OrderID is modified
     */
    MODIFY_ORDER_MESSAGE(331),

    /**
     * The Delete Order message is generated when an existing order identified by the OrderBookID, OrderID and Side is deleted
     */
    DELETE_ORDER_MESSAGE(332),

    /**
     * The Orderbook Clear message is used to inform clients that all existing orders should be removed from both the bid and ask sides of the specified orderbook
     */
    ORDERBOOK_CLEAR_MESSAGE(335),

    /**
     * The Quote Request message is generated whenever market participants request a new quotation
     */
    QUOTE_REQUEST(336),

    /**
     * Describes individual commodities available from the OMD-D system
     */
    COMMODITY_DEFINITION_MESSAGE(301),

    /**
     * Describes individual instrument classes available from the OMD-D system
     */
    CLASS_DEFINITION_MESSAGE(302),

    /**
     * Describes basic series information
     */
    SERIES_DEFINITION_BASE_MESSAGE(303),

    /**
     * Describes series static data
     */
    SERIES_DEFINITION_EXTENDED_MESSAGE(304),

    /**
     * Describes a combination orderbook
     */
    COMBINATION_DEFINITION_MESSAGE(305),

    /**
     * This message is published to mark the end of a refresh cycle
     */
    REFRESH_COMPLETE(203),

    /**
     * Logon
     */
    LOGON(101),

    /**
     * LogonResponse
     */
    LOGON_RESPONSE(102),

    /**
     * RetransmissionRequest
     */
    RETRANSMISSION_REQUEST(201),

    /**
     * RetransmissionResponse
     */
    RETRANSMISSION_RESPONSE(202),

    /**
     * Provides series information including high, low and open prices
     */
    SERIES_STATISTICS_MESSAGE(363),

    /**
     * The Market Status message can be used to derive the active state of a series
     */
    MARKET_STATUS_MESSAGE(320),

    /**
     * The Series Status message is generated whenever there is a change to suspension indicator or series status, or when the date/time of last trading is changed
     */
    SERIES_STATUS_MESSAGE(321),

    /**
     * The Commodity Status message is generated whenever a commodity status changes
     */
    COMMODITY_STATUS_MESSAGE(322),

    /**
     * The trade message is generated each time a trade has been performed
     */
    TRADE_MESSAGE(350),

    /**
     * Represents a trade amendment or cancellation
     */
    TRADE_AMENDMENT_MESSAGE(356),

    /**
     * Trade information for completed deals
     */
    TRADE_STATISTICS_MESSAGE(360);

    private static final MsgType[] VALUES = values();

    private final int wire;

    MsgType(int wire) {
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
    public static MsgType get(int wire) {
        for (MsgType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
