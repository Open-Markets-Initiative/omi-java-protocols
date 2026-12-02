package omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application;

import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.types.Codec;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.types.Flyweight;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.types.Message;

/**
 * Represents the SpinImageAvailableMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Spin Image Available message is sent once per second and indicates through what sequence number a spin is available.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpinImageAvailableMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spin Image Available Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpinImageAvailableMessage() {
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
     * Spin is available which is current through this sequence number.
     *
     * @return the value
     */
    public long sequence() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequence=").append(sequence());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
