package omi.flyweights.nyse.nyseequities.bbo.pillar.v2_5_b.messages.application;

import omi.flyweights.nyse.nyseequities.bbo.pillar.v2_5_b.enums.QuoteCondition;
import omi.flyweights.nyse.nyseequities.bbo.pillar.v2_5_b.enums.RpiIndicator;
import omi.flyweights.nyse.nyseequities.bbo.pillar.v2_5_b.types.Codec;
import omi.flyweights.nyse.nyseequities.bbo.pillar.v2_5_b.types.Flyweight;
import omi.flyweights.nyse.nyseequities.bbo.pillar.v2_5_b.types.Message;

/**
 * Represents the QuoteMessage message from the Bbo protocol.
 *
 * <p>
 * A quote message is sent when any event results in a new top of book value on either side of the market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 0;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 4;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 8;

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
     * Where {@link #rpiIndicator()} starts, from the message's start.
     */
    public static final int RPI_INDICATOR_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteMessage() {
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
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved for future use. Ignore any content. This usage will become standard across all products in future releases.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Ask price. Use the Price scale from the Symbol Index message.
     *
     * @return the value
     */
    public long askPrice() {
        return Codec.getIntLE(buffer, offset + ASK_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregate round lot size at the ask price, in shares.
     *
     * @return the value
     */
    public long askVolume() {
        return Codec.getIntLE(buffer, offset + ASK_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Bid price. Use the Price scale from the Symbol Index message.
     *
     * @return the value
     */
    public long bidPrice() {
        return Codec.getIntLE(buffer, offset + BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The aggregate round lot size at the bid price, in shares.
     *
     * @return the value
     */
    public long bidVolume() {
        return Codec.getIntLE(buffer, offset + BID_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote condition values. For markets other than NYSE, only condition R is applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Quote condition values. For markets other than NYSE, only condition R is applicable.
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * The side(s) where Retail Price Indication orders (RPI orders) exist.
     *
     * @return the value, or null when the protocol declares none for {@link #rpiIndicatorRaw()}
     */
    public RpiIndicator rpiIndicator() {
        return RpiIndicator.get(rpiIndicatorRaw());
    }

    /**
     * The side(s) where Retail Price Indication orders (RPI orders) exist.
     *
     * @return the value as it was sent
     */
    public char rpiIndicatorRaw() {
        return (char) (buffer.getByte(offset + RPI_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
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
        RpiIndicator rpiIndicator = rpiIndicator();
        if (rpiIndicator == null) {
            builder.append(", rpiIndicator=").append(rpiIndicatorRaw());
        }
        else {
            builder.append(", rpiIndicator=").append(rpiIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
