package omi.flyweights.eurex.t7.eti.fbe.v10_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.CompressionAction;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.CompressionStatus;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Message;

/**
 * Represents the TesCompressionRunStatusResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TesCompressionRunStatusResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tes Compression Run Status Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #compressionId()} starts, from the message's start.
     */
    public static final int COMPRESSION_ID_OFFSET = 26;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 34;

    /**
     * Where {@link #compressionAction()} starts, from the message's start.
     */
    public static final int COMPRESSION_ACTION_OFFSET = 38;

    /**
     * Where {@link #compressionStatus()} starts, from the message's start.
     */
    public static final int COMPRESSION_STATUS_OFFSET = 39;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TesCompressionRunStatusResponse() {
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
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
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
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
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
