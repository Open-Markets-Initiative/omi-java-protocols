package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.messages.application;

import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.enums.QuoteCondition;
import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.types.Codec;
import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.types.Message;

/**
 * Represents the OptionsQuoteMessage message from the ComplexFeed protocol.
 *
 * <p>
 * Two-sided message providing best bid and offer limits of orders on complex symbols with aggregated volumes at each limit.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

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
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 12;

    /**
     * Where {@link #askVolume()} starts, from the message's start.
     */
    public static final int ASK_VOLUME_OFFSET = 16;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 20;

    /**
     * Where {@link #bidVolume()} starts, from the message's start.
     */
    public static final int BID_VOLUME_OFFSET = 24;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 28;

    /**
     * Where {@link #askCustomerVolume()} starts, from the message's start.
     */
    public static final int ASK_CUSTOMER_VOLUME_OFFSET = 30;

    /**
     * Where {@link #bidCustomerVolume()} starts, from the message's start.
     */
    public static final int BID_CUSTOMER_VOLUME_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsQuoteMessage() {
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
     * The series sequence number.
     *
     * @return the value
     */
    public long seriesSeqNum() {
        return Codec.getIntLE(buffer, offset + SERIES_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Ask price. A positive value is implicit (no sign), a negative value is indicated by a negative sign. Use the Price scale from the Series Index message.
     *
     * @return the value
     */
    public int askPrice() {
        return Codec.getIntLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Total quantity available at the above Ask price
     *
     * @return the value
     */
    public long askVolume() {
        return Codec.getIntLE(buffer, offset + ASK_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Bid price. A positive value is implicit (no sign), a negative value is indicated by a negative sign. Use the Price scale from the Series Index message.
     *
     * @return the value
     */
    public int bidPrice() {
        return Codec.getIntLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Total quantity available at the above Bid price.
     *
     * @return the value
     */
    public long bidVolume() {
        return Codec.getIntLE(buffer, offset + BID_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote condition.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Quote condition.
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Total quantity of customer orders at the Ask price
     *
     * @return the value
     */
    public long askCustomerVolume() {
        return Codec.getIntLE(buffer, offset + ASK_CUSTOMER_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity of customer orders at the Bid price
     *
     * @return the value
     */
    public long bidCustomerVolume() {
        return Codec.getIntLE(buffer, offset + BID_CUSTOMER_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askVolume=").append(askVolume());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidVolume=").append(bidVolume());
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", askCustomerVolume=").append(askCustomerVolume());
        builder.append(", bidCustomerVolume=").append(bidCustomerVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
