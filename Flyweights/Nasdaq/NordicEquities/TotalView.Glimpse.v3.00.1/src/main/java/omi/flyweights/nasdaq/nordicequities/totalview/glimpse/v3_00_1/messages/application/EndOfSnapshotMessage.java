package omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.types.Message;

/**
 * Represents the EndOfSnapshotMessage message from the TotalView protocol.
 *
 * <p>
 * Denotes the TotalView Itch sequence number to begin real time processing from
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
    public static final int BYTE_LENGTH = 20;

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
     * TotalView Itch sequence number when the snapshot was taken
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long sequenceNumber() {
        return Codec.getDigits(buffer, offset + SEQUENCE_NUMBER_OFFSET, 20);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=");
        Codec.appendText(builder, buffer, offset + SEQUENCE_NUMBER_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
