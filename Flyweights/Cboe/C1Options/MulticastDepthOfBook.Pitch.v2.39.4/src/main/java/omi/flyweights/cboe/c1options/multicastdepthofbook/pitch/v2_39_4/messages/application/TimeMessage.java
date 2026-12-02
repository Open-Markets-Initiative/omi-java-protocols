package omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.messages.application;

import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Codec;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Flyweight;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Message;

/**
 * Represents the TimeMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * A Time message is sent whenever the source time for a unit passes over a second boundary.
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
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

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
     * Number of whole seconds from midnight Eastern Time
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
