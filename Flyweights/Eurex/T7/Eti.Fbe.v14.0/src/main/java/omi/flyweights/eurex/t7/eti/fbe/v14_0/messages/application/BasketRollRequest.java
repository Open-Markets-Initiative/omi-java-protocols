package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.BasketTradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketRootPartyGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketRootPartyGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.NewBasketInstrmtMatchSideGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.NewBasketInstrmtMatchSideGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.NewBasketSideAllocGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.NewBasketSideAllocGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.OldBasketInstrmtMatchSideGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.OldBasketInstrmtMatchSideGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.OldBasketSideAllocGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.OldBasketSideAllocGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.TextView;

/**
 * Represents the BasketRollRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BasketRollRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Basket Roll Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 170;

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
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 18;

    /**
     * Where {@link #basketProfileId()} starts, from the message's start.
     */
    public static final int BASKET_PROFILE_ID_OFFSET = 22;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 26;

    /**
     * Where {@link #noOldBasketSideAlloc()} starts, from the message's start.
     */
    public static final int NO_OLD_BASKET_SIDE_ALLOC_OFFSET = 28;

    /**
     * Where {@link #noNewBasketSideAlloc()} starts, from the message's start.
     */
    public static final int NO_NEW_BASKET_SIDE_ALLOC_OFFSET = 30;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 32;

    /**
     * Where {@link #noBasketRootPartyGrps()} starts, from the message's start.
     */
    public static final int NO_BASKET_ROOT_PARTY_GRPS_OFFSET = 33;

    /**
     * Where {@link #noOldBasketInstrmtMatchSides()} starts, from the message's start.
     */
    public static final int NO_OLD_BASKET_INSTRMT_MATCH_SIDES_OFFSET = 34;

    /**
     * Where {@link #noNewBasketInstrmtMatchSides()} starts, from the message's start.
     */
    public static final int NO_NEW_BASKET_INSTRMT_MATCH_SIDES_OFFSET = 35;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 36;

    /**
     * Where {@link #basketTrdMatchId()} starts, from the message's start.
     */
    public static final int BASKET_TRD_MATCH_ID_OFFSET = 58;

    /**
     * Where {@link #basketExecId()} starts, from the message's start.
     */
    public static final int BASKET_EXEC_ID_OFFSET = 66;

    /**
     * Where {@link #oldBasketDataGrpCompTradeReportId()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_GRP_COMP_TRADE_REPORT_ID_OFFSET = 70;

    /**
     * Where {@link #oldBasketDataGrpCompMaturityMonthYear()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_GRP_COMP_MATURITY_MONTH_YEAR_OFFSET = 90;

    /**
     * Where {@link #oldBasketDataGrpCompBasketTradeReportType()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_GRP_COMP_BASKET_TRADE_REPORT_TYPE_OFFSET = 94;

    /**
     * Where {@link #oldBasketDataGrpCompBasketTradeReportText()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_GRP_COMP_BASKET_TRADE_REPORT_TEXT_OFFSET = 95;

    /**
     * Where {@link #newBasketDataGrpCompTradeReportId()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_GRP_COMP_TRADE_REPORT_ID_OFFSET = 122;

    /**
     * Where {@link #newBasketDataGrpCompMaturityMonthYear()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_GRP_COMP_MATURITY_MONTH_YEAR_OFFSET = 142;

    /**
     * Where {@link #newBasketDataGrpCompBasketTradeReportType()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_GRP_COMP_BASKET_TRADE_REPORT_TYPE_OFFSET = 146;

    /**
     * Where {@link #newBasketDataGrpCompBasketTradeReportText()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_GRP_COMP_BASKET_TRADE_REPORT_TEXT_OFFSET = 147;

    /**
     * Where {@link #basketRootPartyGrpComp()} starts, from the message's start.
     */
    public static final int BASKET_ROOT_PARTY_GRP_COMP_OFFSET = 170;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView oldBasketDataGrpCompTradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView oldBasketDataGrpCompBasketTradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView newBasketDataGrpCompTradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView newBasketDataGrpCompBasketTradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final BasketRootPartyGrpCompList basketRootPartyGrpCompList = new BasketRootPartyGrpCompList();

    private final OldBasketInstrmtMatchSideGrpCompList oldBasketInstrmtMatchSideGrpCompList = new OldBasketInstrmtMatchSideGrpCompList();

    private final NewBasketInstrmtMatchSideGrpCompList newBasketInstrmtMatchSideGrpCompList = new NewBasketInstrmtMatchSideGrpCompList();

    private final OldBasketSideAllocGrpCompList oldBasketSideAllocGrpCompList = new OldBasketSideAllocGrpCompList();

    private final NewBasketSideAllocGrpCompList newBasketSideAllocGrpCompList = new NewBasketSideAllocGrpCompList();

    private int basketRootPartyGrpCompStart;

    private int basketRootPartyGrpCompCount;

    private int basketRootPartyGrpCompStride;

    private int basketRootPartyGrpCompEnd;

    private int oldBasketInstrmtMatchSideGrpCompStart;

    private int oldBasketInstrmtMatchSideGrpCompCount;

    private int oldBasketInstrmtMatchSideGrpCompStride;

    private int oldBasketInstrmtMatchSideGrpCompEnd;

    private int newBasketInstrmtMatchSideGrpCompStart;

    private int newBasketInstrmtMatchSideGrpCompCount;

    private int newBasketInstrmtMatchSideGrpCompStride;

    private int newBasketInstrmtMatchSideGrpCompEnd;

    private int oldBasketSideAllocGrpCompStart;

    private int oldBasketSideAllocGrpCompCount;

    private int oldBasketSideAllocGrpCompStride;

    private int oldBasketSideAllocGrpCompEnd;

    private int newBasketSideAllocGrpCompStart;

    private int newBasketSideAllocGrpCompCount;

    private int newBasketSideAllocGrpCompStride;

    private int newBasketSideAllocGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BasketRollRequest() {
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

        at = BASKET_ROOT_PARTY_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noBasketRootPartyGrps();
        stride = BasketRootPartyGrpCompEntry.BYTE_LENGTH;
        basketRootPartyGrpCompStart = (int) at;
        basketRootPartyGrpCompCount = (int) count;
        basketRootPartyGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        basketRootPartyGrpCompEnd = (int) at;

        at = basketRootPartyGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noOldBasketInstrmtMatchSides();
        stride = OldBasketInstrmtMatchSideGrpCompEntry.BYTE_LENGTH;
        oldBasketInstrmtMatchSideGrpCompStart = (int) at;
        oldBasketInstrmtMatchSideGrpCompCount = (int) count;
        oldBasketInstrmtMatchSideGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oldBasketInstrmtMatchSideGrpCompEnd = (int) at;

        at = oldBasketInstrmtMatchSideGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noNewBasketInstrmtMatchSides();
        stride = NewBasketInstrmtMatchSideGrpCompEntry.BYTE_LENGTH;
        newBasketInstrmtMatchSideGrpCompStart = (int) at;
        newBasketInstrmtMatchSideGrpCompCount = (int) count;
        newBasketInstrmtMatchSideGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        newBasketInstrmtMatchSideGrpCompEnd = (int) at;

        at = newBasketInstrmtMatchSideGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noOldBasketSideAlloc();
        stride = OldBasketSideAllocGrpCompEntry.BYTE_LENGTH;
        oldBasketSideAllocGrpCompStart = (int) at;
        oldBasketSideAllocGrpCompCount = (int) count;
        oldBasketSideAllocGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oldBasketSideAllocGrpCompEnd = (int) at;

        at = oldBasketSideAllocGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noNewBasketSideAlloc();
        stride = NewBasketSideAllocGrpCompEntry.BYTE_LENGTH;
        newBasketSideAllocGrpCompStart = (int) at;
        newBasketSideAllocGrpCompCount = (int) count;
        newBasketSideAllocGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        newBasketSideAllocGrpCompEnd = (int) at;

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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Basket Profile Id
     *
     * @return the value
     */
    public long basketProfileId() {
        return Codec.getIntLE(buffer, offset + BASKET_PROFILE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * No Old Basket Side Alloc
     *
     * @return the value
     */
    public int noOldBasketSideAlloc() {
        return Codec.getShortLE(buffer, offset + NO_OLD_BASKET_SIDE_ALLOC_OFFSET) & 0xFFFF;
    }

    /**
     * No New Basket Side Alloc
     *
     * @return the value
     */
    public int noNewBasketSideAlloc() {
        return Codec.getShortLE(buffer, offset + NO_NEW_BASKET_SIDE_ALLOC_OFFSET) & 0xFFFF;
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
     * No Basket Root Party Grps
     *
     * @return the value
     */
    public short noBasketRootPartyGrps() {
        return (short) (buffer.getByte(offset + NO_BASKET_ROOT_PARTY_GRPS_OFFSET) & 0xFF);
    }

    /**
     * No Old Basket Instrmt Match Sides
     *
     * @return the value
     */
    public short noOldBasketInstrmtMatchSides() {
        return (short) (buffer.getByte(offset + NO_OLD_BASKET_INSTRMT_MATCH_SIDES_OFFSET) & 0xFF);
    }

    /**
     * No New Basket Instrmt Match Sides
     *
     * @return the value
     */
    public short noNewBasketInstrmtMatchSides() {
        return (short) (buffer.getByte(offset + NO_NEW_BASKET_INSTRMT_MATCH_SIDES_OFFSET) & 0xFF);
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
     * Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long basketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Basket Exec Id
     *
     * @return the value
     */
    public long basketExecId() {
        return Codec.getIntLE(buffer, offset + BASKET_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oldBasketDataGrpCompTradeReportId() {
        return oldBasketDataGrpCompTradeReportIdView.wrap(buffer, offset + OLD_BASKET_DATA_GRP_COMP_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Maturity Month Year
     *
     * @return the value
     */
    public long oldBasketDataGrpCompMaturityMonthYear() {
        return Codec.getIntLE(buffer, offset + OLD_BASKET_DATA_GRP_COMP_MATURITY_MONTH_YEAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #oldBasketDataGrpCompBasketTradeReportTypeRaw()}
     */
    public BasketTradeReportType oldBasketDataGrpCompBasketTradeReportType() {
        return BasketTradeReportType.get(oldBasketDataGrpCompBasketTradeReportTypeRaw());
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value as it was sent
     */
    public short oldBasketDataGrpCompBasketTradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + OLD_BASKET_DATA_GRP_COMP_BASKET_TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Basket Trade Report Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oldBasketDataGrpCompBasketTradeReportText() {
        return oldBasketDataGrpCompBasketTradeReportTextView.wrap(buffer, offset + OLD_BASKET_DATA_GRP_COMP_BASKET_TRADE_REPORT_TEXT_OFFSET);
    }

    /**
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newBasketDataGrpCompTradeReportId() {
        return newBasketDataGrpCompTradeReportIdView.wrap(buffer, offset + NEW_BASKET_DATA_GRP_COMP_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Maturity Month Year
     *
     * @return the value
     */
    public long newBasketDataGrpCompMaturityMonthYear() {
        return Codec.getIntLE(buffer, offset + NEW_BASKET_DATA_GRP_COMP_MATURITY_MONTH_YEAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #newBasketDataGrpCompBasketTradeReportTypeRaw()}
     */
    public BasketTradeReportType newBasketDataGrpCompBasketTradeReportType() {
        return BasketTradeReportType.get(newBasketDataGrpCompBasketTradeReportTypeRaw());
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value as it was sent
     */
    public short newBasketDataGrpCompBasketTradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + NEW_BASKET_DATA_GRP_COMP_BASKET_TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Basket Trade Report Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newBasketDataGrpCompBasketTradeReportText() {
        return newBasketDataGrpCompBasketTradeReportTextView.wrap(buffer, offset + NEW_BASKET_DATA_GRP_COMP_BASKET_TRADE_REPORT_TEXT_OFFSET);
    }

    /**
     * Basket Root Party Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noBasketRootPartyGrps()} counts
     */
    public BasketRootPartyGrpCompList basketRootPartyGrpComp() {
        return basketRootPartyGrpCompList.wrap(buffer, offset + basketRootPartyGrpCompStart, basketRootPartyGrpCompCount);
    }

    /**
     * Old Basket Instrmt Match Side Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOldBasketInstrmtMatchSides()} counts
     */
    public OldBasketInstrmtMatchSideGrpCompList oldBasketInstrmtMatchSideGrpComp() {
        return oldBasketInstrmtMatchSideGrpCompList.wrap(buffer, offset + oldBasketInstrmtMatchSideGrpCompStart, oldBasketInstrmtMatchSideGrpCompCount);
    }

    /**
     * New Basket Instrmt Match Side Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noNewBasketInstrmtMatchSides()} counts
     */
    public NewBasketInstrmtMatchSideGrpCompList newBasketInstrmtMatchSideGrpComp() {
        return newBasketInstrmtMatchSideGrpCompList.wrap(buffer, offset + newBasketInstrmtMatchSideGrpCompStart, newBasketInstrmtMatchSideGrpCompCount);
    }

    /**
     * Old Basket Side Alloc Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOldBasketSideAlloc()} counts
     */
    public OldBasketSideAllocGrpCompList oldBasketSideAllocGrpComp() {
        return oldBasketSideAllocGrpCompList.wrap(buffer, offset + oldBasketSideAllocGrpCompStart, oldBasketSideAllocGrpCompCount);
    }

    /**
     * New Basket Side Alloc Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noNewBasketSideAlloc()} counts
     */
    public NewBasketSideAllocGrpCompList newBasketSideAllocGrpComp() {
        return newBasketSideAllocGrpCompList.wrap(buffer, offset + newBasketSideAllocGrpCompStart, newBasketSideAllocGrpCompCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", basketProfileId=").append(basketProfileId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        builder.append(", noOldBasketSideAlloc=").append(noOldBasketSideAlloc());
        builder.append(", noNewBasketSideAlloc=").append(noNewBasketSideAlloc());
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        builder.append(", noBasketRootPartyGrps=").append(noBasketRootPartyGrps());
        builder.append(", noOldBasketInstrmtMatchSides=").append(noOldBasketInstrmtMatchSides());
        builder.append(", noNewBasketInstrmtMatchSides=").append(noNewBasketInstrmtMatchSides());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", basketTrdMatchId=").append(Long.toUnsignedString(basketTrdMatchId()));
        builder.append(", basketExecId=").append(basketExecId());
        builder.append(", oldBasketDataGrpCompTradeReportId=").append(oldBasketDataGrpCompTradeReportId());
        builder.append(", oldBasketDataGrpCompMaturityMonthYear=").append(oldBasketDataGrpCompMaturityMonthYear());
        BasketTradeReportType oldBasketDataGrpCompBasketTradeReportType = oldBasketDataGrpCompBasketTradeReportType();
        if (oldBasketDataGrpCompBasketTradeReportType == null) {
            builder.append(", oldBasketDataGrpCompBasketTradeReportType=").append(oldBasketDataGrpCompBasketTradeReportTypeRaw());
        }
        else {
            builder.append(", oldBasketDataGrpCompBasketTradeReportType=").append(oldBasketDataGrpCompBasketTradeReportType.name());
        }
        builder.append(", oldBasketDataGrpCompBasketTradeReportText=").append(oldBasketDataGrpCompBasketTradeReportText());
        builder.append(", newBasketDataGrpCompTradeReportId=").append(newBasketDataGrpCompTradeReportId());
        builder.append(", newBasketDataGrpCompMaturityMonthYear=").append(newBasketDataGrpCompMaturityMonthYear());
        BasketTradeReportType newBasketDataGrpCompBasketTradeReportType = newBasketDataGrpCompBasketTradeReportType();
        if (newBasketDataGrpCompBasketTradeReportType == null) {
            builder.append(", newBasketDataGrpCompBasketTradeReportType=").append(newBasketDataGrpCompBasketTradeReportTypeRaw());
        }
        else {
            builder.append(", newBasketDataGrpCompBasketTradeReportType=").append(newBasketDataGrpCompBasketTradeReportType.name());
        }
        builder.append(", newBasketDataGrpCompBasketTradeReportText=").append(newBasketDataGrpCompBasketTradeReportText());
        builder.append(", basketRootPartyGrpComp=[");
        BasketRootPartyGrpCompList entries = basketRootPartyGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oldBasketInstrmtMatchSideGrpComp=[");
        OldBasketInstrmtMatchSideGrpCompList entries1 = oldBasketInstrmtMatchSideGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", newBasketInstrmtMatchSideGrpComp=[");
        NewBasketInstrmtMatchSideGrpCompList entries2 = newBasketInstrmtMatchSideGrpComp();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oldBasketSideAllocGrpComp=[");
        OldBasketSideAllocGrpCompList entries3 = oldBasketSideAllocGrpComp();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", newBasketSideAllocGrpComp=[");
        NewBasketSideAllocGrpCompList entries4 = newBasketSideAllocGrpComp();
        for (int index = 0; index < entries4.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries4.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
