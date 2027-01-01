package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(20001),

    /**
     * TestRequestMessage
     */
    TEST_REQUEST_MESSAGE(20002),

    /**
     * RejectMessage
     */
    REJECT_MESSAGE(20003),

    /**
     * LogoutMessage
     */
    LOGOUT_MESSAGE(20004),

    /**
     * ExecutionReportAckMessage
     */
    EXECUTION_REPORT_ACK_MESSAGE(198),

    /**
     * ExecutionReportMessage
     */
    EXECUTION_REPORT_MESSAGE(98),

    /**
     * OrderCancelRejectMessage
     */
    ORDER_CANCEL_REJECT_MESSAGE(96),

    /**
     * OrderCancelRequestAndNewOrderSingleMessage
     */
    ORDER_CANCEL_REQUEST_AND_NEW_ORDER_SINGLE_MESSAGE(97),

    /**
     * LogonMessage
     */
    LOGON_MESSAGE(20008),

    /**
     * LogonAckMessage
     */
    LOGON_ACK_MESSAGE(20009),

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE(99),

    /**
     * NewOrderListMessage
     */
    NEW_ORDER_LIST_MESSAGE(100),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE(101),

    /**
     * ListStatusMessage
     */
    LIST_STATUS_MESSAGE(102),

    /**
     * OrderMassCancelRequestMessage
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE(103),

    /**
     * OrderMassCancelReportMessage
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE(104),

    /**
     * OrderAmendKeepPriorityRequestMessage
     */
    ORDER_AMEND_KEEP_PRIORITY_REQUEST_MESSAGE(105),

    /**
     * OrderAmendRejectMessage
     */
    ORDER_AMEND_REJECT_MESSAGE(106),

    /**
     * LimitQueryMessage
     */
    LIMIT_QUERY_MESSAGE(120),

    /**
     * LimitResponseMessage
     */
    LIMIT_RESPONSE_MESSAGE(121),

    /**
     * InstrumentListRequestMessage
     */
    INSTRUMENT_LIST_REQUEST_MESSAGE(200),

    /**
     * InstrumentListMessage
     */
    INSTRUMENT_LIST_MESSAGE(201),

    /**
     * MarketDataRequestMessage
     */
    MARKET_DATA_REQUEST_MESSAGE(202),

    /**
     * MarketDataRequestRejectMessage
     */
    MARKET_DATA_REQUEST_REJECT_MESSAGE(203),

    /**
     * MarketDataSnapshotMessage
     */
    MARKET_DATA_SNAPSHOT_MESSAGE(204),

    /**
     * MarketDataIncrementalTradeMessage
     */
    MARKET_DATA_INCREMENTAL_TRADE_MESSAGE(205),

    /**
     * MarketDataIncrementalBookTickerMessage
     */
    MARKET_DATA_INCREMENTAL_BOOK_TICKER_MESSAGE(206),

    /**
     * MarketDataIncrementalDepthMessage
     */
    MARKET_DATA_INCREMENTAL_DEPTH_MESSAGE(207),

    /**
     * NewsMessage
     */
    NEWS_MESSAGE(20100);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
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
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
