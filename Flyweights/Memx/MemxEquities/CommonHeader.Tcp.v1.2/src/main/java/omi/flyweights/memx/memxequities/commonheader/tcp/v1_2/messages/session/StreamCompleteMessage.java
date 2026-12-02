package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session;

import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Codec;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Flyweight;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Message;

/**
 * Represents the StreamCompleteMessage message from the CommonHeader protocol.
 *
 * <p>
 * Memx Tcp Stream Complete Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StreamCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stream Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #totalSequenceCount()} starts, from the message's start.
     */
    public static final int TOTAL_SEQUENCE_COUNT_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StreamCompleteMessage() {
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
     * The count of messages that were sent on this stream
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalSequenceCount() {
        return Codec.getLongBE(buffer, offset + TOTAL_SEQUENCE_COUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("totalSequenceCount=").append(Long.toUnsignedString(totalSequenceCount()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
