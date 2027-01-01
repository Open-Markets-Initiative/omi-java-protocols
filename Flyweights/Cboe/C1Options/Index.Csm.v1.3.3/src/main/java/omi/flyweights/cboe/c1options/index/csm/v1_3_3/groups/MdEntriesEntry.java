package omi.flyweights.cboe.c1options.index.csm.v1_3_3.groups;

import omi.flyweights.cboe.c1options.index.csm.v1_3_3.enums.MdEntryType;
import omi.flyweights.cboe.c1options.index.csm.v1_3_3.types.Codec;
import omi.flyweights.cboe.c1options.index.csm.v1_3_3.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Md Entries.
 *
 * <p>
 * The Following Fields Repeat NoMDEntries times
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MdEntriesEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 0;

    /**
     * Where {@link #mdEntryPxExponent()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_EXPONENT_OFFSET = 1;

    /**
     * Where {@link #mdEntryPxMantissa()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_MANTISSA_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MdEntriesEntry() {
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
     * Entry Type. See table: 10 – MD Entry Type
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * Entry Type. See table: 10 – MD Entry Type
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Index value associated with MDEntryType
     *
     * @return the value
     */
    public byte mdEntryPxExponent() {
        return buffer.getByte(offset + MD_ENTRY_PX_EXPONENT_OFFSET);
    }

    /**
     * Index value associated with MDEntryType
     *
     * @return the value
     */
    public int mdEntryPxMantissa() {
        return Codec.getIntBE(buffer, offset + MD_ENTRY_PX_MANTISSA_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MdEntryType mdEntryType = mdEntryType();
        if (mdEntryType == null) {
            builder.append("mdEntryType=").append(mdEntryTypeRaw());
        }
        else {
            builder.append("mdEntryType=").append(mdEntryType.name());
        }
        builder.append(", mdEntryPxExponent=").append(mdEntryPxExponent());
        builder.append(", mdEntryPxMantissa=").append(mdEntryPxMantissa());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
