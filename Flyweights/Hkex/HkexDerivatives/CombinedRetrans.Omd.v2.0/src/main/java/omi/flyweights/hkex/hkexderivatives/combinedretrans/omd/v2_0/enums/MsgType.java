package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * Generated when a new order is inserted into the order book.
     */
    ADD_ORDER(330),

    /**
     * Generated whenever there is an update on implied order at the given implied price.
     */
    AGGREGATE_IMPLIED_ORDER(337),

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
     * Generated when an existing order is deleted.
     */
    DELETE_ORDER(332),

    /**
     * Contains implied volitility
     */
    IMPLIED_VOLATILITY_MESSAGE(367),

    /**
     * The Market Alert message is generated periodically to relay market announcements and alerts
     */
    MARKET_ALERT_MESSAGE(323),

    /**
     * Generated when an existing order identified by the OrderID is modified.
     */
    MODIFY_ORDER(331),

    /**
     * Issued to show the Previous Day settlement price and open interest
     */
    OPEN_INTEREST_MESSAGE(366),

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
    COMMODITY_DEFINITION(301),

    /**
     * Describes individual instrument classes available from the OMD-D system.
     */
    CLASS_DEFINITION(302),

    /**
     * Describes instrument static data.
     */
    INSTRUMENT_DEFINITION(304),

    /**
     * Describes the composition of a combination instrument.
     */
    COMBINATION_DEFINITION(305),

    /**
     * RefreshComplete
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
     * Indicates the state of the Exchange, Market, Instrument Type, or Class.
     */
    MARKET_STATUS(320),

    /**
     * Generated whenever there is a change to suspension indicator or instrument status.
     */
    INSTRUMENT_STATUS(321),

    /**
     * Generated whenever a commodity and / or instrument class status changes.
     */
    COMMODITY_AND_CLASS_STATUS(322),

    /**
     * Generated when VCM is triggered on a particular instrument.
     */
    VCM_TRIGGER(324),

    /**
     * Generated when VCM is ended on a particular instrument.
     */
    VCM_END(325),

    /**
     * Generated when trading halt is triggered on a particular instrument class.
     */
    THM_TRIGGER(326),

    /**
     * The trade message is generated each time a trade has been performed
     */
    TRADE(350),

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
