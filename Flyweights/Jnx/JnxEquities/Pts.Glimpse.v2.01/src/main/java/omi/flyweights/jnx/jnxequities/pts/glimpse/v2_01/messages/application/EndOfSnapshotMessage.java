package omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application;

import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Message;

/**
 * Represents the EndOfSnapshotMessage message from the Pts protocol.
 *
 * <p>
 * The End of Snapshot Message provides the next sequence number of the real-time ITCH market data feed at the time the snapshot was taken.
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
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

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
     * ITCH market data feed sequence number.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sequenceNumber() {
        return Codec.getLongBE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(Long.toUnsignedString(sequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
