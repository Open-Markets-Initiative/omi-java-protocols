package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(20001, "HeartbeatMessage"),

    /**
     * TestRequestMessage
     */
    TEST_REQUEST_MESSAGE(20002, "TestRequestMessage"),

    /**
     * RejectMessage
     */
    REJECT_MESSAGE(20003, "RejectMessage"),

    /**
     * LogoutMessage
     */
    LOGOUT_MESSAGE(20004, "LogoutMessage"),

    /**
     * ExecutionReportAckMessage
     */
    EXECUTION_REPORT_ACK_MESSAGE(198, "ExecutionReportAckMessage"),

    /**
     * ExecutionReportMessage
     */
    EXECUTION_REPORT_MESSAGE(98, "ExecutionReportMessage"),

    /**
     * OrderCancelRejectMessage
     */
    ORDER_CANCEL_REJECT_MESSAGE(96, "OrderCancelRejectMessage"),

    /**
     * OrderCancelRequestAndNewOrderSingleMessage
     */
    ORDER_CANCEL_REQUEST_AND_NEW_ORDER_SINGLE_MESSAGE(97, "OrderCancelRequestAndNewOrderSingleMessage"),

    /**
     * LogonMessage
     */
    LOGON_MESSAGE(20008, "LogonMessage"),

    /**
     * LogonAckMessage
     */
    LOGON_ACK_MESSAGE(20009, "LogonAckMessage"),

    /**
     * NewOrderSingleMessage
     */
    NEW_ORDER_SINGLE_MESSAGE(99, "NewOrderSingleMessage"),

    /**
     * NewOrderListMessage
     */
    NEW_ORDER_LIST_MESSAGE(100, "NewOrderListMessage"),

    /**
     * OrderCancelRequestMessage
     */
    ORDER_CANCEL_REQUEST_MESSAGE(101, "OrderCancelRequestMessage"),

    /**
     * ListStatusMessage
     */
    LIST_STATUS_MESSAGE(102, "ListStatusMessage"),

    /**
     * OrderMassCancelRequestMessage
     */
    ORDER_MASS_CANCEL_REQUEST_MESSAGE(103, "OrderMassCancelRequestMessage"),

    /**
     * OrderMassCancelReportMessage
     */
    ORDER_MASS_CANCEL_REPORT_MESSAGE(104, "OrderMassCancelReportMessage"),

    /**
     * OrderAmendKeepPriorityRequestMessage
     */
    ORDER_AMEND_KEEP_PRIORITY_REQUEST_MESSAGE(105, "OrderAmendKeepPriorityRequestMessage"),

    /**
     * OrderAmendRejectMessage
     */
    ORDER_AMEND_REJECT_MESSAGE(106, "OrderAmendRejectMessage"),

    /**
     * LimitQueryMessage
     */
    LIMIT_QUERY_MESSAGE(120, "LimitQueryMessage"),

    /**
     * LimitResponseMessage
     */
    LIMIT_RESPONSE_MESSAGE(121, "LimitResponseMessage"),

    /**
     * InstrumentListRequestMessage
     */
    INSTRUMENT_LIST_REQUEST_MESSAGE(200, "InstrumentListRequestMessage"),

    /**
     * InstrumentListMessage
     */
    INSTRUMENT_LIST_MESSAGE(201, "InstrumentListMessage"),

    /**
     * MarketDataRequestMessage
     */
    MARKET_DATA_REQUEST_MESSAGE(202, "MarketDataRequestMessage"),

    /**
     * MarketDataRequestRejectMessage
     */
    MARKET_DATA_REQUEST_REJECT_MESSAGE(203, "MarketDataRequestRejectMessage"),

    /**
     * MarketDataSnapshotMessage
     */
    MARKET_DATA_SNAPSHOT_MESSAGE(204, "MarketDataSnapshotMessage"),

    /**
     * MarketDataIncrementalTradeMessage
     */
    MARKET_DATA_INCREMENTAL_TRADE_MESSAGE(205, "MarketDataIncrementalTradeMessage"),

    /**
     * MarketDataIncrementalBookTickerMessage
     */
    MARKET_DATA_INCREMENTAL_BOOK_TICKER_MESSAGE(206, "MarketDataIncrementalBookTickerMessage"),

    /**
     * MarketDataIncrementalDepthMessage
     */
    MARKET_DATA_INCREMENTAL_DEPTH_MESSAGE(207, "MarketDataIncrementalDepthMessage"),

    /**
     * NewsMessage
     */
    NEWS_MESSAGE(20100, "NewsMessage");

    private final int wire;

    private final String description;

    TemplateId(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<TemplateId> fromWire(int wire) {
        return switch (wire) {
            case 20001 -> Optional.of(HEARTBEAT_MESSAGE);
            case 20002 -> Optional.of(TEST_REQUEST_MESSAGE);
            case 20003 -> Optional.of(REJECT_MESSAGE);
            case 20004 -> Optional.of(LOGOUT_MESSAGE);
            case 198 -> Optional.of(EXECUTION_REPORT_ACK_MESSAGE);
            case 98 -> Optional.of(EXECUTION_REPORT_MESSAGE);
            case 96 -> Optional.of(ORDER_CANCEL_REJECT_MESSAGE);
            case 97 -> Optional.of(ORDER_CANCEL_REQUEST_AND_NEW_ORDER_SINGLE_MESSAGE);
            case 20008 -> Optional.of(LOGON_MESSAGE);
            case 20009 -> Optional.of(LOGON_ACK_MESSAGE);
            case 99 -> Optional.of(NEW_ORDER_SINGLE_MESSAGE);
            case 100 -> Optional.of(NEW_ORDER_LIST_MESSAGE);
            case 101 -> Optional.of(ORDER_CANCEL_REQUEST_MESSAGE);
            case 102 -> Optional.of(LIST_STATUS_MESSAGE);
            case 103 -> Optional.of(ORDER_MASS_CANCEL_REQUEST_MESSAGE);
            case 104 -> Optional.of(ORDER_MASS_CANCEL_REPORT_MESSAGE);
            case 105 -> Optional.of(ORDER_AMEND_KEEP_PRIORITY_REQUEST_MESSAGE);
            case 106 -> Optional.of(ORDER_AMEND_REJECT_MESSAGE);
            case 120 -> Optional.of(LIMIT_QUERY_MESSAGE);
            case 121 -> Optional.of(LIMIT_RESPONSE_MESSAGE);
            case 200 -> Optional.of(INSTRUMENT_LIST_REQUEST_MESSAGE);
            case 201 -> Optional.of(INSTRUMENT_LIST_MESSAGE);
            case 202 -> Optional.of(MARKET_DATA_REQUEST_MESSAGE);
            case 203 -> Optional.of(MARKET_DATA_REQUEST_REJECT_MESSAGE);
            case 204 -> Optional.of(MARKET_DATA_SNAPSHOT_MESSAGE);
            case 205 -> Optional.of(MARKET_DATA_INCREMENTAL_TRADE_MESSAGE);
            case 206 -> Optional.of(MARKET_DATA_INCREMENTAL_BOOK_TICKER_MESSAGE);
            case 207 -> Optional.of(MARKET_DATA_INCREMENTAL_DEPTH_MESSAGE);
            case 20100 -> Optional.of(NEWS_MESSAGE);
            default -> Optional.empty();
        };
    }
}
