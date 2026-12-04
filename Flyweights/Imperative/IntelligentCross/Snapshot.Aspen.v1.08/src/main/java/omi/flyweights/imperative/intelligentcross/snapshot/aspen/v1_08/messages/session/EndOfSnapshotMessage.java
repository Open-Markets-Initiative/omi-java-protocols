package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session;

import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Codec;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Message;

/**
 * Represents the EndOfSnapshotMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent once the snapshot has completed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfSnapshotMessage() {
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
     * Sequence number of the IQX multicast output feed corresponding to the last message sent, the previous message to this one, where this snapshot ends
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sequence() {
        return Codec.getLongLE(buffer, offset + SEQUENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequence=").append(Long.toUnsignedString(sequence()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
