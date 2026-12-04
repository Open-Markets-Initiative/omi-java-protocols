package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v4_1.types.Message;

/**
 * Represents the TimestampSecondsMessage message from the TotalView protocol.
 *
 * <p>
 * Reflects the number of seconds past midnight that the Timestamp message was generated. Note: A Timestamp - Second message will be disseminated for every second for which there is at least one payload message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimestampSecondsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Timestamp Seconds Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #second()} starts, from the message's start.
     */
    public static final int SECOND_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimestampSecondsMessage() {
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
     * Number of seconds since midnight.
     *
     * @return the value
     */
    public long second() {
        return Codec.getIntBE(buffer, offset + SECOND_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("second=").append(second());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
