package omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application;

import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Message;

/**
 * Represents the SecondsMessage message from the Pts protocol.
 *
 * <p>
 * A Timestamp – Seconds Message is sent for every second in which at least one other message type is sent.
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
    public static final int BYTE_LENGTH = 4;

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
     * Number of seconds past midnight of the day that the trading session started.
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
