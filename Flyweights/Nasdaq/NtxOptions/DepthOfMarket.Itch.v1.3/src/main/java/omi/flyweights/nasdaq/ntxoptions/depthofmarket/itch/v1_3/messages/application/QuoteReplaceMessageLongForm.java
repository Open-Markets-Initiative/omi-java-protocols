package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application;

import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Message;

/**
 * Represents the QuoteReplaceMessageLongForm message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever a quote on the book is replaced. The replaced quote has new sequence numbers on both sides. These new sequence numbers replace the prior sequence numbers on the quote.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteReplaceMessageLongForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Replace Message Long Form";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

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
     * Where {@link #bidPriceLong()} starts, from the message's start.
     */
    public static final int BID_PRICE_LONG_OFFSET = 20;

    /**
     * The decimal places of {@link #bidPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 24;

    /**
     * Where {@link #askPriceLong()} starts, from the message's start.
     */
    public static final int ASK_PRICE_LONG_OFFSET = 28;

    /**
     * The decimal places of {@link #askPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #askSizeLong()} starts, from the message's start.
     */
    public static final int ASK_SIZE_LONG_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteReplaceMessageLongForm() {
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
     * The display bid price of the replaced quote.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_LONG_DECIMALS
     */
    public long bidPriceLong() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The bid contracts of the new quote.
     *
     * @return the value
     */
    public long bidSizeLong() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display ask price of the replaced quote.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_LONG_DECIMALS
     */
    public long askPriceLong() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ask contracts of the new quote.
     *
     * @return the value
     */
    public long askSizeLong() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", originalBidReferenceNumberDelta=").append(originalBidReferenceNumberDelta());
        builder.append(", bidReferenceNumberDelta=").append(bidReferenceNumberDelta());
        builder.append(", originalAskReferenceNumberDelta=").append(originalAskReferenceNumberDelta());
        builder.append(", askReferenceDeltaNumber=").append(askReferenceDeltaNumber());
        builder.append(", bidPriceLong=").append(bidPriceLong());
        builder.append(", bidSizeLong=").append(bidSizeLong());
        builder.append(", askPriceLong=").append(askPriceLong());
        builder.append(", askSizeLong=").append(askSizeLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
