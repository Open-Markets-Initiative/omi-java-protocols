package omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups;

import omi.flyweights.cme.globex.streamlined.sbe.v5_9.enums.MdEntryCode;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.enums.MdEntryTypeIndices;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Codec;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Flyweight;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Indices Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshIndicesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 176;

    /**
     * Where {@link #mdEntryTypeIndices()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_INDICES_OFFSET = 0;

    /**
     * Where {@link #rptSeq()} starts, from the entry's start.
     */
    public static final int RPT_SEQ_OFFSET = 1;

    /**
     * Where {@link #mdEntryPxDecimalMantissa()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_DECIMAL_MANTISSA_OFFSET = 5;

    /**
     * Where {@link #mdEntryPxDecimalExponent()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_DECIMAL_EXPONENT_OFFSET = 13;

    /**
     * Where {@link #mdEntrySizeOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OPTIONAL_OFFSET = 14;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 22;

    /**
     * Where {@link #indicesOpenCloseSettlFlag()} starts, from the entry's start.
     */
    public static final int INDICES_OPEN_CLOSE_SETTL_FLAG_OFFSET = 72;

    /**
     * Where {@link #yieldType()} starts, from the entry's start.
     */
    public static final int YIELD_TYPE_OFFSET = 73;

    /**
     * Where {@link #yieldMantissa()} starts, from the entry's start.
     */
    public static final int YIELD_MANTISSA_OFFSET = 81;

    /**
     * Where {@link #yieldExponent()} starts, from the entry's start.
     */
    public static final int YIELD_EXPONENT_OFFSET = 89;

    /**
     * Where {@link #netChgPrevDayMantissa()} starts, from the entry's start.
     */
    public static final int NET_CHG_PREV_DAY_MANTISSA_OFFSET = 90;

    /**
     * Where {@link #netChgPrevDayExponent()} starts, from the entry's start.
     */
    public static final int NET_CHG_PREV_DAY_EXPONENT_OFFSET = 98;

    /**
     * Where {@link #netPctChgMantissa()} starts, from the entry's start.
     */
    public static final int NET_PCT_CHG_MANTISSA_OFFSET = 99;

    /**
     * Where {@link #netPctChgExponent()} starts, from the entry's start.
     */
    public static final int NET_PCT_CHG_EXPONENT_OFFSET = 107;

    /**
     * Where {@link #percentTradingMantissa()} starts, from the entry's start.
     */
    public static final int PERCENT_TRADING_MANTISSA_OFFSET = 108;

    /**
     * Where {@link #percentTradingExponent()} starts, from the entry's start.
     */
    public static final int PERCENT_TRADING_EXPONENT_OFFSET = 116;

    /**
     * Where {@link #mdEntryCode()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_CODE_OFFSET = 117;

    /**
     * Where {@link #mdEntryDate()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_DATE_OFFSET = 118;

    /**
     * Where {@link #mdEntryTime()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TIME_OFFSET = 122;

    /**
     * Where {@link #referenceId()} starts, from the entry's start.
     */
    public static final int REFERENCE_ID_OFFSET = 126;

    private final TextView symbolView = new TextView(50, (byte) '\u0000', false, true);

    private final TextView yieldTypeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView referenceIdView = new TextView(50, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshIndicesGroupEntry() {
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
     * Indicates Market Data Entry Type
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeIndicesRaw()}
     */
    public MdEntryTypeIndices mdEntryTypeIndices() {
        return MdEntryTypeIndices.get(mdEntryTypeIndicesRaw());
    }

    /**
     * Indicates Market Data Entry Type
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeIndicesRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_INDICES_OFFSET) & 0xFF);
    }

    /**
     * Sequence number per Index update
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long mdEntryPxDecimalMantissa() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_DECIMAL_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte mdEntryPxDecimalExponent() {
        return buffer.getByte(offset + MD_ENTRY_PX_DECIMAL_EXPONENT_OFFSET);
    }

    /**
     * Quantity or volume represented by the Market Data Entry
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdEntrySizeOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OPTIONAL_OFFSET);
    }

    /**
     * Instrument Name or Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Indicates whether the price is preliminary or previous day
     *
     * @return the value
     */
    public byte indicesOpenCloseSettlFlag() {
        return buffer.getByte(offset + INDICES_OPEN_CLOSE_SETTL_FLAG_OFFSET);
    }

    /**
     * Type of yield
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView yieldType() {
        return yieldTypeView.wrap(buffer, offset + YIELD_TYPE_OFFSET);
    }

    /**
     * Type of yield
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long yieldTypeRaw() {
        return Codec.getLongBE(buffer, offset + YIELD_TYPE_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long yieldMantissa() {
        return Codec.getLongLE(buffer, offset + YIELD_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte yieldExponent() {
        return buffer.getByte(offset + YIELD_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long netChgPrevDayMantissa() {
        return Codec.getLongLE(buffer, offset + NET_CHG_PREV_DAY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte netChgPrevDayExponent() {
        return buffer.getByte(offset + NET_CHG_PREV_DAY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long netPctChgMantissa() {
        return Codec.getLongLE(buffer, offset + NET_PCT_CHG_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte netPctChgExponent() {
        return buffer.getByte(offset + NET_PCT_CHG_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long percentTradingMantissa() {
        return Codec.getLongLE(buffer, offset + PERCENT_TRADING_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte percentTradingExponent() {
        return buffer.getByte(offset + PERCENT_TRADING_EXPONENT_OFFSET);
    }

    /**
     * List of conditions describing a index value
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryCodeRaw()}
     */
    public MdEntryCode mdEntryCode() {
        return MdEntryCode.get(mdEntryCodeRaw());
    }

    /**
     * List of conditions describing a index value
     *
     * @return the value as it was sent
     */
    public short mdEntryCodeRaw() {
        return (short) (buffer.getByte(offset + MD_ENTRY_CODE_OFFSET) & 0xFF);
    }

    /**
     * Indicates Market Data Entry Date
     *
     * @return the value
     */
    public int mdEntryDate() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_DATE_OFFSET);
    }

    /**
     * Indicates Market Data Entry Timestamp
     *
     * @return the value
     */
    public int mdEntryTime() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_TIME_OFFSET);
    }

    /**
     * For future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceId() {
        return referenceIdView.wrap(buffer, offset + REFERENCE_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MdEntryTypeIndices mdEntryTypeIndices = mdEntryTypeIndices();
        if (mdEntryTypeIndices == null) {
            builder.append("mdEntryTypeIndices=").append(mdEntryTypeIndicesRaw());
        }
        else {
            builder.append("mdEntryTypeIndices=").append(mdEntryTypeIndices.name());
        }
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", mdEntryPxDecimalMantissa=").append(mdEntryPxDecimalMantissa());
        builder.append(", mdEntryPxDecimalExponent=").append(mdEntryPxDecimalExponent());
        builder.append(", mdEntrySizeOptional=").append(Long.toUnsignedString(mdEntrySizeOptional()));
        builder.append(", symbol=").append(symbol());
        builder.append(", indicesOpenCloseSettlFlag=").append(indicesOpenCloseSettlFlag());
        builder.append(", yieldType=").append(yieldType());
        builder.append(", yieldMantissa=").append(yieldMantissa());
        builder.append(", yieldExponent=").append(yieldExponent());
        builder.append(", netChgPrevDayMantissa=").append(netChgPrevDayMantissa());
        builder.append(", netChgPrevDayExponent=").append(netChgPrevDayExponent());
        builder.append(", netPctChgMantissa=").append(netPctChgMantissa());
        builder.append(", netPctChgExponent=").append(netPctChgExponent());
        builder.append(", percentTradingMantissa=").append(percentTradingMantissa());
        builder.append(", percentTradingExponent=").append(percentTradingExponent());
        MdEntryCode mdEntryCode = mdEntryCode();
        if (mdEntryCode == null) {
            builder.append(", mdEntryCode=").append(mdEntryCodeRaw());
        }
        else {
            builder.append(", mdEntryCode=").append(mdEntryCode.name());
        }
        builder.append(", mdEntryDate=").append(mdEntryDate());
        builder.append(", mdEntryTime=").append(mdEntryTime());
        builder.append(", referenceId=").append(referenceId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
