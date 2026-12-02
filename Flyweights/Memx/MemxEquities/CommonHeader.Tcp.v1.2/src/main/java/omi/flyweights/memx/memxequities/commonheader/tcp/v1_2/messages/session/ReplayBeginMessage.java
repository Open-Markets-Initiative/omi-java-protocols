package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session;

import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Codec;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Flyweight;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Message;

/**
 * Represents the ReplayBeginMessage message from the CommonHeader protocol.
 *
 * <p>
 * Memx Tcp Replay Begin Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayBeginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Begin Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #nextSequenceNumber()} starts, from the message's start.
     */
    public static final int NEXT_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #pendingMessageCount()} starts, from the message's start.
     */
    public static final int PENDING_MESSAGE_COUNT_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayBeginMessage() {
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
     * The first requested sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nextSequenceNumber() {
        return Codec.getLongBE(buffer, offset + NEXT_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * The number of messages to be delivered in this replay
     *
     * @return the value
     */
    public long pendingMessageCount() {
        return Codec.getIntBE(buffer, offset + PENDING_MESSAGE_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nextSequenceNumber=").append(Long.toUnsignedString(nextSequenceNumber()));
        builder.append(", pendingMessageCount=").append(pendingMessageCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
