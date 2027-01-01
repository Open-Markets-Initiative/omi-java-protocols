package omi.flyweights.eurex.t7.eti.fbe.v11_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.InstrAttribType;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Instrument Attribute Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class InstrumentAttributeGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #instrAttribType()} starts, from the entry's start.
     */
    public static final int INSTR_ATTRIB_TYPE_OFFSET = 0;

    /**
     * Where {@link #instrAttribValue()} starts, from the entry's start.
     */
    public static final int INSTR_ATTRIB_VALUE_OFFSET = 1;

    private final TextView instrAttribValueView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public InstrumentAttributeGrpCompEntry() {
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
     * Instr Attrib Type
     *
     * @return the value, or null when the protocol declares none for {@link #instrAttribTypeRaw()}
     */
    public InstrAttribType instrAttribType() {
        return InstrAttribType.get(instrAttribTypeRaw());
    }

    /**
     * Instr Attrib Type
     *
     * @return the value as it was sent
     */
    public short instrAttribTypeRaw() {
        return (short) (buffer.getByte(offset + INSTR_ATTRIB_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instr Attrib Value
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrAttribValue() {
        return instrAttribValueView.wrap(buffer, offset + INSTR_ATTRIB_VALUE_OFFSET);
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
        builder.append(", instrAttribValue=").append(instrAttribValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
