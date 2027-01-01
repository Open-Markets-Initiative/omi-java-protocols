package omi.flyweights.eurex.t7.eti.fbe.v13_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.BasketAnonymity;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.BasketTradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.MessageEventSource;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.OptionalEarlyTerminationIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.BasketRootPartyGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.BasketRootPartyGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.BasketSideAllocGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.BasketSideAllocGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.InstrmtMatchSideGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.InstrmtMatchSideGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.TextView;

/**
 * Represents the BasketBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BasketBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Basket Broadcast";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 122;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 24;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 25;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 26;

    /**
     * Where {@link #basketTrdMatchId()} starts, from the message's start.
     */
    public static final int BASKET_TRD_MATCH_ID_OFFSET = 34;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 42;

    /**
     * Where {@link #basketExecId()} starts, from the message's start.
     */
    public static final int BASKET_EXEC_ID_OFFSET = 50;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 54;

    /**
     * Where {@link #maturityMonthYear()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_OFFSET = 58;

    /**
     * Where {@link #basketProfileId()} starts, from the message's start.
     */
    public static final int BASKET_PROFILE_ID_OFFSET = 62;

    /**
     * Where {@link #noBasketSideAlloc()} starts, from the message's start.
     */
    public static final int NO_BASKET_SIDE_ALLOC_OFFSET = 66;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 68;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 70;

    /**
     * Where {@link #basketTradeReportType()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_REPORT_TYPE_OFFSET = 71;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 72;

    /**
     * Where {@link #noBasketRootPartyGrpsBc()} starts, from the message's start.
     */
    public static final int NO_BASKET_ROOT_PARTY_GRPS_BC_OFFSET = 73;

    /**
     * Where {@link #noInstrmtMatchSides()} starts, from the message's start.
     */
    public static final int NO_INSTRMT_MATCH_SIDES_OFFSET = 74;

    /**
     * Where {@link #basketAnonymity()} starts, from the message's start.
     */
    public static final int BASKET_ANONYMITY_OFFSET = 75;

    /**
     * Where {@link #optionalEarlyTerminationIndicator()} starts, from the message's start.
     */
    public static final int OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET = 76;

    /**
     * Where {@link #basketTradeReportText()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_REPORT_TEXT_OFFSET = 77;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 97;

    /**
     * Where {@link #basketRootPartyGrpComp()} starts, from the message's start.
     */
    public static final int BASKET_ROOT_PARTY_GRP_COMP_OFFSET = 122;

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
    public BasketBroadcast() {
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
        count = noBasketRootPartyGrpsBc();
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
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Appl Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Appl Sub Id
     *
     * @return the value
     */
    public long applSubId() {
        return Codec.getIntLE(buffer, offset + APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appl Resend Flag
     *
     * @return the value, or null when the protocol declares none for {@link #applResendFlagRaw()}
     */
    public ApplResendFlag applResendFlag() {
        return ApplResendFlag.get(applResendFlagRaw());
    }

    /**
     * Appl Resend Flag
     *
     * @return the value as it was sent
     */
    public short applResendFlagRaw() {
        return (short) (buffer.getByte(offset + APPL_RESEND_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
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
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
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
     * No Basket Side Alloc
     *
     * @return the value
     */
    public int noBasketSideAlloc() {
        return Codec.getShortLE(buffer, offset + NO_BASKET_SIDE_ALLOC_OFFSET) & 0xFFFF;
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
     * Message Event Source
     *
     * @return the value, or null when the protocol declares none for {@link #messageEventSourceRaw()}
     */
    public MessageEventSource messageEventSource() {
        return MessageEventSource.get(messageEventSourceRaw());
    }

    /**
     * Message Event Source
     *
     * @return the value as it was sent
     */
    public char messageEventSourceRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_EVENT_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * No Basket Root Party Grps Bc
     *
     * @return the value
     */
    public short noBasketRootPartyGrpsBc() {
        return (short) (buffer.getByte(offset + NO_BASKET_ROOT_PARTY_GRPS_BC_OFFSET) & 0xFF);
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
     * @return the entries, as many as {@link #noBasketRootPartyGrpsBc()} counts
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
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSeqNum=").append(Long.toUnsignedString(applSeqNum()));
        builder.append(", applSubId=").append(applSubId());
        builder.append(", partitionId=").append(partitionId());
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", basketTrdMatchId=").append(Long.toUnsignedString(basketTrdMatchId()));
        builder.append(", transactTime=").append(transactTime());
        builder.append(", basketExecId=").append(basketExecId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", maturityMonthYear=").append(maturityMonthYear());
        builder.append(", basketProfileId=").append(basketProfileId());
        builder.append(", noBasketSideAlloc=").append(noBasketSideAlloc());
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
        BasketTradeReportType basketTradeReportType = basketTradeReportType();
        if (basketTradeReportType == null) {
            builder.append(", basketTradeReportType=").append(basketTradeReportTypeRaw());
        }
        else {
            builder.append(", basketTradeReportType=").append(basketTradeReportType.name());
        }
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        builder.append(", noBasketRootPartyGrpsBc=").append(noBasketRootPartyGrpsBc());
        builder.append(", noInstrmtMatchSides=").append(noInstrmtMatchSides());
        BasketAnonymity basketAnonymity = basketAnonymity();
        if (basketAnonymity == null) {
            builder.append(", basketAnonymity=").append(basketAnonymityRaw());
        }
        else {
            builder.append(", basketAnonymity=").append(basketAnonymity.name());
        }
        OptionalEarlyTerminationIndicator optionalEarlyTerminationIndicator = optionalEarlyTerminationIndicator();
        if (optionalEarlyTerminationIndicator == null) {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicatorRaw());
        }
        else {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicator.name());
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
