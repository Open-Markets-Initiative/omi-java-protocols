package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.BasketAnonymity;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.BasketTradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.OptionalEarlyTerminationIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketRootPartyGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketRootPartyGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketSideAllocGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketSideAllocGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.InstrmtMatchSideGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.InstrmtMatchSideGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.TextView;

/**
 * Represents the EnterBasketTradeRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnterBasketTradeRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enter Basket Trade Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 82;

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
     * Where {@link #maturityMonthYear()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_OFFSET = 22;

    /**
     * Where {@link #basketProfileId()} starts, from the message's start.
     */
    public static final int BASKET_PROFILE_ID_OFFSET = 26;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 30;

    /**
     * Where {@link #noBasketSideAlloc()} starts, from the message's start.
     */
    public static final int NO_BASKET_SIDE_ALLOC_OFFSET = 32;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 34;

    /**
     * Where {@link #basketTradeReportType()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_REPORT_TYPE_OFFSET = 35;

    /**
     * Where {@link #optionalEarlyTerminationIndicator()} starts, from the message's start.
     */
    public static final int OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET = 36;

    /**
     * Where {@link #noBasketRootPartyGrps()} starts, from the message's start.
     */
    public static final int NO_BASKET_ROOT_PARTY_GRPS_OFFSET = 37;

    /**
     * Where {@link #noInstrmtMatchSides()} starts, from the message's start.
     */
    public static final int NO_INSTRMT_MATCH_SIDES_OFFSET = 38;

    /**
     * Where {@link #basketAnonymity()} starts, from the message's start.
     */
    public static final int BASKET_ANONYMITY_OFFSET = 39;

    /**
     * Where {@link #basketTradeReportText()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_REPORT_TEXT_OFFSET = 40;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 60;

    /**
     * Where {@link #basketRootPartyGrpComp()} starts, from the message's start.
     */
    public static final int BASKET_ROOT_PARTY_GRP_COMP_OFFSET = 82;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView basketTradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final BasketRootPartyGrpCompList basketRootPartyGrpCompList = new BasketRootPartyGrpCompList();

    private final InstrmtMatchSideGrpCompList instrmtMatchSideGrpCompList = new InstrmtMatchSideGrpCompList();

    private final BasketSideAllocGrpCompList basketSideAllocGrpCompList = new BasketSideAllocGrpCompList();

    private int basketRootPartyGrpCompStart;

    private int basketRootPartyGrpCompCount;

    private int basketRootPartyGrpCompStride;

    private int basketRootPartyGrpCompEnd;

    private int instrmtMatchSideGrpCompStart;

    private int instrmtMatchSideGrpCompCount;

    private int instrmtMatchSideGrpCompStride;

    private int instrmtMatchSideGrpCompEnd;

    private int basketSideAllocGrpCompStart;

    private int basketSideAllocGrpCompCount;

    private int basketSideAllocGrpCompStride;

    private int basketSideAllocGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnterBasketTradeRequest() {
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
        count = noInstrmtMatchSides();
        stride = InstrmtMatchSideGrpCompEntry.BYTE_LENGTH;
        instrmtMatchSideGrpCompStart = (int) at;
        instrmtMatchSideGrpCompCount = (int) count;
        instrmtMatchSideGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrmtMatchSideGrpCompEnd = (int) at;

        at = instrmtMatchSideGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noBasketSideAlloc();
        stride = BasketSideAllocGrpCompEntry.BYTE_LENGTH;
        basketSideAllocGrpCompStart = (int) at;
        basketSideAllocGrpCompCount = (int) count;
        basketSideAllocGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        basketSideAllocGrpCompEnd = (int) at;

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
     * Maturity Month Year
     *
     * @return the value
     */
    public long maturityMonthYear() {
        return Codec.getIntLE(buffer, offset + MATURITY_MONTH_YEAR_OFFSET) & 0xFFFFFFFFL;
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
     * No Basket Side Alloc
     *
     * @return the value
     */
    public int noBasketSideAlloc() {
        return Codec.getShortLE(buffer, offset + NO_BASKET_SIDE_ALLOC_OFFSET) & 0xFFFF;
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
     * Basket Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #basketTradeReportTypeRaw()}
     */
    public BasketTradeReportType basketTradeReportType() {
        return BasketTradeReportType.get(basketTradeReportTypeRaw());
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value as it was sent
     */
    public short basketTradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + BASKET_TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #optionalEarlyTerminationIndicatorRaw()}
     */
    public OptionalEarlyTerminationIndicator optionalEarlyTerminationIndicator() {
        return OptionalEarlyTerminationIndicator.get(optionalEarlyTerminationIndicatorRaw());
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value as it was sent
     */
    public short optionalEarlyTerminationIndicatorRaw() {
        return (short) (buffer.getByte(offset + OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET) & 0xFF);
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
     * No Instrmt Match Sides
     *
     * @return the value
     */
    public short noInstrmtMatchSides() {
        return (short) (buffer.getByte(offset + NO_INSTRMT_MATCH_SIDES_OFFSET) & 0xFF);
    }

    /**
     * Basket Anonymity
     *
     * @return the value, or null when the protocol declares none for {@link #basketAnonymityRaw()}
     */
    public BasketAnonymity basketAnonymity() {
        return BasketAnonymity.get(basketAnonymityRaw());
    }

    /**
     * Basket Anonymity
     *
     * @return the value as it was sent
     */
    public short basketAnonymityRaw() {
        return (short) (buffer.getByte(offset + BASKET_ANONYMITY_OFFSET) & 0xFF);
    }

    /**
     * Basket Trade Report Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basketTradeReportText() {
        return basketTradeReportTextView.wrap(buffer, offset + BASKET_TRADE_REPORT_TEXT_OFFSET);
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
     * Instrmt Match Side Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noInstrmtMatchSides()} counts
     */
    public InstrmtMatchSideGrpCompList instrmtMatchSideGrpComp() {
        return instrmtMatchSideGrpCompList.wrap(buffer, offset + instrmtMatchSideGrpCompStart, instrmtMatchSideGrpCompCount);
    }

    /**
     * Basket Side Alloc Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noBasketSideAlloc()} counts
     */
    public BasketSideAllocGrpCompList basketSideAllocGrpComp() {
        return basketSideAllocGrpCompList.wrap(buffer, offset + basketSideAllocGrpCompStart, basketSideAllocGrpCompCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", maturityMonthYear=").append(maturityMonthYear());
        builder.append(", basketProfileId=").append(basketProfileId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        builder.append(", noBasketSideAlloc=").append(noBasketSideAlloc());
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        BasketTradeReportType basketTradeReportType = basketTradeReportType();
        if (basketTradeReportType == null) {
            builder.append(", basketTradeReportType=").append(basketTradeReportTypeRaw());
        }
        else {
            builder.append(", basketTradeReportType=").append(basketTradeReportType.name());
        }
        OptionalEarlyTerminationIndicator optionalEarlyTerminationIndicator = optionalEarlyTerminationIndicator();
        if (optionalEarlyTerminationIndicator == null) {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicatorRaw());
        }
        else {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicator.name());
        }
        builder.append(", noBasketRootPartyGrps=").append(noBasketRootPartyGrps());
        builder.append(", noInstrmtMatchSides=").append(noInstrmtMatchSides());
        BasketAnonymity basketAnonymity = basketAnonymity();
        if (basketAnonymity == null) {
            builder.append(", basketAnonymity=").append(basketAnonymityRaw());
        }
        else {
            builder.append(", basketAnonymity=").append(basketAnonymity.name());
        }
        builder.append(", basketTradeReportText=").append(basketTradeReportText());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", basketRootPartyGrpComp=[");
        BasketRootPartyGrpCompList entries = basketRootPartyGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrmtMatchSideGrpComp=[");
        InstrmtMatchSideGrpCompList entries1 = instrmtMatchSideGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", basketSideAllocGrpComp=[");
        BasketSideAllocGrpCompList entries2 = basketSideAllocGrpComp();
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
