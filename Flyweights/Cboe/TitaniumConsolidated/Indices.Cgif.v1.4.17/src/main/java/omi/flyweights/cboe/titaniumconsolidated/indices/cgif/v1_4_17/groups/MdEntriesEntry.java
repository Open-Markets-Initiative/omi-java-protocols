package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.groups;

import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums.MdEntryType;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Md Entries.
 *
 * <p>
 * One entry in a repeating MDEntries group. Repeats NoMDEntries times within the containing message.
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
     * Where {@link #exponent()} starts, from the entry's start.
     */
    public static final int EXPONENT_OFFSET = 1;

    /**
     * Where {@link #mantissa()} starts, from the entry's start.
     */
    public static final int MANTISSA_OFFSET = 2;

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
     * Market Data Entry Type. 0 = Bid, 1 = Ask, 3 = Index Value, 5 = Close Value, 6 = Settlement / EDSP Price.
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * Market Data Entry Type. 0 = Bid, 1 = Ask, 3 = Index Value, 5 = Close Value, 6 = Settlement / EDSP Price.
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Exponent
     *
     * @return the value
     */
    public byte exponent() {
        return buffer.getByte(offset + EXPONENT_OFFSET);
    }

    /**
     * Mantissa
     *
     * @return the value
     */
    public int mantissa() {
        return Codec.getIntBE(buffer, offset + MANTISSA_OFFSET);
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
        builder.append(", exponent=").append(exponent());
        builder.append(", mantissa=").append(mantissa());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
