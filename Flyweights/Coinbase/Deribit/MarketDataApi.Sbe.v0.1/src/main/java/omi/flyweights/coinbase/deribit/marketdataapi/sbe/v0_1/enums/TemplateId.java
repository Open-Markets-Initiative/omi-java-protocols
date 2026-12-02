package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * InstrumentMessage
     */
    INSTRUMENT_MESSAGE(10),

    /**
     * TradingStatusUpdateMessage
     */
    TRADING_STATUS_UPDATE_MESSAGE(12),

    /**
     * InstrumentInfoMessage
     */
    INSTRUMENT_INFO_MESSAGE(13),

    /**
     * InstrumentRefMessage
     */
    INSTRUMENT_REF_MESSAGE(14),

    /**
     * BidPutMessage
     */
    BID_PUT_MESSAGE(20),

    /**
     * AskPutMessage
     */
    ASK_PUT_MESSAGE(21),

    /**
     * BidQtyReducedMessage
     */
    BID_QTY_REDUCED_MESSAGE(22),

    /**
     * AskQtyReducedMessage
     */
    ASK_QTY_REDUCED_MESSAGE(23),

    /**
     * BidDeleteMessage
     */
    BID_DELETE_MESSAGE(24),

    /**
     * AskDeleteMessage
     */
    ASK_DELETE_MESSAGE(25),

    /**
     * TradeSummaryMessage
     */
    TRADE_SUMMARY_MESSAGE(30),

    /**
     * TradeMessage
     */
    TRADE_MESSAGE(31),

    /**
     * BlockTradeMessage
     */
    BLOCK_TRADE_MESSAGE(33),

    /**
     * SnapshotHeaderMessage
     */
    SNAPSHOT_HEADER_MESSAGE(100),

    /**
     * SnapshotTrailerMessage
     */
    SNAPSHOT_TRAILER_MESSAGE(101),

    /**
     * EndOfCycleMessage
     */
    END_OF_CYCLE_MESSAGE(119),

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
