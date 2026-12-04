package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.groups;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Codec;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Flyweight;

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
     * Where {@link #sequenceNumber()} starts, from the entry's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 1;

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
     * A unit number.
     *
     * @return the value
     */
    public short unitNumber() {
        return (short) (buffer.getByte(offset + UNIT_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Last Received Sequence number for the unit.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", sequenceNumber=").append(sequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
