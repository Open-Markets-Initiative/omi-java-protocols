package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * UnderlyingRefDataMessage
     */
    UNDERLYING_REF_DATA_MESSAGE(1),

    /**
     * SymbolMappingMessage
     */
    SYMBOL_MAPPING_MESSAGE(2),

    /**
     * InstrumentClearMessage
     */
    INSTRUMENT_CLEAR_MESSAGE(3),

    /**
     * TradingStatusMessage
     */
    TRADING_STATUS_MESSAGE(4),

    /**
     * OptionsAuctionSummaryMessage
     */
    OPTIONS_AUCTION_SUMMARY_MESSAGE(5),

    /**
     * OptionsAuctionWidthUpdateMessage
     */
    OPTIONS_AUCTION_WIDTH_UPDATE_MESSAGE(6),

    /**
     * LiquidityEventNotificationMessage
     */
    LIQUIDITY_EVENT_NOTIFICATION_MESSAGE(7),

    /**
     * LiquidityEventExecutionMessage
     */
    LIQUIDITY_EVENT_EXECUTION_MESSAGE(8),

    /**
     * LiquidityEventCancelMessage
     */
    LIQUIDITY_EVENT_CANCEL_MESSAGE(9),

    /**
     * AddOrderNonCustomerMessage
     */
    ADD_ORDER_NON_CUSTOMER_MESSAGE(100),

    /**
     * AddOrderCustomerMessage
     */
    ADD_ORDER_CUSTOMER_MESSAGE(101),

    /**
     * ModifyOrderMessage
     */
    MODIFY_ORDER_MESSAGE(102),

    /**
     * DeleteOrderMessage
     */
    DELETE_ORDER_MESSAGE(103),

    /**
     * OrderExecutionMessage
     */
    ORDER_EXECUTION_MESSAGE(104),

    /**
     * DEEPTradeBreakMessage
     */
    DEEP_TRADE_BREAK_MESSAGE(105),

    /**
     * QuoteUpdateNoCustomerInterestMessage
     */
    QUOTE_UPDATE_NO_CUSTOMER_INTEREST_MESSAGE(200),

    /**
     * QuoteUpdateCustomerInterestMessage
     */
    QUOTE_UPDATE_CUSTOMER_INTEREST_MESSAGE(201),

    /**
     * TradeMessage
     */
    TRADE_MESSAGE(202),

    /**
     * TradeCorrectionMessage
     */
    TRADE_CORRECTION_MESSAGE(203),

    /**
     * TOPSTradeBreakMessage
     */
    TOPS_TRADE_BREAK_MESSAGE(204),

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(300),

    /**
     * SequencedPacketMessage
     */
    SEQUENCED_PACKET_MESSAGE(301),

    /**
     * SessionShutdownMessage
     */
    SESSION_SHUTDOWN_MESSAGE(302),

    /**
     * SequenceNumberResetMessage
     */
    SEQUENCE_NUMBER_RESET_MESSAGE(303),

    /**
     * ServerHeartbeatMessage
     */
    SERVER_HEARTBEAT_MESSAGE(400),

    /**
     * ClientHeartbeatMessage
     */
    CLIENT_HEARTBEAT_MESSAGE(401),

    /**
     * RetransmissionRequestMessage
     */
    RETRANSMISSION_REQUEST_MESSAGE(402),

    /**
     * RetransmissionResponseMessage
     */
    RETRANSMISSION_RESPONSE_MESSAGE(403),

    /**
     * SnapshotHeaderMessage
     */
    SNAPSHOT_HEADER_MESSAGE(601);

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
