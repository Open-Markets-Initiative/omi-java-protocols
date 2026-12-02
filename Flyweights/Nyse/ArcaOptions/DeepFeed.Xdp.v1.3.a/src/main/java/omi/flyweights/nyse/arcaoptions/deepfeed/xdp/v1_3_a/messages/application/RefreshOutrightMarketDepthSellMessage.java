package omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.enums.QuoteCondition;
import omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.types.Message;

/**
 * Represents the RefreshOutrightMarketDepthSellMessage message from the DeepFeed protocol.
 *
 * <p>
 * The Refresh Market Depth Sell message is sent in the event no Sell Market Depth messages are published for the symbol for 2 consecutive minutes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RefreshOutrightMarketDepthSellMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Refresh Outright Market Depth Sell Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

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
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #firstLevelPrice()} starts, from the message's start.
     */
    public static final int FIRST_LEVEL_PRICE_OFFSET = 16;

    /**
     * Where {@link #secondLevelPrice()} starts, from the message's start.
     */
    public static final int SECOND_LEVEL_PRICE_OFFSET = 20;

    /**
     * Where {@link #thirdLevelPrice()} starts, from the message's start.
     */
    public static final int THIRD_LEVEL_PRICE_OFFSET = 24;

    /**
     * Where {@link #firstVolume()} starts, from the message's start.
     */
    public static final int FIRST_VOLUME_OFFSET = 28;

    /**
     * Where {@link #secondVolume()} starts, from the message's start.
     */
    public static final int SECOND_VOLUME_OFFSET = 30;

    /**
     * Where {@link #thirdVolume()} starts, from the message's start.
     */
    public static final int THIRD_VOLUME_OFFSET = 32;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 34;

    /**
     * Where {@link #firstLevelCustomerVolume()} starts, from the message's start.
     */
    public static final int FIRST_LEVEL_CUSTOMER_VOLUME_OFFSET = 36;

    /**
     * Where {@link #secondLevelCustomerVolume()} starts, from the message's start.
     */
    public static final int SECOND_LEVEL_CUSTOMER_VOLUME_OFFSET = 38;

    /**
     * Where {@link #thirdLevelCustomerVolume()} starts, from the message's start.
     */
    public static final int THIRD_LEVEL_CUSTOMER_VOLUME_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RefreshOutrightMarketDepthSellMessage() {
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
     * The nanosecond offset from the SourceTime.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of the symbol in the Series Index message
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number of messages for the Outright options symbol.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of first buy level
     *
     * @return the value
     */
    public int firstLevelPrice() {
        return Codec.getIntLE(buffer, offset + FIRST_LEVEL_PRICE_OFFSET);
    }

    /**
     * Price of second buy level
     *
     * @return the value
     */
    public int secondLevelPrice() {
        return Codec.getIntLE(buffer, offset + SECOND_LEVEL_PRICE_OFFSET);
    }

    /**
     * Price of third buy level
     *
     * @return the value
     */
    public int thirdLevelPrice() {
        return Codec.getIntLE(buffer, offset + THIRD_LEVEL_PRICE_OFFSET);
    }

    /**
     * Total volume at First price level
     *
     * @return the value
     */
    public int firstVolume() {
        return Codec.getShortLE(buffer, offset + FIRST_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * Total volume at Second price level
     *
     * @return the value
     */
    public int secondVolume() {
        return Codec.getShortLE(buffer, offset + SECOND_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * Total volume at Third price level
     *
     * @return the value
     */
    public int thirdVolume() {
        return Codec.getShortLE(buffer, offset + THIRD_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * QuoteCondition values
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * QuoteCondition values
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Total volume of customer orders at the first level
     *
     * @return the value
     */
    public int firstLevelCustomerVolume() {
        return Codec.getShortLE(buffer, offset + FIRST_LEVEL_CUSTOMER_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * Total volume of customer orders at the second level
     *
     * @return the value
     */
    public int secondLevelCustomerVolume() {
        return Codec.getShortLE(buffer, offset + SECOND_LEVEL_CUSTOMER_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * Total volume of customer orders at the third level
     *
     * @return the value
     */
    public int thirdLevelCustomerVolume() {
        return Codec.getShortLE(buffer, offset + THIRD_LEVEL_CUSTOMER_VOLUME_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", firstLevelPrice=").append(firstLevelPrice());
        builder.append(", secondLevelPrice=").append(secondLevelPrice());
        builder.append(", thirdLevelPrice=").append(thirdLevelPrice());
        builder.append(", firstVolume=").append(firstVolume());
        builder.append(", secondVolume=").append(secondVolume());
        builder.append(", thirdVolume=").append(thirdVolume());
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", firstLevelCustomerVolume=").append(firstLevelCustomerVolume());
        builder.append(", secondLevelCustomerVolume=").append(secondLevelCustomerVolume());
        builder.append(", thirdLevelCustomerVolume=").append(thirdLevelCustomerVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
