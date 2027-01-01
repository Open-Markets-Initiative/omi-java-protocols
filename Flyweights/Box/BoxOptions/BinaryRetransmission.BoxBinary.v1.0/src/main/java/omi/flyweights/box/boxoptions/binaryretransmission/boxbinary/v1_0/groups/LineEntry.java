package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.groups;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.LineName;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Line.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LineEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #lineName()} starts, from the entry's start.
     */
    public static final int LINE_NAME_OFFSET = 0;

    /**
     * Where {@link #lastMessageSequenceNumber()} starts, from the entry's start.
     */
    public static final int LAST_MESSAGE_SEQUENCE_NUMBER_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LineEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Specific line name for which market data retransmission is being requested
     *
     * @return the value, or null when the protocol declares none for {@link #lineNameRaw()}
     */
    public LineName lineName() {
        return LineName.get(lineNameRaw());
    }

    /**
     * Specific line name for which market data retransmission is being requested
     *
     * @return the value as it was sent
     */
    public char lineNameRaw() {
        return (char) (buffer.getByte(offset + LINE_NAME_OFFSET) & 0xFF);
    }

    /**
     * Sequence Number of the last Message transmitted so far for the above Line
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastMessageSequenceNumber() {
        return Codec.getLongLE(buffer, offset + LAST_MESSAGE_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LineName lineName = lineName();
        if (lineName == null) {
            builder.append("lineName=").append(lineNameRaw());
        }
        else {
            builder.append("lineName=").append(lineName.name());
        }
        builder.append(", lastMessageSequenceNumber=").append(Long.toUnsignedString(lastMessageSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
