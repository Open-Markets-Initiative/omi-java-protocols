package omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups;

import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Flyweight;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Inst Attrib Group.
 *
 * <p>
 * Number of repeating InstrAttribType entries.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class InstAttribGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 101;

    /**
     * Where {@link #instAttribType()} starts, from the entry's start.
     */
    public static final int INST_ATTRIB_TYPE_OFFSET = 0;

    /**
     * Where {@link #instAttribValue()} starts, from the entry's start.
     */
    public static final int INST_ATTRIB_VALUE_OFFSET = 1;

    private final TextView instAttribValueView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public InstAttribGroupEntry() {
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
     * Code to represent the type of instrument attribute.
     *
     * @return the value
     */
    public short instAttribType() {
        return (short) (buffer.getByte(offset + INST_ATTRIB_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Attribute value appropriate to the InstrAttribType (871) field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instAttribValue() {
        return instAttribValueView.wrap(buffer, offset + INST_ATTRIB_VALUE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("instAttribType=").append(instAttribType());
        builder.append(", instAttribValue=").append(instAttribValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
