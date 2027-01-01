package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_9.groups;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_9.enums.MdEntryType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_9.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Md Entries Group.
 *
 * <p>
 * noMDEntries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MdEntriesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #mdCorporateOffsetPriceOptional()} starts, from the entry's start.
     */
    public static final int MD_CORPORATE_OFFSET_PRICE_OPTIONAL_OFFSET = 0;

    /**
     * The decimal places of {@link #mdCorporateOffsetPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_CORPORATE_OFFSET_PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #mdEntrySize()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 8;

    /**
     * Where {@link #mdEntryPositionNo()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_POSITION_NO_OFFSET = 16;

    /**
     * Where {@link #enteringFirm()} starts, from the entry's start.
     */
    public static final int ENTERING_FIRM_OFFSET = 20;

    /**
     * Where {@link #mdInsertTimestamp()} starts, from the entry's start.
     */
    public static final int MD_INSERT_TIMESTAMP_OFFSET = 24;

    /**
     * Where {@link #secondaryOrderId()} starts, from the entry's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 32;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 40;

    /**
     * Where {@link #matchEventIndicatorOptional()} starts, from the entry's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OPTIONAL_OFFSET = 41;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MdEntriesGroupEntry() {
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
     * mDEntryPx
     *
     * @return the raw integer, the value times ten to the power of MD_CORPORATE_OFFSET_PRICE_OPTIONAL_DECIMALS
     */
    public long mdCorporateOffsetPriceOptional() {
        return Codec.getLongLE(buffer, offset + MD_CORPORATE_OFFSET_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * mDEntrySize
     *
     * @return the value
     */
    public long mdEntrySize() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OFFSET);
    }

    /**
     * mDEntryPositionNo
     *
     * @return the value
     */
    public long mdEntryPositionNo() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_POSITION_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * enteringFirm
     *
     * @return the value
     */
    public long enteringFirm() {
        return Codec.getIntLE(buffer, offset + ENTERING_FIRM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mDInsertTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdInsertTimestamp() {
        return Codec.getLongLE(buffer, offset + MD_INSERT_TIMESTAMP_OFFSET);
    }

    /**
     * secondaryOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * mDEntryType
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * mDEntryType
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * MatchEventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte matchEventIndicatorOptional() {
        return buffer.getByte(offset + MATCH_EVENT_INDICATOR_OPTIONAL_OFFSET);
    }

    /**
     * 4 unused bits
     *
     * @return bits 0 through 3 of {@link #matchEventIndicatorOptional()}
     */
    public int matchEventIndicatorOptionalUnusedBits1To() {
        return (int) (matchEventIndicatorOptional() & 0xFL);
    }

    /**
     * Implied
     *
     * @return bit 4 of {@link #matchEventIndicatorOptional()}
     */
    public boolean matchEventIndicatorOptionalImplied() {
        return ((matchEventIndicatorOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * RecoveryMsg
     *
     * @return bit 5 of {@link #matchEventIndicatorOptional()}
     */
    public boolean matchEventIndicatorOptionalRecoveryMsg() {
        return ((matchEventIndicatorOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 6 of {@link #matchEventIndicatorOptional()}
     */
    public boolean matchEventIndicatorOptionalUnusedBit() {
        return ((matchEventIndicatorOptional() >>> 6) & 1L) != 0L;
    }

    /**
     * EndOfEvent
     *
     * @return bit 7 of {@link #matchEventIndicatorOptional()}
     */
    public boolean matchEventIndicatorOptionalEndOfEvent() {
        return ((matchEventIndicatorOptional() >>> 7) & 1L) != 0L;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdCorporateOffsetPriceOptional=").append(mdCorporateOffsetPriceOptional());
        builder.append(", mdEntrySize=").append(mdEntrySize());
        builder.append(", mdEntryPositionNo=").append(mdEntryPositionNo());
        builder.append(", enteringFirm=").append(enteringFirm());
        builder.append(", mdInsertTimestamp=").append(mdInsertTimestamp());
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        MdEntryType mdEntryType = mdEntryType();
        if (mdEntryType == null) {
            builder.append(", mdEntryType=").append(mdEntryTypeRaw());
        }
        else {
            builder.append(", mdEntryType=").append(mdEntryType.name());
        }
        builder.append(", matchEventIndicatorOptional=").append(matchEventIndicatorOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
