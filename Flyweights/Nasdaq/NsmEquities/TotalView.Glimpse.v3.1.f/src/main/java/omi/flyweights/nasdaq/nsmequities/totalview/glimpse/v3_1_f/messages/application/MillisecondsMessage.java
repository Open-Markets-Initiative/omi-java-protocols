package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.types.Message;

/**
 * Represents the MillisecondsMessage message from the TotalView protocol.
 *
 * <p>
 * This message is sent every millisecond for which at least one NASDAQ GLIMPSE 3.1f / NASDAQ TotalView-ITCH 3.1f message is being generated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MillisecondsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Milliseconds Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 3;

    /**
     * Where {@link #millisecond()} starts, from the message's start.
     */
    public static final int MILLISECOND_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MillisecondsMessage() {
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
     * Number of milliseconds since last second.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long millisecond() {
        return Codec.getDigits(buffer, offset + MILLISECOND_OFFSET, 3);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("millisecond=");
        Codec.appendText(builder, buffer, offset + MILLISECOND_OFFSET, 3);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
