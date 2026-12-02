package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.messages.application;

import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Codec;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.types.Message;

/**
 * Represents the OptionsTradeCancelMessage message from the DeepFeed protocol.
 *
 * <p>
 * In the event that an earlier trade has been reported in error, an Options Trade Cancel message is published.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsTradeCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Trade Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 0;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 4;

    /**
     * Where {@link #seriesSeqNum()} starts, from the message's start.
     */
    public static final int SERIES_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsTradeCancelMessage() {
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
     * The nanosecond offset from the SourceTime
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this series for all products within this market
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this message in the sequence of messages published for this specific series
     *
     * @return the value
     */
    public long seriesSeqNum() {
        return Codec.getIntLE(buffer, offset + SERIES_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique ID assigned by the matching engine to this execution. Used by any subsequent Trade Cancel message to identify this execution. Can be matched to the Deal ID field in the gateway Execution Report.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        builder.append(", tradeId=").append(tradeId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
