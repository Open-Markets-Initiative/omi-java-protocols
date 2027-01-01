package omi.flyweights.eurex.t7.eti.fbe.v8_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v8_1.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.groups.SideAllocGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.groups.SideAllocGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.groups.SrqsRelatedTradeIdGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.groups.SrqsRelatedTradeIdGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.groups.TrdInstrmntLegGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.groups.TrdInstrmntLegGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v8_1.types.TextView;

/**
 * Represents the ModifyTesTradeRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyTesTradeRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Tes Trade Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 106;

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
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 18;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #transBkdTime()} starts, from the message's start.
     */
    public static final int TRANS_BKD_TIME_OFFSET = 26;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 34;

    /**
     * Where {@link #packageId()} starts, from the message's start.
     */
    public static final int PACKAGE_ID_OFFSET = 38;

    /**
     * Where {@link #tesExecId()} starts, from the message's start.
     */
    public static final int TES_EXEC_ID_OFFSET = 42;

    /**
     * Where {@link #relatedMarketSegmentId()} starts, from the message's start.
     */
    public static final int RELATED_MARKET_SEGMENT_ID_OFFSET = 46;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 50;

    /**
     * Where {@link #noSrqsRelatedTradeIDs()} starts, from the message's start.
     */
    public static final int NO_SRQS_RELATED_TRADE_I_DS_OFFSET = 54;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 56;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 58;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 59;

    /**
     * Where {@link #noSideAllocs()} starts, from the message's start.
     */
    public static final int NO_SIDE_ALLOCS_OFFSET = 60;

    /**
     * Where {@link #noLegs()} starts, from the message's start.
     */
    public static final int NO_LEGS_OFFSET = 61;

    /**
     * Where {@link #tradeReportText()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TEXT_OFFSET = 62;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 82;

    /**
     * Where {@link #sideAllocGrpComp()} starts, from the message's start.
     */
    public static final int SIDE_ALLOC_GRP_COMP_OFFSET = 106;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final SideAllocGrpCompList sideAllocGrpCompList = new SideAllocGrpCompList();

    private final TrdInstrmntLegGrpCompList trdInstrmntLegGrpCompList = new TrdInstrmntLegGrpCompList();

    private final SrqsRelatedTradeIdGrpCompList srqsRelatedTradeIdGrpCompList = new SrqsRelatedTradeIdGrpCompList();

    private int sideAllocGrpCompStart;

    private int sideAllocGrpCompCount;

    private int sideAllocGrpCompStride;

    private int sideAllocGrpCompEnd;

    private int trdInstrmntLegGrpCompStart;

    private int trdInstrmntLegGrpCompCount;

    private int trdInstrmntLegGrpCompStride;

    private int trdInstrmntLegGrpCompEnd;

    private int srqsRelatedTradeIdGrpCompStart;

    private int srqsRelatedTradeIdGrpCompCount;

    private int srqsRelatedTradeIdGrpCompStride;

    private int srqsRelatedTradeIdGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyTesTradeRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = SIDE_ALLOC_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noSideAllocs();
        stride = SideAllocGrpCompEntry.BYTE_LENGTH;
        sideAllocGrpCompStart = (int) at;
        sideAllocGrpCompCount = (int) count;
        sideAllocGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        sideAllocGrpCompEnd = (int) at;

        at = sideAllocGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noLegs();
        stride = TrdInstrmntLegGrpCompEntry.BYTE_LENGTH;
        trdInstrmntLegGrpCompStart = (int) at;
        trdInstrmntLegGrpCompCount = (int) count;
        trdInstrmntLegGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        trdInstrmntLegGrpCompEnd = (int) at;

        at = trdInstrmntLegGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noSrqsRelatedTradeIDs();
        stride = SrqsRelatedTradeIdGrpCompEntry.BYTE_LENGTH;
        srqsRelatedTradeIdGrpCompStart = (int) at;
        srqsRelatedTradeIdGrpCompCount = (int) count;
        srqsRelatedTradeIdGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        srqsRelatedTradeIdGrpCompEnd = (int) at;

        return (int) at;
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
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Package Id
     *
     * @return the value
     */
    public long packageId() {
        return Codec.getIntLE(buffer, offset + PACKAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tes Exec Id
     *
     * @return the value
     */
    public long tesExecId() {
        return Codec.getIntLE(buffer, offset + TES_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Related Market Segment Id
     *
     * @return the value
     */
    public int relatedMarketSegmentId() {
        return Codec.getIntLE(buffer, offset + RELATED_MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Negotiation Id
     *
     * @return the value
     */
    public long negotiationId() {
        return Codec.getIntLE(buffer, offset + NEGOTIATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * No Srqs Related Trade I Ds
     *
     * @return the value
     */
    public short noSrqsRelatedTradeIDs() {
        return (short) (buffer.getByte(offset + NO_SRQS_RELATED_TRADE_I_DS_OFFSET) & 0xFF);
    }

    /**
     * Trd Type
     *
     * @return the value, or null when the protocol declares none for {@link #trdTypeRaw()}
     */
    public TrdType trdType() {
        return TrdType.get(trdTypeRaw());
    }

    /**
     * Trd Type
     *
     * @return the value as it was sent
     */
    public int trdTypeRaw() {
        return Codec.getShortLE(buffer, offset + TRD_TYPE_OFFSET) & 0xFFFF;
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
     * Trade Publish Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradePublishIndicatorRaw()}
     */
    public TradePublishIndicator tradePublishIndicator() {
        return TradePublishIndicator.get(tradePublishIndicatorRaw());
    }

    /**
     * Trade Publish Indicator
     *
     * @return the value as it was sent
     */
    public short tradePublishIndicatorRaw() {
        return (short) (buffer.getByte(offset + TRADE_PUBLISH_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * No Side Allocs
     *
     * @return the value
     */
    public short noSideAllocs() {
        return (short) (buffer.getByte(offset + NO_SIDE_ALLOCS_OFFSET) & 0xFF);
    }

    /**
     * No Legs
     *
     * @return the value
     */
    public short noLegs() {
        return (short) (buffer.getByte(offset + NO_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Trade Report Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportText() {
        return tradeReportTextView.wrap(buffer, offset + TRADE_REPORT_TEXT_OFFSET);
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
     * Side Alloc Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSideAllocs()} counts
     */
    public SideAllocGrpCompList sideAllocGrpComp() {
        return sideAllocGrpCompList.wrap(buffer, offset + sideAllocGrpCompStart, sideAllocGrpCompCount);
    }

    /**
     * Trd Instrmnt Leg Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegs()} counts
     */
    public TrdInstrmntLegGrpCompList trdInstrmntLegGrpComp() {
        return trdInstrmntLegGrpCompList.wrap(buffer, offset + trdInstrmntLegGrpCompStart, trdInstrmntLegGrpCompCount);
    }

    /**
     * Srqs Related Trade Id Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noSrqsRelatedTradeIDs()} counts
     */
    public SrqsRelatedTradeIdGrpCompList srqsRelatedTradeIdGrpComp() {
        return srqsRelatedTradeIdGrpCompList.wrap(buffer, offset + srqsRelatedTradeIdGrpCompStart, srqsRelatedTradeIdGrpCompCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", transBkdTime=").append(transBkdTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", packageId=").append(packageId());
        builder.append(", tesExecId=").append(tesExecId());
        builder.append(", relatedMarketSegmentId=").append(relatedMarketSegmentId());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", noSrqsRelatedTradeIDs=").append(noSrqsRelatedTradeIDs());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        TradePublishIndicator tradePublishIndicator = tradePublishIndicator();
        if (tradePublishIndicator == null) {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicatorRaw());
        }
        else {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicator.name());
        }
        builder.append(", noSideAllocs=").append(noSideAllocs());
        builder.append(", noLegs=").append(noLegs());
        builder.append(", tradeReportText=").append(tradeReportText());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", sideAllocGrpComp=[");
        SideAllocGrpCompList entries = sideAllocGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", trdInstrmntLegGrpComp=[");
        TrdInstrmntLegGrpCompList entries1 = trdInstrmntLegGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", srqsRelatedTradeIdGrpComp=[");
        SrqsRelatedTradeIdGrpCompList entries2 = srqsRelatedTradeIdGrpComp();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
