package omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Message;

/**
 * Represents the SecondsMessage message from the Top protocol.
 *
 * <p>
 * Sent for every second for which at least one message is being generated.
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
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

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
     * Number of seconds since midnight; e.g,. 32400 = 9:00am
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long seconds() {
        return Codec.getDigits(buffer, offset + SECONDS_OFFSET, 5);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=");
        Codec.appendText(builder, buffer, offset + SECONDS_OFFSET, 5);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
