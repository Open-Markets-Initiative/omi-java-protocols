package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Message;

/**
 * Represents the SnapshotCompleteMessage message from the MemoirTopOfBook protocol.
 *
 * <p>
 * SnapshotCompleteMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #asOfSequenceNumber()} starts, from the message's start.
     */
    public static final int AS_OF_SEQUENCE_NUMBER_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotCompleteMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * AsOfSequenceNumber
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long asOfSequenceNumber() {
        return Codec.getLongBE(buffer, offset + AS_OF_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", asOfSequenceNumber=").append(Long.toUnsignedString(asOfSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
