package omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application;

import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.types.Message;

/**
 * Represents the QuoteDeleteMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * The message is sent when a single quote is being cancelled.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteDeleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Delete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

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
     * Where {@link #bidReferenceNumber()} starts, from the message's start.
     */
    public static final int BID_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #askReferenceNumber()} starts, from the message's start.
     */
    public static final int ASK_REFERENCE_NUMBER_OFFSET = 22;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteDeleteMessage() {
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
     * The bid reference number associated with the new quote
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", bidReferenceNumber=").append(Long.toUnsignedString(bidReferenceNumber()));
        builder.append(", askReferenceNumber=").append(Long.toUnsignedString(askReferenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
