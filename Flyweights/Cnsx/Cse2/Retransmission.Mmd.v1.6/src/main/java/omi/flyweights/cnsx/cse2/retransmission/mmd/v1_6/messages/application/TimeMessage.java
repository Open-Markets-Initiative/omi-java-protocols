package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;

/**
 * Represents the TimeMessage message from the Retransmission protocol.
 *
 * <p>
 * Anchors the feed clock. Every following message states its own time as nanoseconds elapsed since this message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Time Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #second()} starts, from the message's start.
     */
    public static final int SECOND_OFFSET = 0;

    /**
     * Where {@link #millisecond()} starts, from the message's start.
     */
    public static final int MILLISECOND_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimeMessage() {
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
     * Number of seconds since midnight (Eastern Time) of the first day of the system cycle.
     *
     * @return the value
     */
    public long second() {
        return Codec.getIntBE(buffer, offset + SECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Millisecond portion of the time when this time message was generated.
     *
     * @return the value
     */
    public int millisecond() {
        return Codec.getShortBE(buffer, offset + MILLISECOND_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("second=").append(second());
        builder.append(", millisecond=").append(millisecond());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
