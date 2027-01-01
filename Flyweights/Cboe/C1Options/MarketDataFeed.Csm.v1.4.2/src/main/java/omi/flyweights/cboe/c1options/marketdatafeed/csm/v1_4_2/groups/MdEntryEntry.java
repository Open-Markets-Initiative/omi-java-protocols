package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.groups;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.MdEntryType;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.MdVolumeType;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Codec;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Md Entry.
 *
 * <p>
 * MDEntry
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MdEntryEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 11;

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
     * Where {@link #mdEntrySize()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 6;

    /**
     * Where {@link #mdVolumeType()} starts, from the entry's start.
     */
    public static final int MD_VOLUME_TYPE_OFFSET = 10;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MdEntryEntry() {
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
     * Side of book for this entry.
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * Side of book for this entry.
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price at this level and side of book.
     *
     * @return the value
     */
    public byte mdEntryPxExponent() {
        return buffer.getByte(offset + MD_ENTRY_PX_EXPONENT_OFFSET);
    }

    /**
     * Price at this level and side of book.
     *
     * @return the value
     */
    public int mdEntryPxMantissa() {
        return Codec.getIntBE(buffer, offset + MD_ENTRY_PX_MANTISSA_OFFSET);
    }

    /**
     * Quote Quantity
     *
     * @return the value
     */
    public long mdEntrySize() {
        return Codec.getIntBE(buffer, offset + MD_ENTRY_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Volume Types
     *
     * @return the value, or null when the protocol declares none for {@link #mdVolumeTypeRaw()}
     */
    public MdVolumeType mdVolumeType() {
        return MdVolumeType.get(mdVolumeTypeRaw());
    }

    /**
     * Volume Types
     *
     * @return the value as it was sent
     */
    public short mdVolumeTypeRaw() {
        return (short) (buffer.getByte(offset + MD_VOLUME_TYPE_OFFSET) & 0xFF);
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
        builder.append(", mdEntrySize=").append(mdEntrySize());
        MdVolumeType mdVolumeType = mdVolumeType();
        if (mdVolumeType == null) {
            builder.append(", mdVolumeType=").append(mdVolumeTypeRaw());
        }
        else {
            builder.append(", mdVolumeType=").append(mdVolumeType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
