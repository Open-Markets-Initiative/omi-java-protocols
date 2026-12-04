package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.MessageEventSource;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.OptionalEarlyTerminationIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketExecGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketExecGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.TextView;

/**
 * Represents the BasketExecutionBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BasketExecutionBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Basket Execution Broadcast";

    /**
     * The least length of the message in bytes, with no Basket Exec Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 98;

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
     * Where {@link #origBasketTrdMatchId()} starts, from the message's start.
     */
    public static final int ORIG_BASKET_TRD_MATCH_ID_OFFSET = 42;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 50;

    /**
     * Where {@link #basketExecId()} starts, from the message's start.
     */
    public static final int BASKET_EXEC_ID_OFFSET = 58;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 62;

    /**
     * Where {@link #basketProfileId()} starts, from the message's start.
     */
    public static final int BASKET_PROFILE_ID_OFFSET = 66;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 70;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 72;

    /**
     * Where {@link #optionalEarlyTerminationIndicator()} starts, from the message's start.
     */
    public static final int OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET = 73;

    /**
     * Where {@link #noInstrmtMatchSides()} starts, from the message's start.
     */
    public static final int NO_INSTRMT_MATCH_SIDES_OFFSET = 74;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 75;

    /**
     * Where {@link #basketSideTradeReportId()} starts, from the message's start.
     */
    public static final int BASKET_SIDE_TRADE_REPORT_ID_OFFSET = 76;

    /**
     * Where {@link #basketExecGrpComp()} starts, from the message's start.
     */
    public static final int BASKET_EXEC_GRP_COMP_OFFSET = 98;

    private final TextView basketSideTradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final BasketExecGrpCompList basketExecGrpCompList = new BasketExecGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BasketExecutionBroadcast() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Basket Exec Grp Comp entries as {@link #noInstrmtMatchSides()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = BASKET_EXEC_GRP_COMP_OFFSET + (long) noInstrmtMatchSides() * BasketExecGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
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
     * Orig Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origBasketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + ORIG_BASKET_TRD_MATCH_ID_OFFSET);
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
     * No Instrmt Match Sides
     *
     * @return the value
     */
    public short noInstrmtMatchSides() {
        return (short) (buffer.getByte(offset + NO_INSTRMT_MATCH_SIDES_OFFSET) & 0xFF);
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
     * Basket Side Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basketSideTradeReportId() {
        return basketSideTradeReportIdView.wrap(buffer, offset + BASKET_SIDE_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Basket Exec Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noInstrmtMatchSides()} counts
     */
    public BasketExecGrpCompList basketExecGrpComp() {
        return basketExecGrpCompList.wrap(buffer, offset + BASKET_EXEC_GRP_COMP_OFFSET, (int) noInstrmtMatchSides());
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
        builder.append(", origBasketTrdMatchId=").append(Long.toUnsignedString(origBasketTrdMatchId()));
        builder.append(", transactTime=").append(transactTime());
        builder.append(", basketExecId=").append(basketExecId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", basketProfileId=").append(basketProfileId());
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
        OptionalEarlyTerminationIndicator optionalEarlyTerminationIndicator = optionalEarlyTerminationIndicator();
        if (optionalEarlyTerminationIndicator == null) {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicatorRaw());
        }
        else {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicator.name());
        }
        builder.append(", noInstrmtMatchSides=").append(noInstrmtMatchSides());
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        builder.append(", basketSideTradeReportId=").append(basketSideTradeReportId());
        builder.append(", basketExecGrpComp=[");
        BasketExecGrpCompList entries = basketExecGrpComp();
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
