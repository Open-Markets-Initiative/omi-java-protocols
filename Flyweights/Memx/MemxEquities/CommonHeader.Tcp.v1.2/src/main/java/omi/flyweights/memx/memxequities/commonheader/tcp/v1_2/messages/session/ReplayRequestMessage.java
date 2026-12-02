package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session;

import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Codec;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Flyweight;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Message;

/**
 * Represents the ReplayRequestMessage message from the CommonHeader protocol.
 *
 * <p>
 * Memx Tcp Replay Request message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #nextSequenceNumber()} starts, from the message's start.
     */
    public static final int NEXT_SEQUENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayRequestMessage() {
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
     * The identifier for the session for which data is desired
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sessionId() {
        return Codec.getLongBE(buffer, offset + SESSION_ID_OFFSET);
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
     * Total number of messages to include in the replay
     *
     * @return the value
     */
    public long count() {
        return Codec.getIntBE(buffer, offset + COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(Long.toUnsignedString(sessionId()));
        builder.append(", nextSequenceNumber=").append(Long.toUnsignedString(nextSequenceNumber()));
        builder.append(", count=").append(count());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
