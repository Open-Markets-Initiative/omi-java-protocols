package omi.flyweights.eurex.t7.eti.fbe.v10_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.DeleteReason;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.MessageEventSource;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.TrdRptStatus;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.TextView;

/**
 * Represents the TesDeleteBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TesDeleteBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tes Delete Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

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
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 34;

    /**
     * Where {@link #compressionId()} starts, from the message's start.
     */
    public static final int COMPRESSION_ID_OFFSET = 42;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 50;

    /**
     * Where {@link #packageId()} starts, from the message's start.
     */
    public static final int PACKAGE_ID_OFFSET = 54;

    /**
     * Where {@link #tesExecId()} starts, from the message's start.
     */
    public static final int TES_EXEC_ID_OFFSET = 58;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 62;

    /**
     * Where {@link #deleteReason()} starts, from the message's start.
     */
    public static final int DELETE_REASON_OFFSET = 64;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 65;

    /**
     * Where {@link #trdRptStatus()} starts, from the message's start.
     */
    public static final int TRD_RPT_STATUS_OFFSET = 66;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 67;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 68;

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TesDeleteBroadcast() {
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
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Compression Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long compressionId() {
        return Codec.getLongLE(buffer, offset + COMPRESSION_ID_OFFSET);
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
     * Trd Rpt Status
     *
     * @return the value, or null when the protocol declares none for {@link #trdRptStatusRaw()}
     */
    public TrdRptStatus trdRptStatus() {
        return TrdRptStatus.get(trdRptStatusRaw());
    }

    /**
     * Trd Rpt Status
     *
     * @return the value as it was sent
     */
    public short trdRptStatusRaw() {
        return (short) (buffer.getByte(offset + TRD_RPT_STATUS_OFFSET) & 0xFF);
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
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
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
        builder.append(", transactTime=").append(transactTime());
        builder.append(", compressionId=").append(Long.toUnsignedString(compressionId()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", packageId=").append(packageId());
        builder.append(", tesExecId=").append(tesExecId());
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
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        TrdRptStatus trdRptStatus = trdRptStatus();
        if (trdRptStatus == null) {
            builder.append(", trdRptStatus=").append(trdRptStatusRaw());
        }
        else {
            builder.append(", trdRptStatus=").append(trdRptStatus.name());
        }
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        builder.append(", tradeReportId=").append(tradeReportId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
