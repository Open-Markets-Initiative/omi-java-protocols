package omi.flyweights.cme.globex.derived.sbe.v12_0.groups;

import omi.flyweights.cme.globex.derived.sbe.v12_0.enums.SpectrumMdEntryType;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Codec;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Flyweight;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Spectrum Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshSpectrumGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * Where {@link #spectrumMdEntryType()} starts, from the entry's start.
     */
    public static final int SPECTRUM_MD_ENTRY_TYPE_OFFSET = 0;

    /**
     * Where {@link #financialInstrumentFullName()} starts, from the entry's start.
     */
    public static final int FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET = 1;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 36;

    /**
     * Where {@link #instrumentGuid()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_GUID_OFFSET = 56;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 64;

    /**
     * Where {@link #mdEntryPx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OFFSET = 68;

    /**
     * The decimal places of {@link #mdEntryPx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_DECIMALS = 9;

    /**
     * Where {@link #mdEntrySize()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 76;

    /**
     * Where {@link #mdEntryTime()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TIME_OFFSET = 84;

    private final TextView financialInstrumentFullNameView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshSpectrumGroupEntry() {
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
     * Financial instrument long name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView financialInstrumentFullName() {
        return financialInstrumentFullNameView.wrap(buffer, offset + FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET);
    }

    /**
     * Unique instrument symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * External unique instrument ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentGuid() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_GUID_OFFSET);
    }

    /**
     * SecurityID as referenced in MDP3 and Ilink3 protocols
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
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
        builder.append(", financialInstrumentFullName=").append(financialInstrumentFullName());
        builder.append(", symbol=").append(symbol());
        builder.append(", instrumentGuid=").append(Long.toUnsignedString(instrumentGuid()));
        builder.append(", securityId=").append(securityId());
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
