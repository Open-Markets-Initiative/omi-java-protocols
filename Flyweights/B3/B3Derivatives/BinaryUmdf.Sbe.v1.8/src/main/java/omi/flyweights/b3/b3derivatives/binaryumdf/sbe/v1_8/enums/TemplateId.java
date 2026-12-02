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
    SEQUENCE_RESET_1_MESSAGE(1),

    /**
     * Sequence_2Message
     */
    SEQUENCE_2_MESSAGE(2),

    /**
     * EmptyBook_9Message
     */
    EMPTY_BOOK_9_MESSAGE(9),

    /**
     * ChannelReset_11Message
     */
    CHANNEL_RESET_11_MESSAGE(11),

    /**
     * SecurityStatus_3Message
     */
    SECURITY_STATUS_3_MESSAGE(3),

    /**
     * SecurityGroupPhase_10Message
     */
    SECURITY_GROUP_PHASE_10_MESSAGE(10),

    /**
     * SecurityDefinition_4Message
     */
    DEPRECATEDSECURITY_DEFINITION_MESSAGE(4),

    /**
     * SecurityDefinition_12Message
     */
    SECURITY_DEFINITION_MESSAGE(12),

    /**
     * News_5Message
     */
    NEWS_5_MESSAGE(5),

    /**
     * OpeningPrice_15Message
     */
    OPENING_PRICE_15_MESSAGE(15),

    /**
     * TheoreticalOpeningPrice_16Message
     */
    THEORETICAL_OPENING_PRICE_16_MESSAGE(16),

    /**
     * ClosingPrice_17Message
     */
    CLOSING_PRICE_17_MESSAGE(17),

    /**
     * AuctionImbalance_19Message
     */
    AUCTION_IMBALANCE_19_MESSAGE(19),

    /**
     * PriceBand_20Message
     */
    PRICE_BAND_20_MESSAGE(20),

    /**
     * QuantityBand_21Message
     */
    QUANTITY_BAND_21_MESSAGE(21),

    /**
     * PriceBand_22Message
     */
    PRICE_BAND_22_MESSAGE(22),

    /**
     * HighPrice_24Message
     */
    HIGH_PRICE_24_MESSAGE(24),

    /**
     * LowPrice_25Message
     */
    LOW_PRICE_25_MESSAGE(25),

    /**
     * LastTradePrice_27Message
     */
    LAST_TRADE_PRICE_27_MESSAGE(27),

    /**
     * SettlementPrice_28Message
     */
    SETTLEMENT_PRICE_28_MESSAGE(28),

    /**
     * OpenInterest_29Message
     */
    OPEN_INTEREST_29_MESSAGE(29),

    /**
     * SnapshotFullRefresh_Header_30Message
     */
    SNAPSHOT_FULL_REFRESH_HEADER_30_MESSAGE(30),

    /**
     * Order_MBO_50Message
     */
    ORDER_MB_O50_MESSAGE(50),

    /**
     * DeleteOrder_MBO_51Message
     */
    DELETE_ORDER_MB_O51_MESSAGE(51),

    /**
     * MassDeleteOrders_MBO_52Message
     */
    MASS_DELETE_ORDERS_MB_O52_MESSAGE(52),

    /**
     * Trade_53Message
     */
    TRADE_53_MESSAGE(53),

    /**
     * ForwardTrade_54Message
     */
    FORWARD_TRADE_54_MESSAGE(54),

    /**
     * ExecutionSummary_55Message
     */
    EXECUTION_SUMMARY_55_MESSAGE(55),

    /**
     * ExecutionStatistics_56Message
     */
    EXECUTION_STATISTICS_56_MESSAGE(56),

    /**
     * TradeBust_57Message
     */
    TRADE_BUST_57_MESSAGE(57),

    /**
     * SnapshotFullRefresh_Orders_MBO_71Message
     */
    SNAPSHOT_FULL_REFRESH_ORDERS_MB_O71_MESSAGE(71);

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
