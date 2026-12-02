package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.types.Message;

/**
 * Represents the QuoteReplaceShortMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever a quote on the book is replaced. The replaced quote has new reference numbers on both sides.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteReplaceShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Replace Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #originalBidReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int ORIGINAL_BID_REFERENCE_NUMBER_DELTA_OFFSET = 4;

    /**
     * Where {@link #bidReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int BID_REFERENCE_NUMBER_DELTA_OFFSET = 8;

    /**
     * Where {@link #originalAskReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int ORIGINAL_ASK_REFERENCE_NUMBER_DELTA_OFFSET = 12;

    /**
     * Where {@link #askReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int ASK_REFERENCE_NUMBER_DELTA_OFFSET = 16;

    /**
     * Where {@link #shortBidPrice()} starts, from the message's start.
     */
    public static final int SHORT_BID_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #shortBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SHORT_BID_PRICE_DECIMALS = 2;

    /**
     * Where {@link #shortBidSize()} starts, from the message's start.
     */
    public static final int SHORT_BID_SIZE_OFFSET = 22;

    /**
     * Where {@link #shortAskPrice()} starts, from the message's start.
     */
    public static final int SHORT_ASK_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #shortAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SHORT_ASK_PRICE_DECIMALS = 2;

    /**
     * Where {@link #shortAskSize()} starts, from the message's start.
     */
    public static final int SHORT_ASK_SIZE_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteReplaceShortMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original bid reference number delta associated with the order being replaced.
     *
     * @return the value
     */
    public long originalBidReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_BID_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The bid reference number delta associated with the new quote.
     *
     * @return the value
     */
    public long bidReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + BID_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original ask reference number delta associated with the order being replaced.
     *
     * @return the value
     */
    public long originalAskReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_ASK_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ask reference number delta associated with the new quote
     *
     * @return the value
     */
    public long askReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + ASK_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * NOTE: When converted to a decimal format, this price is in fixed point format with 3 whole number places followed by 2 decimal digits. The display bid price of the new quote.
     *
     * @return the raw integer, the value times ten to the power of SHORT_BID_PRICE_DECIMALS
     */
    public int shortBidPrice() {
        return Codec.getShortBE(buffer, offset + SHORT_BID_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The bid contracts of the new quote.
     *
     * @return the value
     */
    public int shortBidSize() {
        return Codec.getShortBE(buffer, offset + SHORT_BID_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * The display ask price of the new quote.
     *
     * @return the raw integer, the value times ten to the power of SHORT_ASK_PRICE_DECIMALS
     */
    public int shortAskPrice() {
        return Codec.getShortBE(buffer, offset + SHORT_ASK_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The ask contracts of the new quote.
     *
     * @return the value
     */
    public int shortAskSize() {
        return Codec.getShortBE(buffer, offset + SHORT_ASK_SIZE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", originalBidReferenceNumberDelta=").append(originalBidReferenceNumberDelta());
        builder.append(", bidReferenceNumberDelta=").append(bidReferenceNumberDelta());
        builder.append(", originalAskReferenceNumberDelta=").append(originalAskReferenceNumberDelta());
        builder.append(", askReferenceNumberDelta=").append(askReferenceNumberDelta());
        builder.append(", shortBidPrice=").append(shortBidPrice());
        builder.append(", shortBidSize=").append(shortBidSize());
        builder.append(", shortAskPrice=").append(shortAskPrice());
        builder.append(", shortAskSize=").append(shortAskSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
