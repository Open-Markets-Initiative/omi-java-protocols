package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * SequenceReset_1Message
     */
    SEQUENCE_RESET_MESSAGE(1),

    /**
     * Sequence_2Message
     */
    SEQUENCE_MESSAGE(2),

    /**
     * EmptyBook_9Message
     */
    EMPTY_BOOK_MESSAGE(9),

    /**
     * ChannelReset_11Message
     */
    CHANNEL_RESET_MESSAGE(11),

    /**
     * SecurityStatus_3Message
     */
    SECURITY_STATUS_MESSAGE(3),

    /**
     * SecurityGroupPhase_10Message
     */
    SECURITY_GROUP_PHASE_MESSAGE(10),

    /**
     * SecurityDefinition_4Message
     */
    DEPRECATED_SECURITY_DEFINITION_MESSAGE(4),

    /**
     * SecurityDefinition_12Message
     */
    SECURITY_DEFINITION_MESSAGE(12),

    /**
     * News_5Message
     */
    NEWS_MESSAGE(5),

    /**
     * OpeningPrice_15Message
     */
    OPENING_PRICE_MESSAGE(15),

    /**
     * TheoreticalOpeningPrice_16Message
     */
    THEORETICAL_OPENING_PRICE_MESSAGE(16),

    /**
     * ClosingPrice_17Message
     */
    CLOSING_PRICE_MESSAGE(17),

    /**
     * AuctionImbalance_19Message
     */
    AUCTION_IMBALANCE_MESSAGE(19),

    /**
     * PriceBand_20Message
     */
    DEPRECATED_PRICE_BAND_MESSAGE(20),

    /**
     * QuantityBand_21Message
     */
    QUANTITY_BAND_MESSAGE(21),

    /**
     * PriceBand_22Message
     */
    PRICE_BAND_MESSAGE(22),

    /**
     * HighPrice_24Message
     */
    HIGH_PRICE_MESSAGE(24),

    /**
     * LowPrice_25Message
     */
    LOW_PRICE_MESSAGE(25),

    /**
     * LastTradePrice_27Message
     */
    LAST_TRADE_PRICE_MESSAGE(27),

    /**
     * SettlementPrice_28Message
     */
    SETTLEMENT_PRICE_MESSAGE(28),

    /**
     * OpenInterest_29Message
     */
    OPEN_INTEREST_MESSAGE(29),

    /**
     * SnapshotFullRefresh_Header_30Message
     */
    SNAPSHOT_FULL_REFRESH_HEADER_MESSAGE(30),

    /**
     * Order_MBO_50Message
     */
    ORDER_MBO_MESSAGE(50),

    /**
     * DeleteOrder_MBO_51Message
     */
    DELETE_ORDER_MBO_MESSAGE(51),

    /**
     * MassDeleteOrders_MBO_52Message
     */
    MASS_DELETE_ORDERS_MBO_MESSAGE(52),

    /**
     * Trade_53Message
     */
    TRADE_MESSAGE(53),

    /**
     * ForwardTrade_54Message
     */
    FORWARD_TRADE_MESSAGE(54),

    /**
     * ExecutionSummary_55Message
     */
    EXECUTION_SUMMARY_MESSAGE(55),

    /**
     * ExecutionStatistics_56Message
     */
    EXECUTION_STATISTICS_MESSAGE(56),

    /**
     * TradeBust_57Message
     */
    TRADE_BUST_MESSAGE(57),

    /**
     * SnapshotFullRefresh_Orders_MBO_71Message
     */
    SNAPSHOT_FULL_REFRESH_ORDERS_MBO_MESSAGE(71);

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
