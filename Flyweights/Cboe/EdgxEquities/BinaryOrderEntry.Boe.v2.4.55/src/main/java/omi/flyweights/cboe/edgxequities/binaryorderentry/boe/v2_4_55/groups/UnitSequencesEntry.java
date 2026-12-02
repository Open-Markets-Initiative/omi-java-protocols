package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.groups;

import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.Codec;
import omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_55.types.Flyweight;

/**
 * One entry of Unit Sequences.
 *
 * <p>
 * Repeating unit/sequence pair appended after NumberOfUnits in Login Response and Logout messages. NumberOfUnits instances follow (count may be 0). Each instance gives the highest Cboe to Member sequence number available for the named matching unit.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class UnitSequencesEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #unitNumber()} starts, from the entry's start.
     */
    public static final int UNIT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #unitSequence()} starts, from the entry's start.
     */
    public static final int UNIT_SEQUENCE_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public UnitSequencesEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Unit Number
     *
     * @return the value
     */
    public short unitNumber() {
        return (short) (buffer.getByte(offset + UNIT_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Unit Sequence
     *
     * @return the value
     */
    public long unitSequence() {
        return Codec.getIntLE(buffer, offset + UNIT_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", unitSequence=").append(unitSequence());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
