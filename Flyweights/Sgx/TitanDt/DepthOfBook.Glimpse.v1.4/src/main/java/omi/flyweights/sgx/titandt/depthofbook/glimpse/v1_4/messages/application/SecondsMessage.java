package omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application;

import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.types.Codec;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.types.Flyweight;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.types.Message;

/**
 * Represents the SecondsMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent every second for which at least one Itch message is generated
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
     * Unix time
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
