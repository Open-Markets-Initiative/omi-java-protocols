package omi.flyweights.nasdaq.psxequities.totalview.glimpse.v3_2.messages.application;

import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v3_2.types.Codec;
import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v3_2.types.Flyweight;
import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v3_2.types.Message;

/**
 * Represents the EndOfSnapshotMessage message from the TotalView protocol.
 *
 * <p>
 * The Snapshot message reflects the PSX TotalView-ITCH 3.2 sequence number at the time that the PSX GLIMPSE 3.2 spin was requested.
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
     * Where {@link #itchSequenceNumber()} starts, from the message's start.
     */
    public static final int ITCH_SEQUENCE_NUMBER_OFFSET = 0;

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
     * PSX TotalView-ITCH 3.2 sequence number when the PSX GLIMPSE 3.2 snapshot was taken. To keep the order book current, firms should process real-time PSX TotalView-ITCH 3.2 messages beginning with the message sequence number reflected in this snapshot message.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long itchSequenceNumber() {
        return Codec.getDigits(buffer, offset + ITCH_SEQUENCE_NUMBER_OFFSET, 20);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("itchSequenceNumber=");
        Codec.appendText(builder, buffer, offset + ITCH_SEQUENCE_NUMBER_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
