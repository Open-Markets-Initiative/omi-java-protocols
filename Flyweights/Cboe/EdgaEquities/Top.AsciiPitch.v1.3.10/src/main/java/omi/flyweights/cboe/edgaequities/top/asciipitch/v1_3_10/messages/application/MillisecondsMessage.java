package omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Message;

/**
 * Represents the MillisecondsMessage message from the Top protocol.
 *
 * <p>
 * Sent for every millisecond for which at least one message is being generated.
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
     * Where {@link #milliseconds()} starts, from the message's start.
     */
    public static final int MILLISECONDS_OFFSET = 0;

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
     * Number of milliseconds since last Second message
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long milliseconds() {
        return Codec.getDigits(buffer, offset + MILLISECONDS_OFFSET, 3);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("milliseconds=");
        Codec.appendText(builder, buffer, offset + MILLISECONDS_OFFSET, 3);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
