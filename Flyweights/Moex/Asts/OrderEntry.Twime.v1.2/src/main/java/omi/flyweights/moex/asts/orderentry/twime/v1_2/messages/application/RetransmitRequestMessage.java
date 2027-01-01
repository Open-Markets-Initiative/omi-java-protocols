package omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Codec;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Flyweight;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;

/**
 * Represents the RetransmitRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * RetransmitRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmitRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmit Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #beginSeqNo()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NO_OFFSET = 8;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmitRequestMessage() {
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
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * BeginSeqNo
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long beginSeqNo() {
        return Codec.getLongLE(buffer, offset + BEGIN_SEQ_NO_OFFSET);
    }

    /**
     * Count
     *
     * @return the value
     */
    public long count() {
        return Codec.getIntLE(buffer, offset + COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", beginSeqNo=").append(Long.toUnsignedString(beginSeqNo()));
        builder.append(", count=").append(count());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
