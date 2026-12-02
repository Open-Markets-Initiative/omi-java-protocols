package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application;

import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Message;

/**
 * Represents the QuoteReplaceMessageShortForm message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever a quote on the book is replaced. The replaced quote has new sequence numbers on both sides. These new sequence numbers replace the prior sequence numbers on the quote.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteReplaceMessageShortForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Replace Message Short Form";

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
     * Where {@link #askReferenceDeltaNumber()} starts, from the message's start.
     */
    public static final int ASK_REFERENCE_DELTA_NUMBER_OFFSET = 16;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 2;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 22;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 2;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteReplaceMessageShortForm() {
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
     * Nanoseconds portion of timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original bid reference number delta that is replaced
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
     * The original ask reference number delta that is replaced
     *
     * @return the value
     */
    public long originalAskReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_ASK_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ask reference number delta associated with the replaced quote
     *
     * @return the value
     */
    public long askReferenceDeltaNumber() {
        return Codec.getIntBE(buffer, offset + ASK_REFERENCE_DELTA_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display bid price of the new quote. NOTE: When converted to a decimal format, this price is in fixed point format with 3 whole number places followed by 2 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public int bidPrice() {
        return Codec.getShortBE(buffer, offset + BID_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The bid contracts of the new quote.
     *
     * @return the value
     */
    public int bidSize() {
        return Codec.getShortBE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * The display ask price of the new quote. NOTE: When converted to a decimal format, this price is in fixed point format with 3 whole number places followed by 2 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public int askPrice() {
        return Codec.getShortBE(buffer, offset + ASK_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The ask contracts of the new quote.
     *
     * @return the value
     */
    public int askSize() {
        return Codec.getShortBE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", originalBidReferenceNumberDelta=").append(originalBidReferenceNumberDelta());
        builder.append(", bidReferenceNumberDelta=").append(bidReferenceNumberDelta());
        builder.append(", originalAskReferenceNumberDelta=").append(originalAskReferenceNumberDelta());
        builder.append(", askReferenceDeltaNumber=").append(askReferenceDeltaNumber());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askSize=").append(askSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
