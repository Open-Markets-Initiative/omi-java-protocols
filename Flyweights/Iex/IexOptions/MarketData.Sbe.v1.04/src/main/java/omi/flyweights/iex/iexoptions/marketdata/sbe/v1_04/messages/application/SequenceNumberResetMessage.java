package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Message;

/**
 * Represents the SequenceNumberResetMessage message from the MarketData protocol.
 *
 * <p>
 * SequenceNumberResetMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SequenceNumberResetMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sequence Number Reset Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #sequenceTime()} starts, from the message's start.
     */
    public static final int SEQUENCE_TIME_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SequenceNumberResetMessage() {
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
     * channelId
     *
     * @return the value
     */
    public long channelId() {
        return Codec.getIntLE(buffer, offset + CHANNEL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sequenceNumber
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sequenceNumber() {
        return Codec.getLongLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * sequenceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sequenceTime() {
        return Codec.getLongLE(buffer, offset + SEQUENCE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelId=").append(channelId());
        builder.append(", sequenceNumber=").append(Long.toUnsignedString(sequenceNumber()));
        builder.append(", sequenceTime=").append(sequenceTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
