package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2015.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2015.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2015.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2015.types.Message;

/**
 * Represents the EndOfSnapshotMessage message from the TotalView protocol.
 *
 * <p>
 * The Snapshot message reflects the NASDAQ TotalView-ITCH 5.0 sequence number at the time that the NASDAQ GLIMPSE 5.0 spin was requested.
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
     * NASDAQ TotalView-ITCH 5.0 sequence number when the NASDAQ GLIMPSE 5.0 snapshot was taken. Note: While NASDAQ TotalView-ITCH 5.0 is a binary data feed, the SoupBINTCP protocol uses ASCII characters for the sequence number in the logon request message format.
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
