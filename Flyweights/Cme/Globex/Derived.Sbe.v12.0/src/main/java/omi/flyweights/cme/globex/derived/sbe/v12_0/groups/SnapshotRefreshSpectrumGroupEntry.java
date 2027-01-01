package omi.flyweights.cme.globex.derived.sbe.v12_0.groups;

import omi.flyweights.cme.globex.derived.sbe.v12_0.enums.SpectrumMdEntryType;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Codec;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Snapshot Refresh Spectrum Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SnapshotRefreshSpectrumGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #spectrumMdEntryType()} starts, from the entry's start.
     */
    public static final int SPECTRUM_MD_ENTRY_TYPE_OFFSET = 0;

    /**
     * Where {@link #mdEntryPx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OFFSET = 1;

    /**
     * The decimal places of {@link #mdEntryPx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_DECIMALS = 9;

    /**
     * Where {@link #mdEntrySize()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 9;

    /**
     * Where {@link #mdEntryTime()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TIME_OFFSET = 17;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SnapshotRefreshSpectrumGroupEntry() {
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
     * Market Data entry type, identifies the element
     *
     * @return the value, or null when the protocol declares none for {@link #spectrumMdEntryTypeRaw()}
     */
    public SpectrumMdEntryType spectrumMdEntryType() {
        return SpectrumMdEntryType.get(spectrumMdEntryTypeRaw());
    }

    /**
     * Market Data entry type, identifies the element
     *
     * @return the value as it was sent
     */
    public char spectrumMdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + SPECTRUM_MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Market Data entry price
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_DECIMALS
     */
    public long mdEntryPx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OFFSET);
    }

    /**
     * Market Data entry size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdEntrySize() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OFFSET);
    }

    /**
     * Time of the last market event that contributed to element calculation or publication
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdEntryTime() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_TIME_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        SpectrumMdEntryType spectrumMdEntryType = spectrumMdEntryType();
        if (spectrumMdEntryType == null) {
            builder.append("spectrumMdEntryType=").append(spectrumMdEntryTypeRaw());
        }
        else {
            builder.append("spectrumMdEntryType=").append(spectrumMdEntryType.name());
        }
        builder.append(", mdEntryPx=").append(mdEntryPx());
        builder.append(", mdEntrySize=").append(Long.toUnsignedString(mdEntrySize()));
        builder.append(", mdEntryTime=").append(mdEntryTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
