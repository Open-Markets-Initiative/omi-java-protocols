package omi.flyweights.eurex.t7.xti.fbe.v13_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.TradePlatform;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.TransactionCostCode;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.groups.SideAllocOtcGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.groups.SideAllocOtcGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.TextView;

/**
 * Represents the OtcUploadRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OtcUploadRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Otc Upload Request";

    /**
     * The least length of the message in bytes, with no Side Alloc Otc Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 154;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 18;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 26;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 34;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #settlCurrFxRate()} starts, from the message's start.
     */
    public static final int SETTL_CURR_FX_RATE_OFFSET = 42;

    /**
     * The decimal places of {@link #settlCurrFxRate()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTL_CURR_FX_RATE_DECIMALS = 8;

    /**
     * Where {@link #transBkdTime()} starts, from the message's start.
     */
    public static final int TRANS_BKD_TIME_OFFSET = 50;

    /**
     * Where {@link #transactionCostAmt()} starts, from the message's start.
     */
    public static final int TRANSACTION_COST_AMT_OFFSET = 58;

    /**
     * The decimal places of {@link #transactionCostAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int TRANSACTION_COST_AMT_DECIMALS = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 66;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 70;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 74;

    /**
     * Where {@link #noSideOtcAllocs()} starts, from the message's start.
     */
    public static final int NO_SIDE_OTC_ALLOCS_OFFSET = 75;

    /**
     * Where {@link #transactionCostCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_COST_CODE_OFFSET = 76;

    /**
     * Where {@link #tradePlatform()} starts, from the message's start.
     */
    public static final int TRADE_PLATFORM_OFFSET = 77;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 78;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 81;

    /**
     * Where {@link #regulatoryTradeId()} starts, from the message's start.
     */
    public static final int REGULATORY_TRADE_ID_OFFSET = 101;

    /**
     * Where {@link #sideAllocOtcGrpComp()} starts, from the message's start.
     */
    public static final int SIDE_ALLOC_OTC_GRP_COMP_OFFSET = 154;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView settlCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView regulatoryTradeIdView = new TextView(52, (byte) ' ', false, true);

    private final SideAllocOtcGrpCompList sideAllocOtcGrpCompList = new SideAllocOtcGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OtcUploadRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Side Alloc Otc Grp Comp entries as {@link #noSideOtcAllocs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SIDE_ALLOC_OTC_GRP_COMP_OFFSET + (long) noSideOtcAllocs() * SideAllocOtcGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Last Qty
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Settl Curr Fx Rate
     *
     * @return the raw integer, the value times ten to the power of SETTL_CURR_FX_RATE_DECIMALS
     */
    public long settlCurrFxRate() {
        return Codec.getLongLE(buffer, offset + SETTL_CURR_FX_RATE_OFFSET);
    }

    /**
     * Trans Bkd Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transBkdTime() {
        return Codec.getLongLE(buffer, offset + TRANS_BKD_TIME_OFFSET);
    }

    /**
     * Transaction Cost Amt
     *
     * @return the raw integer, the value times ten to the power of TRANSACTION_COST_AMT_DECIMALS
     */
    public long transactionCostAmt() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_COST_AMT_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Settl Date
     *
     * @return the value
     */
    public long settlDate() {
        return Codec.getIntLE(buffer, offset + SETTL_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTypeRaw()}
     */
    public TradeReportType tradeReportType() {
        return TradeReportType.get(tradeReportTypeRaw());
    }

    /**
     * Trade Report Type
     *
     * @return the value as it was sent
     */
    public short tradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * No Side Otc Allocs
     *
     * @return the value
     */
    public short noSideOtcAllocs() {
        return (short) (buffer.getByte(offset + NO_SIDE_OTC_ALLOCS_OFFSET) & 0xFF);
    }

    /**
     * Transaction Cost Code
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCostCodeRaw()}
     */
    public TransactionCostCode transactionCostCode() {
        return TransactionCostCode.get(transactionCostCodeRaw());
    }

    /**
     * Transaction Cost Code
     *
     * @return the value as it was sent
     */
    public short transactionCostCodeRaw() {
        return (short) (buffer.getByte(offset + TRANSACTION_COST_CODE_OFFSET) & 0xFF);
    }

    /**
     * Trade Platform
     *
     * @return the value, or null when the protocol declares none for {@link #tradePlatformRaw()}
     */
    public TradePlatform tradePlatform() {
        return TradePlatform.get(tradePlatformRaw());
    }

    /**
     * Trade Platform
     *
     * @return the value as it was sent
     */
    public short tradePlatformRaw() {
        return (short) (buffer.getByte(offset + TRADE_PLATFORM_OFFSET) & 0xFF);
    }

    /**
     * Settl Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlCurrency() {
        return settlCurrencyView.wrap(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * Settl Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Regulatory Trade Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView regulatoryTradeId() {
        return regulatoryTradeIdView.wrap(buffer, offset + REGULATORY_TRADE_ID_OFFSET);
    }

    /**
     * Side Alloc Otc Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSideOtcAllocs()} counts
     */
    public SideAllocOtcGrpCompList sideAllocOtcGrpComp() {
        return sideAllocOtcGrpCompList.wrap(buffer, offset + SIDE_ALLOC_OTC_GRP_COMP_OFFSET, (int) noSideOtcAllocs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", settlCurrFxRate=").append(settlCurrFxRate());
        builder.append(", transBkdTime=").append(transBkdTime());
        builder.append(", transactionCostAmt=").append(transactionCostAmt());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", settlDate=").append(settlDate());
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        builder.append(", noSideOtcAllocs=").append(noSideOtcAllocs());
        TransactionCostCode transactionCostCode = transactionCostCode();
        if (transactionCostCode == null) {
            builder.append(", transactionCostCode=").append(transactionCostCodeRaw());
        }
        else {
            builder.append(", transactionCostCode=").append(transactionCostCode.name());
        }
        TradePlatform tradePlatform = tradePlatform();
        if (tradePlatform == null) {
            builder.append(", tradePlatform=").append(tradePlatformRaw());
        }
        else {
            builder.append(", tradePlatform=").append(tradePlatform.name());
        }
        builder.append(", settlCurrency=").append(settlCurrency());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", regulatoryTradeId=").append(regulatoryTradeId());
        builder.append(", sideAllocOtcGrpComp=[");
        SideAllocOtcGrpCompList entries = sideAllocOtcGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
