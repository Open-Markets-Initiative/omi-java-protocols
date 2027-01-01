package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.groups;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.enums.InstrAttribType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.enums.InstrAttribValue;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Instr Attribs Group.
 *
 * <p>
 * noInstrAttribs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class InstrAttribsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #instrAttribType()} starts, from the entry's start.
     */
    public static final int INSTR_ATTRIB_TYPE_OFFSET = 0;

    /**
     * Where {@link #instrAttribValue()} starts, from the entry's start.
     */
    public static final int INSTR_ATTRIB_VALUE_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public InstrAttribsGroupEntry() {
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
     * Code to represent the type of instrument attributes.
     *
     * @return the value, or null when the protocol declares none for {@link #instrAttribTypeRaw()}
     */
    public InstrAttribType instrAttribType() {
        return InstrAttribType.get(instrAttribTypeRaw());
    }

    /**
     * Code to represent the type of instrument attributes.
     *
     * @return the value as it was sent
     */
    public short instrAttribTypeRaw() {
        return (short) (buffer.getByte(offset + INSTR_ATTRIB_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Attribute value appropriate to the InstrAttribType (871) field.
     *
     * @return the value, or null when the protocol declares none for {@link #instrAttribValueRaw()}
     */
    public InstrAttribValue instrAttribValue() {
        return InstrAttribValue.get(instrAttribValueRaw());
    }

    /**
     * Attribute value appropriate to the InstrAttribType (871) field.
     *
     * @return the value as it was sent
     */
    public short instrAttribValueRaw() {
        return (short) (buffer.getByte(offset + INSTR_ATTRIB_VALUE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        InstrAttribType instrAttribType = instrAttribType();
        if (instrAttribType == null) {
            builder.append("instrAttribType=").append(instrAttribTypeRaw());
        }
        else {
            builder.append("instrAttribType=").append(instrAttribType.name());
        }
        InstrAttribValue instrAttribValue = instrAttribValue();
        if (instrAttribValue == null) {
            builder.append(", instrAttribValue=").append(instrAttribValueRaw());
        }
        else {
            builder.append(", instrAttribValue=").append(instrAttribValue.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
