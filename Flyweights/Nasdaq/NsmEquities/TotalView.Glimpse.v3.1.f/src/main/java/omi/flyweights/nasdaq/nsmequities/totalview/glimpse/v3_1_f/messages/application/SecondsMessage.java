package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.types.Message;

/**
 * Represents the SecondsMessage message from the TotalView protocol.
 *
 * <p>
 * This message is sent every second for which at least one NASDAQ GLIMPSE 3.1f / NASDAQ TotalView-ITCH 3.1f message is being generated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecondsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Seconds Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #second()} starts, from the message's start.
     */
    public static final int SECOND_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecondsMessage() {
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
     * Number of second since midnight.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long second() {
        return Codec.getDigits(buffer, offset + SECOND_OFFSET, 5);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("second=");
        Codec.appendText(builder, buffer, offset + SECOND_OFFSET, 5);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
