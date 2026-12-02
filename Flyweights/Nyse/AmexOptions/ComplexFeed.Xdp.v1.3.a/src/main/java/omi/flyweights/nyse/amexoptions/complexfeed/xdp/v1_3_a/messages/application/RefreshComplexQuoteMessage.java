package omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.enums.QuoteCondition;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.types.Message;

/**
 * Represents the RefreshComplexQuoteMessage message from the ComplexFeed protocol.
 *
 * <p>
 * The Refresh Complex Quote message is sent in the event no quote messages are published for the symbol for 2 consecutive minutes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RefreshComplexQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Refresh Complex Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #complexIndex()} starts, from the message's start.
     */
    public static final int COMPLEX_INDEX_OFFSET = 8;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 16;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 20;

    /**
     * Where {@link #askVolume()} starts, from the message's start.
     */
    public static final int ASK_VOLUME_OFFSET = 24;

    /**
     * Where {@link #bidVolume()} starts, from the message's start.
     */
    public static final int BID_VOLUME_OFFSET = 26;

    /**
     * Where {@link #askCustomerVolume()} starts, from the message's start.
     */
    public static final int ASK_CUSTOMER_VOLUME_OFFSET = 28;

    /**
     * Where {@link #bidCustomerVolume()} starts, from the message's start.
     */
    public static final int BID_CUSTOMER_VOLUME_OFFSET = 30;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RefreshComplexQuoteMessage() {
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
     * The unique ID of the symbol in the Complex Index msg
     *
     * @return the value
     */
    public long complexIndex() {
        return Codec.getIntLE(buffer, offset + COMPLEX_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sequence number of messages for the complex symbol.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best Ask price*. Should be used with the Price Scale Code from the Underlying Index Mapping message.
     *
     * @return the value
     */
    public int askPrice() {
        return Codec.getIntLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Best Bid price*. Should be used with the Price Scale Code from the Underlying Index Mapping message.
     *
     * @return the value
     */
    public int bidPrice() {
        return Codec.getIntLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Total quantity available at the above Ask price.
     *
     * @return the value
     */
    public int askVolume() {
        return Codec.getShortLE(buffer, offset + ASK_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * Total quantity available at the above Bid price.
     *
     * @return the value
     */
    public int bidVolume() {
        return Codec.getShortLE(buffer, offset + BID_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * Total quantity of ‘Customer’ orders available at the above Ask price.
     *
     * @return the value
     */
    public int askCustomerVolume() {
        return Codec.getShortLE(buffer, offset + ASK_CUSTOMER_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * Total quantity of ‘Customer’ orders available at the above Bid price.
     *
     * @return the value
     */
    public int bidCustomerVolume() {
        return Codec.getShortLE(buffer, offset + BID_CUSTOMER_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * QuoteCondition value
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * QuoteCondition value
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", complexIndex=").append(complexIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askVolume=").append(askVolume());
        builder.append(", bidVolume=").append(bidVolume());
        builder.append(", askCustomerVolume=").append(askCustomerVolume());
        builder.append(", bidCustomerVolume=").append(bidCustomerVolume());
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
