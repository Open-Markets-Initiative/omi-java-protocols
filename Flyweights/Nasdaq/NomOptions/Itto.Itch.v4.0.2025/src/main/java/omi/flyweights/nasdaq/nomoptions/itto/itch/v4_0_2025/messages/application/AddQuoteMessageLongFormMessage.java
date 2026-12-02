package omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Codec;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Flyweight;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Message;

/**
 * Represents the AddQuoteMessageLongFormMessage message from the Itto protocol.
 *
 * <p>
 * For bandwidth efficiency reasons, this message can be published in either short or long format.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddQuoteMessageLongFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Quote Message Long Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #bidReferenceNumber()} starts, from the message's start.
     */
    public static final int BID_REFERENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #askReferenceNumber()} starts, from the message's start.
     */
    public static final int ASK_REFERENCE_NUMBER_OFFSET = 16;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 24;

    /**
     * Where {@link #bid()} starts, from the message's start.
     */
    public static final int BID_OFFSET = 28;

    /**
     * The decimal places of {@link #bid()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_DECIMALS = 4;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 32;

    /**
     * Where {@link #ask()} starts, from the message's start.
     */
    public static final int ASK_OFFSET = 36;

    /**
     * The decimal places of {@link #ask()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_DECIMALS = 4;

    /**
     * Where {@link #askSizeLong()} starts, from the message's start.
     */
    public static final int ASK_SIZE_LONG_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddQuoteMessageLongFormMessage() {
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
     * Nasdaq Internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsignedBE(buffer, offset + TIMESTAMP_OFFSET, 6);
    }

    /**
     * The bid reference number associated with the new quote.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidReferenceNumber() {
        return Codec.getLongBE(buffer, offset + BID_REFERENCE_NUMBER_OFFSET);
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
     * Option ID assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display bid price of the new quote.
     *
     * @return the raw integer, the value times ten to the power of BID_DECIMALS
     */
    public long bid() {
        return Codec.getIntBE(buffer, offset + BID_OFFSET) & 0xFFFFFFFFL;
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
     * The display ask price of the new quote.
     *
     * @return the raw integer, the value times ten to the power of ASK_DECIMALS
     */
    public long ask() {
        return Codec.getIntBE(buffer, offset + ASK_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", bidReferenceNumber=").append(Long.toUnsignedString(bidReferenceNumber()));
        builder.append(", askReferenceNumber=").append(Long.toUnsignedString(askReferenceNumber()));
        builder.append(", optionId=").append(optionId());
        builder.append(", bid=").append(bid());
        builder.append(", bidSizeLong=").append(bidSizeLong());
        builder.append(", ask=").append(ask());
        builder.append(", askSizeLong=").append(askSizeLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
