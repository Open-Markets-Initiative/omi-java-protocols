package omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.groups;

import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.types.Codec;
import omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Unit Sequence.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class UnitSequenceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #unitNumber()} starts, from the entry's start.
     */
    public static final int UNIT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #unitSequenceNumber()} starts, from the entry's start.
     */
    public static final int UNIT_SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public UnitSequenceEntry() {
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
     * A unit number.
     *
     * @return the value
     */
    public short unitNumber() {
        return (short) (buffer.getByte(offset + UNIT_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Last received sequence number for the unit.
     *
     * @return the value
     */
    public long unitSequenceNumber() {
        return Codec.getIntLE(buffer, offset + UNIT_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("unitNumber=").append(unitNumber());
        builder.append(", unitSequenceNumber=").append(unitSequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
