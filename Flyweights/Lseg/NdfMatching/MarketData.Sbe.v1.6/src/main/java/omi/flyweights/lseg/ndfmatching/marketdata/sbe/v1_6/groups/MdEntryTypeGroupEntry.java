package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MdEntryTypeOptional;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Md Entry Type Group.
 *
 * <p>
 * MDEntryTypeGrp
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MdEntryTypeGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #mdEntryTypeOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OPTIONAL_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MdEntryTypeGroupEntry() {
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
     * MDEntryType
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeOptionalRaw()}
     */
    public MdEntryTypeOptional mdEntryTypeOptional() {
        return MdEntryTypeOptional.get(mdEntryTypeOptionalRaw());
    }

    /**
     * MDEntryType
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeOptionalRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MdEntryTypeOptional mdEntryTypeOptional = mdEntryTypeOptional();
        if (mdEntryTypeOptional == null) {
            builder.append("mdEntryTypeOptional=").append(mdEntryTypeOptionalRaw());
        }
        else {
            builder.append("mdEntryTypeOptional=").append(mdEntryTypeOptional.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
