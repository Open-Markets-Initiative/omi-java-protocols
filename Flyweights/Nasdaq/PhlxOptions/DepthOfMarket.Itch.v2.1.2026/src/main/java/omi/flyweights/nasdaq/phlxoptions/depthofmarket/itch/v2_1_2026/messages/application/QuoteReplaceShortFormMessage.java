package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v2_1_2026.types.Message;

/**
 * Represents the QuoteReplaceShortFormMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever a quote on the book is replaced.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteReplaceShortFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Replace Short Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #originalBidReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_BID_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #bidReferenceNumber()} starts, from the message's start.
     */
    public static final int BID_REFERENCE_NUMBER_OFFSET = 22;

    /**
     * Where {@link #originalAskReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_ASK_REFERENCE_NUMBER_OFFSET = 30;

    /**
     * Where {@link #askReferenceNumber()} starts, from the message's start.
     */
    public static final int ASK_REFERENCE_NUMBER_OFFSET = 38;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 46;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidSizeShort()} starts, from the message's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 48;

    /**
     * Where {@link #askPriceShort()} starts, from the message's start.
     */
    public static final int ASK_PRICE_SHORT_OFFSET = 50;

    /**
     * The decimal places of {@link #askPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askSizeShort()} starts, from the message's start.
     */
    public static final int ASK_SIZE_SHORT_OFFSET = 52;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteReplaceShortFormMessage() {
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
     * Internal system tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Integer ID of the option, as defined in the Options Directory Message.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original bid reference number associated with the order being replaced.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalBidReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_BID_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The bid reference number associated with the new quote
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidReferenceNumber() {
        return Codec.getLongBE(buffer, offset + BID_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The original ask reference number that is replaced
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalAskReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_ASK_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The ask reference number associated with the new quote
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long askReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ASK_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The display bid price of the new quote.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public int bidPriceShort() {
        return Codec.getShortBE(buffer, offset + BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * The bid quantity of the new quote.
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortBE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * The display ask price of the new quote.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS
     */
    public int askPriceShort() {
        return Codec.getShortBE(buffer, offset + ASK_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * The ask quantity of the new quote.
     *
     * @return the value
     */
    public int askSizeShort() {
        return Codec.getShortBE(buffer, offset + ASK_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", originalBidReferenceNumber=").append(Long.toUnsignedString(originalBidReferenceNumber()));
        builder.append(", bidReferenceNumber=").append(Long.toUnsignedString(bidReferenceNumber()));
        builder.append(", originalAskReferenceNumber=").append(Long.toUnsignedString(originalAskReferenceNumber()));
        builder.append(", askReferenceNumber=").append(Long.toUnsignedString(askReferenceNumber()));
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", askPriceShort=").append(askPriceShort());
        builder.append(", askSizeShort=").append(askSizeShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
