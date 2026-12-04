package omi.iex.iexoptions.marketdata.sbe.v1_04.enums;

import java.util.Optional;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * UnderlyingRefDataMessage
     */
    UNDERLYING_REF_DATA_MESSAGE(1, "UnderlyingRefDataMessage"),

    /**
     * SymbolMappingMessage
     */
    SYMBOL_MAPPING_MESSAGE(2, "SymbolMappingMessage"),

    /**
     * InstrumentClearMessage
     */
    INSTRUMENT_CLEAR_MESSAGE(3, "InstrumentClearMessage"),

    /**
     * TradingStatusMessage
     */
    TRADING_STATUS_MESSAGE(4, "TradingStatusMessage"),

    /**
     * OptionsAuctionSummaryMessage
     */
    OPTIONS_AUCTION_SUMMARY_MESSAGE(5, "OptionsAuctionSummaryMessage"),

    /**
     * OptionsAuctionWidthUpdateMessage
     */
    OPTIONS_AUCTION_WIDTH_UPDATE_MESSAGE(6, "OptionsAuctionWidthUpdateMessage"),

    /**
     * LiquidityEventNotificationMessage
     */
    LIQUIDITY_EVENT_NOTIFICATION_MESSAGE(7, "LiquidityEventNotificationMessage"),

    /**
     * LiquidityEventExecutionMessage
     */
    LIQUIDITY_EVENT_EXECUTION_MESSAGE(8, "LiquidityEventExecutionMessage"),

    /**
     * LiquidityEventCancelMessage
     */
    LIQUIDITY_EVENT_CANCEL_MESSAGE(9, "LiquidityEventCancelMessage"),

    /**
     * AddOrderNonCustomerMessage
     */
    ADD_ORDER_NON_CUSTOMER_MESSAGE(100, "AddOrderNonCustomerMessage"),

    /**
     * AddOrderCustomerMessage
     */
    ADD_ORDER_CUSTOMER_MESSAGE(101, "AddOrderCustomerMessage"),

    /**
     * ModifyOrderMessage
     */
    MODIFY_ORDER_MESSAGE(102, "ModifyOrderMessage"),

    /**
     * DeleteOrderMessage
     */
    DELETE_ORDER_MESSAGE(103, "DeleteOrderMessage"),

    /**
     * OrderExecutionMessage
     */
    ORDER_EXECUTION_MESSAGE(104, "OrderExecutionMessage"),

    /**
     * DEEPTradeBreakMessage
     */
    DEEP_TRADE_BREAK_MESSAGE(105, "DEEPTradeBreakMessage"),

    /**
     * QuoteUpdateNoCustomerInterestMessage
     */
    QUOTE_UPDATE_NO_CUSTOMER_INTEREST_MESSAGE(200, "QuoteUpdateNoCustomerInterestMessage"),

    /**
     * QuoteUpdateCustomerInterestMessage
     */
    QUOTE_UPDATE_CUSTOMER_INTEREST_MESSAGE(201, "QuoteUpdateCustomerInterestMessage"),

    /**
     * TradeMessage
     */
    TRADE_MESSAGE(202, "TradeMessage"),

    /**
     * TradeCorrectionMessage
     */
    TRADE_CORRECTION_MESSAGE(203, "TradeCorrectionMessage"),

    /**
     * TOPSTradeBreakMessage
     */
    TOPS_TRADE_BREAK_MESSAGE(204, "TOPSTradeBreakMessage"),

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(300, "HeartbeatMessage"),

    /**
     * SequencedPacketMessage
     */
    SEQUENCED_PACKET_MESSAGE(301, "SequencedPacketMessage"),

    /**
     * SessionShutdownMessage
     */
    SESSION_SHUTDOWN_MESSAGE(302, "SessionShutdownMessage"),

    /**
     * SequenceNumberResetMessage
     */
    SEQUENCE_NUMBER_RESET_MESSAGE(303, "SequenceNumberResetMessage"),

    /**
     * ServerHeartbeatMessage
     */
    SERVER_HEARTBEAT_MESSAGE(400, "ServerHeartbeatMessage"),

    /**
     * ClientHeartbeatMessage
     */
    CLIENT_HEARTBEAT_MESSAGE(401, "ClientHeartbeatMessage"),

    /**
     * RetransmissionRequestMessage
     */
    RETRANSMISSION_REQUEST_MESSAGE(402, "RetransmissionRequestMessage"),

    /**
     * RetransmissionResponseMessage
     */
    RETRANSMISSION_RESPONSE_MESSAGE(403, "RetransmissionResponseMessage"),

    /**
     * SnapshotHeaderMessage
     */
    SNAPSHOT_HEADER_MESSAGE(601, "SnapshotHeaderMessage");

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
            case 1 -> Optional.of(UNDERLYING_REF_DATA_MESSAGE);
            case 2 -> Optional.of(SYMBOL_MAPPING_MESSAGE);
            case 3 -> Optional.of(INSTRUMENT_CLEAR_MESSAGE);
            case 4 -> Optional.of(TRADING_STATUS_MESSAGE);
            case 5 -> Optional.of(OPTIONS_AUCTION_SUMMARY_MESSAGE);
            case 6 -> Optional.of(OPTIONS_AUCTION_WIDTH_UPDATE_MESSAGE);
            case 7 -> Optional.of(LIQUIDITY_EVENT_NOTIFICATION_MESSAGE);
            case 8 -> Optional.of(LIQUIDITY_EVENT_EXECUTION_MESSAGE);
            case 9 -> Optional.of(LIQUIDITY_EVENT_CANCEL_MESSAGE);
            case 100 -> Optional.of(ADD_ORDER_NON_CUSTOMER_MESSAGE);
            case 101 -> Optional.of(ADD_ORDER_CUSTOMER_MESSAGE);
            case 102 -> Optional.of(MODIFY_ORDER_MESSAGE);
            case 103 -> Optional.of(DELETE_ORDER_MESSAGE);
            case 104 -> Optional.of(ORDER_EXECUTION_MESSAGE);
            case 105 -> Optional.of(DEEP_TRADE_BREAK_MESSAGE);
            case 200 -> Optional.of(QUOTE_UPDATE_NO_CUSTOMER_INTEREST_MESSAGE);
            case 201 -> Optional.of(QUOTE_UPDATE_CUSTOMER_INTEREST_MESSAGE);
            case 202 -> Optional.of(TRADE_MESSAGE);
            case 203 -> Optional.of(TRADE_CORRECTION_MESSAGE);
            case 204 -> Optional.of(TOPS_TRADE_BREAK_MESSAGE);
            case 300 -> Optional.of(HEARTBEAT_MESSAGE);
            case 301 -> Optional.of(SEQUENCED_PACKET_MESSAGE);
            case 302 -> Optional.of(SESSION_SHUTDOWN_MESSAGE);
            case 303 -> Optional.of(SEQUENCE_NUMBER_RESET_MESSAGE);
            case 400 -> Optional.of(SERVER_HEARTBEAT_MESSAGE);
            case 401 -> Optional.of(CLIENT_HEARTBEAT_MESSAGE);
            case 402 -> Optional.of(RETRANSMISSION_REQUEST_MESSAGE);
            case 403 -> Optional.of(RETRANSMISSION_RESPONSE_MESSAGE);
            case 601 -> Optional.of(SNAPSHOT_HEADER_MESSAGE);
            default -> Optional.empty();
        };
    }
}
