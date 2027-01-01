package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Bulk Command Acknowledgement Occurrence.
 *
 * <p>
 * The guide states this block as (1 to 1000 occurrences).
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BulkCommandAcknowledgementOccurrenceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #commandNumber()} starts, from the entry's start.
     */
    public static final int COMMAND_NUMBER_OFFSET = 0;

    /**
     * Where {@link #errorCode()} starts, from the entry's start.
     */
    public static final int ERROR_CODE_OFFSET = 4;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BulkCommandAcknowledgementOccurrenceEntry() {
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
     * Stated inline as Numeric (4)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long commandNumber() {
        return Codec.getDigits(buffer, offset + COMMAND_NUMBER_OFFSET, 4);
    }

    /**
     * Numeric identifier of the error
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long errorCode() {
        return Codec.getDigits(buffer, offset + ERROR_CODE_OFFSET, 4);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("commandNumber=");
        Codec.appendText(builder, buffer, offset + COMMAND_NUMBER_OFFSET, 4);
        builder.append(", errorCode=");
        Codec.appendText(builder, buffer, offset + ERROR_CODE_OFFSET, 4);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
