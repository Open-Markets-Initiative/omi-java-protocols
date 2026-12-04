package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.LineEntry;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups.LineList;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;

/**
 * Represents the RetransmissionLineStatusMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * Indicates the last message number sent for each line of that trading slice.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionLineStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Line Status Message";

    /**
     * The least length of the message in bytes, with no Line entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * Where {@link #numberOfLines()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LINES_OFFSET = 7;

    /**
     * Where {@link #line()} starts, from the message's start.
     */
    public static final int LINE_OFFSET = 8;

    private final LineList lineList = new LineList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionLineStatusMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Line entries as {@link #numberOfLines()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LINE_OFFSET + (long) numberOfLines() * LineEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Number of lines (1 to 9)
     *
     * @return the value
     */
    public short numberOfLines() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LINES_OFFSET) & 0xFF);
    }

    /**
     * Line
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLines()} counts
     */
    public LineList line() {
        return lineList.wrap(buffer, offset + LINE_OFFSET, (int) numberOfLines());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("numberOfLines=").append(numberOfLines());
        builder.append(", line=[");
        LineList entries = line();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
