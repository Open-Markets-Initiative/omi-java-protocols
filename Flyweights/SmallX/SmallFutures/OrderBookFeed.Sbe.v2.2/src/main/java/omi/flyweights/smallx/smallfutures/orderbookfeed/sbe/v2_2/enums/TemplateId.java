package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * InstrumentTradingStatusIncrementalMessage
     */
    INSTRUMENT_TRADING_STATUS_INCREMENTAL_MESSAGE(3),

    /**
     * TradesIncrementalMessage
     */
    TRADES_INCREMENTAL_MESSAGE(4),

    /**
     * TradeCorrectMessage
     */
    TRADE_CORRECT_MESSAGE(5),

    /**
     * TradeBustMessage
     */
    TRADE_BUST_MESSAGE(6),

    /**
     * OrderBookIncrementalMessage
     */
    ORDER_BOOK_INCREMENTAL_MESSAGE(7),

    /**
     * MarketSummaryIncrementalMessage
     */
    MARKET_SUMMARY_INCREMENTAL_MESSAGE(8),

    /**
     * OrderBookSnapshotMessage
     */
    ORDER_BOOK_SNAPSHOT_MESSAGE(11),

    /**
     * MarketSummarySnapshotMessage
     */
    MARKET_SUMMARY_SNAPSHOT_MESSAGE(12),

    /**
     * IndexValueSnapshotMessage
     */
    INDEX_VALUE_SNAPSHOT_MESSAGE(13),

    /**
     * SingleInstrumentDefinitionIncrementalV2Message
     */
    SINGLE_INSTRUMENT_DEFINITION_INCREMENTAL_V2_MESSAGE(14),

    /**
     * MultilegDefinitionIncrementalV2Message
     */
    MULTILEG_DEFINITION_INCREMENTAL_V2_MESSAGE(15),

    /**
     * SingleInstrumentDefinitionSnapshotV2Message
     */
    SINGLE_INSTRUMENT_DEFINITION_SNAPSHOT_V2_MESSAGE(16),

    /**
     * MultilegDefinitionSnapshotV2Message
     */
    MULTILEG_DEFINITION_SNAPSHOT_V2_MESSAGE(17);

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
