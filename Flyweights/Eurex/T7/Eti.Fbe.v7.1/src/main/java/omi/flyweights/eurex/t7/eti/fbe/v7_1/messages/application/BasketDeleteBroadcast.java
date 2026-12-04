package omi.flyweights.eurex.t7.eti.fbe.v7_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v7_1.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.enums.DeleteReason;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.enums.MessageEventSource;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v7_1.types.TextView;

/**
 * Represents the BasketDeleteBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BasketDeleteBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Basket Delete Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 122;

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
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 50;

    /**
     * Where {@link #basketExecId()} starts, from the message's start.
     */
    public static final int BASKET_EXEC_ID_OFFSET = 54;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 58;

    /**
     * Where {@link #deleteReason()} starts, from the message's start.
     */
    public static final int DELETE_REASON_OFFSET = 60;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 61;

    /**
     * Where {@link #basketTradeReportText()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_REPORT_TEXT_OFFSET = 62;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 82;

    /**
     * Where {@link #basketSideTradeReportId()} starts, from the message's start.
     */
    public static final int BASKET_SIDE_TRADE_REPORT_ID_OFFSET = 102;

    private final TextView basketTradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView basketSideTradeReportIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BasketDeleteBroadcast() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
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
     * Delete Reason
     *
     * @return the value, or null when the protocol declares none for {@link #deleteReasonRaw()}
     */
    public DeleteReason deleteReason() {
        return DeleteReason.get(deleteReasonRaw());
    }

    /**
     * Delete Reason
     *
     * @return the value as it was sent
     */
    public short deleteReasonRaw() {
        return (short) (buffer.getByte(offset + DELETE_REASON_OFFSET) & 0xFF);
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
     * Basket Side Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basketSideTradeReportId() {
        return basketSideTradeReportIdView.wrap(buffer, offset + BASKET_SIDE_TRADE_REPORT_ID_OFFSET);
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
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", basketExecId=").append(basketExecId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        DeleteReason deleteReason = deleteReason();
        if (deleteReason == null) {
            builder.append(", deleteReason=").append(deleteReasonRaw());
        }
        else {
            builder.append(", deleteReason=").append(deleteReason.name());
        }
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        builder.append(", basketTradeReportText=").append(basketTradeReportText());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", basketSideTradeReportId=").append(basketSideTradeReportId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
