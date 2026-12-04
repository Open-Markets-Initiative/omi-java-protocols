package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.messages.application;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Codec;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Flyweight;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.types.Message;

/**
 * Represents the AddQuoteMessageLongForm message from the Itto protocol.
 *
 * <p>
 * Indicates that a new quote has been accepted by the Nasdaq Option system and was added to the displayable book, carrying unique Bid and Ask Reference Numbers. The long form of the message, with four byte prices and sizes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddQuoteMessageLongForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Quote Message Long Form";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #bidReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int BID_REFERENCE_NUMBER_DELTA_OFFSET = 4;

    /**
     * Where {@link #askReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int ASK_REFERENCE_NUMBER_DELTA_OFFSET = 8;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 12;

    /**
     * Where {@link #bid()} starts, from the message's start.
     */
    public static final int BID_OFFSET = 16;

    /**
     * The decimal places of {@link #bid()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_DECIMALS = 4;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 20;

    /**
     * Where {@link #ask()} starts, from the message's start.
     */
    public static final int ASK_OFFSET = 24;

    /**
     * The decimal places of {@link #ask()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_DECIMALS = 4;

    /**
     * Where {@link #askSizeLong()} starts, from the message's start.
     */
    public static final int ASK_SIZE_LONG_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddQuoteMessageLongForm() {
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
     * The bid reference number delta associated with the new quote.
     *
     * @return the value
     */
    public long bidReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + BID_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", bidReferenceNumberDelta=").append(bidReferenceNumberDelta());
        builder.append(", askReferenceNumberDelta=").append(askReferenceNumberDelta());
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
