package omi.flyweights.eurex.t7.eti.fbe.v11_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.CompressionAction;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.CompressionStatus;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Message;

/**
 * Represents the TesCompressionRunStatusBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TesCompressionRunStatusBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tes Compression Run Status Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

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
     * Where {@link #compressionId()} starts, from the message's start.
     */
    public static final int COMPRESSION_ID_OFFSET = 34;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 42;

    /**
     * Where {@link #compressionAction()} starts, from the message's start.
     */
    public static final int COMPRESSION_ACTION_OFFSET = 46;

    /**
     * Where {@link #compressionStatus()} starts, from the message's start.
     */
    public static final int COMPRESSION_STATUS_OFFSET = 47;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 48;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TesCompressionRunStatusBroadcast() {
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
     * Compression Action
     *
     * @return the value, or null when the protocol declares none for {@link #compressionActionRaw()}
     */
    public CompressionAction compressionAction() {
        return CompressionAction.get(compressionActionRaw());
    }

    /**
     * Compression Action
     *
     * @return the value as it was sent
     */
    public short compressionActionRaw() {
        return (short) (buffer.getByte(offset + COMPRESSION_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Compression Status
     *
     * @return the value, or null when the protocol declares none for {@link #compressionStatusRaw()}
     */
    public CompressionStatus compressionStatus() {
        return CompressionStatus.get(compressionStatusRaw());
    }

    /**
     * Compression Status
     *
     * @return the value as it was sent
     */
    public short compressionStatusRaw() {
        return (short) (buffer.getByte(offset + COMPRESSION_STATUS_OFFSET) & 0xFF);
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
        builder.append(", compressionId=").append(Long.toUnsignedString(compressionId()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        CompressionAction compressionAction = compressionAction();
        if (compressionAction == null) {
            builder.append(", compressionAction=").append(compressionActionRaw());
        }
        else {
            builder.append(", compressionAction=").append(compressionAction.name());
        }
        CompressionStatus compressionStatus = compressionStatus();
        if (compressionStatus == null) {
            builder.append(", compressionStatus=").append(compressionStatusRaw());
        }
        else {
            builder.append(", compressionStatus=").append(compressionStatus.name());
        }
        TradePublishIndicator tradePublishIndicator = tradePublishIndicator();
        if (tradePublishIndicator == null) {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicatorRaw());
        }
        else {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
