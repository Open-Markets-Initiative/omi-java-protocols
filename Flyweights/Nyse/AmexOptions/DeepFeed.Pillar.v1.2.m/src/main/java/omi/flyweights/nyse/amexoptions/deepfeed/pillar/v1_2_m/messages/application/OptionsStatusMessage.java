package omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.messages.application;

import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.enums.OptionsStatusHaltCondition;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.enums.OptionsStatusMarketState;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.enums.SeriesStatus;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.types.Codec;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.types.Flyweight;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_m.types.Message;

/**
 * Represents the OptionsStatusMessage message from the DeepFeed protocol.
 *
 * <p>
 * Informs clients of changes in the status of a specific option outright series and complex series, such as Trading Halts.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 8;

    /**
     * Where {@link #seriesSeqNum()} starts, from the message's start.
     */
    public static final int SERIES_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #seriesStatus()} starts, from the message's start.
     */
    public static final int SERIES_STATUS_OFFSET = 16;

    /**
     * Where {@link #optionsStatusMarketState()} starts, from the message's start.
     */
    public static final int OPTIONS_STATUS_MARKET_STATE_OFFSET = 17;

    /**
     * Where {@link #optionsStatusHaltCondition()} starts, from the message's start.
     */
    public static final int OPTIONS_STATUS_HALT_CONDITION_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsStatusMessage() {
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
     * The time when this msg was generated in the order book, in seconds since Jan 1, 1970 00:00:00 UTC.
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset (UTC Time) from the Time Reference message.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this series within this market.
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The sequence number of this message in the set of all messages for this series
     *
     * @return the value
     */
    public long seriesSeqNum() {
        return Codec.getIntLE(buffer, offset + SERIES_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The new status that this series is transitioning to.
     *
     * @return the value, or null when the protocol declares none for {@link #seriesStatusRaw()}
     */
    public SeriesStatus seriesStatus() {
        return SeriesStatus.get(seriesStatusRaw());
    }

    /**
     * The new status that this series is transitioning to.
     *
     * @return the value as it was sent
     */
    public char seriesStatusRaw() {
        return (char) (buffer.getByte(offset + SERIES_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The current Market State.
     *
     * @return the value, or null when the protocol declares none for {@link #optionsStatusMarketStateRaw()}
     */
    public OptionsStatusMarketState optionsStatusMarketState() {
        return OptionsStatusMarketState.get(optionsStatusMarketStateRaw());
    }

    /**
     * The current Market State.
     *
     * @return the value as it was sent
     */
    public char optionsStatusMarketStateRaw() {
        return (char) (buffer.getByte(offset + OPTIONS_STATUS_MARKET_STATE_OFFSET) & 0xFF);
    }

    /**
     * Halt condition for option series.
     *
     * @return the value, or null when the protocol declares none for {@link #optionsStatusHaltConditionRaw()}
     */
    public OptionsStatusHaltCondition optionsStatusHaltCondition() {
        return OptionsStatusHaltCondition.get(optionsStatusHaltConditionRaw());
    }

    /**
     * Halt condition for option series.
     *
     * @return the value as it was sent
     */
    public char optionsStatusHaltConditionRaw() {
        return (char) (buffer.getByte(offset + OPTIONS_STATUS_HALT_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        SeriesStatus seriesStatus = seriesStatus();
        if (seriesStatus == null) {
            builder.append(", seriesStatus=").append(seriesStatusRaw());
        }
        else {
            builder.append(", seriesStatus=").append(seriesStatus.name());
        }
        OptionsStatusMarketState optionsStatusMarketState = optionsStatusMarketState();
        if (optionsStatusMarketState == null) {
            builder.append(", optionsStatusMarketState=").append(optionsStatusMarketStateRaw());
        }
        else {
            builder.append(", optionsStatusMarketState=").append(optionsStatusMarketState.name());
        }
        OptionsStatusHaltCondition optionsStatusHaltCondition = optionsStatusHaltCondition();
        if (optionsStatusHaltCondition == null) {
            builder.append(", optionsStatusHaltCondition=").append(optionsStatusHaltConditionRaw());
        }
        else {
            builder.append(", optionsStatusHaltCondition=").append(optionsStatusHaltCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
