package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * OutrightInstrumentDefinitionMessage
     */
    OUTRIGHT_INSTRUMENT_DEFINITION_MESSAGE(10),

    /**
     * SpreadInstrumentDefinitionMessage
     */
    SPREAD_INSTRUMENT_DEFINITION_MESSAGE(11),

    /**
     * OptionInstrumentDefinitionMessage
     */
    OPTION_INSTRUMENT_DEFINITION_MESSAGE(12),

    /**
     * TradingStatusUpdateMessage
     */
    TRADING_STATUS_UPDATE_MESSAGE(17),

    /**
     * OrderPutMessage
     */
    ORDER_PUT_MESSAGE(20),

    /**
     * OrderDeleteMessage
     */
    ORDER_DELETE_MESSAGE(21),

    /**
     * ImpliedOrderUpdateMessage
     */
    IMPLIED_ORDER_UPDATE_MESSAGE(22),

    /**
     * TradeSummaryMessage
     */
    TRADE_SUMMARY_MESSAGE(33),

    /**
     * TradeMessage
     */
    TRADE_MESSAGE(30),

    /**
     * TradeAmendMessage
     */
    TRADE_AMEND_MESSAGE(31),

    /**
     * SpreadTradeAmendMessage
     */
    SPREAD_TRADE_AMEND_MESSAGE(34),

    /**
     * TradeBustMessage
     */
    TRADE_BUST_MESSAGE(32),

    /**
     * MarketStatMessage
     */
    MARKET_STAT_MESSAGE(40),

    /**
     * TradeSessionVolumeMessage
     */
    TRADE_SESSION_VOLUME_MESSAGE(41),

    /**
     * OpenInterestMessage
     */
    OPEN_INTEREST_MESSAGE(42),

    /**
     * FundingRateMessage
     */
    FUNDING_RATE_MESSAGE(43),

    /**
     * StartOfOutrightInstrumentSnapshotMessage
     */
    START_OF_OUTRIGHT_INSTRUMENT_SNAPSHOT_MESSAGE(110),

    /**
     * StartOfSpreadInstrumentSnapshotMessage
     */
    START_OF_SPREAD_INSTRUMENT_SNAPSHOT_MESSAGE(111),

    /**
     * StartOfOptionInstrumentSnapshotMessage
     */
    START_OF_OPTION_INSTRUMENT_SNAPSHOT_MESSAGE(112),

    /**
     * OrderSnapshotMessage
     */
    ORDER_SNAPSHOT_MESSAGE(120),

    /**
     * EndOfSnapshotMessage
     */
    END_OF_SNAPSHOT_MESSAGE(122),

    /**
     * EndOfCycleMessage
     */
    END_OF_CYCLE_MESSAGE(124),

    /**
     * RetransmitRequestMessage
     */
    RETRANSMIT_REQUEST_MESSAGE(200),

    /**
     * RetransmitRejectMessage
     */
    RETRANSMIT_REJECT_MESSAGE(202);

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
