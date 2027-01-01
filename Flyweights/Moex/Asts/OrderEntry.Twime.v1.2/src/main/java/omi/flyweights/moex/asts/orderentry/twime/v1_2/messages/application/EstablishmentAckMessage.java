package omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Codec;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Flyweight;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;

/**
 * Represents the EstablishmentAckMessage message from the OrderEntry protocol.
 *
 * <p>
 * EstablishmentAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishmentAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establishment Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 8;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 16;

    /**
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 24;

    /**
     * Where {@link #keepAliveInterval()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_INTERVAL_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishmentAckMessage() {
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
     * TimeStamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeStamp() {
        return Codec.getLongLE(buffer, offset + TIME_STAMP_OFFSET);
    }

    /**
     * RequestTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * NextSeqNo
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nextSeqNo() {
        return Codec.getLongLE(buffer, offset + NEXT_SEQ_NO_OFFSET);
    }

    /**
     * KeepAliveInterval
     *
     * @return the value
     */
    public int keepAliveInterval() {
        return Codec.getShortLE(buffer, offset + KEEP_ALIVE_INTERVAL_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", timeStamp=").append(timeStamp());
        builder.append(", requestTime=").append(requestTime());
        builder.append(", nextSeqNo=").append(Long.toUnsignedString(nextSeqNo()));
        builder.append(", keepAliveInterval=").append(keepAliveInterval());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
