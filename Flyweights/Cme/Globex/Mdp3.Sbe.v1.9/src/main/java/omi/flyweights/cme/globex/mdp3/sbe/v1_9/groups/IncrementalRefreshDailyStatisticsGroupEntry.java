package omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_9.enums.MdEntryTypeDailyStatistics;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.enums.MdUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Daily Statistics Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshDailyStatisticsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #mdEntryPxOptionalEx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_EX_OFFSET = 0;

    /**
     * The decimal places of {@link #mdEntryPxOptionalEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_EX_DECIMALS = 9;

    /**
     * Where {@link #mdEntrySizeShortOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_SHORT_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 12;

    /**
     * Where {@link #rptSeq()} starts, from the entry's start.
     */
    public static final int RPT_SEQ_OFFSET = 16;

    /**
     * Where {@link #tradingReferenceDate()} starts, from the entry's start.
     */
    public static final int TRADING_REFERENCE_DATE_OFFSET = 20;

    /**
     * Where {@link #settlPriceType()} starts, from the entry's start.
     */
    public static final int SETTL_PRICE_TYPE_OFFSET = 22;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 23;

    /**
     * Where {@link #mdEntryTypeDailyStatistics()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_DAILY_STATISTICS_OFFSET = 24;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshDailyStatisticsGroupEntry() {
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
     * Market Data entry price
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_OPTIONAL_EX_DECIMALS
     */
    public long mdEntryPxOptionalEx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OPTIONAL_EX_OFFSET);
    }

    /**
     * Market Data entry size
     *
     * @return the value
     */
    public int mdEntrySizeShortOptional() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_SIZE_SHORT_OPTIONAL_OFFSET);
    }

    /**
     * Unique instrument ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Sequence number of the last Market Data entry processed for the instrument
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates session date corresponding to the settlement price in tag 1150-TradingReferencePrice
     *
     * @return the value
     */
    public int tradingReferenceDate() {
        return Codec.getShortLE(buffer, offset + TRADING_REFERENCE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * SettlPriceType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte settlPriceType() {
        return buffer.getByte(offset + SETTL_PRICE_TYPE_OFFSET);
    }

    /**
     * FinalDaily
     *
     * @return bit 0 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeFinalDaily() {
        return (settlPriceType() & 1L) != 0L;
    }

    /**
     * Actual
     *
     * @return bit 1 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeActual() {
        return ((settlPriceType() >>> 1) & 1L) != 0L;
    }

    /**
     * Rounded
     *
     * @return bit 2 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeRounded() {
        return ((settlPriceType() >>> 2) & 1L) != 0L;
    }

    /**
     * Intraday
     *
     * @return bit 3 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeIntraday() {
        return ((settlPriceType() >>> 3) & 1L) != 0L;
    }

    /**
     * 3 reserved bits
     *
     * @return bits 4 through 6 of {@link #settlPriceType()}
     */
    public int settlPriceTypeReserved5To() {
        return (int) ((settlPriceType() >>> 4) & 0x7L);
    }

    /**
     * NullValue
     *
     * @return bit 7 of {@link #settlPriceType()}
     */
    public boolean settlPriceTypeNullValue() {
        return ((settlPriceType() >>> 7) & 1L) != 0L;
    }

    /**
     * Market Data update action
     *
     * @return the value, or null when the protocol declares none for {@link #mdUpdateActionRaw()}
     */
    public MdUpdateAction mdUpdateAction() {
        return MdUpdateAction.get(mdUpdateActionRaw());
    }

    /**
     * Market Data update action
     *
     * @return the value as it was sent
     */
    public short mdUpdateActionRaw() {
        return (short) (buffer.getByte(offset + MD_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Market Data entry type
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeDailyStatisticsRaw()}
     */
    public MdEntryTypeDailyStatistics mdEntryTypeDailyStatistics() {
        return MdEntryTypeDailyStatistics.get(mdEntryTypeDailyStatisticsRaw());
    }

    /**
     * Market Data entry type
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeDailyStatisticsRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_DAILY_STATISTICS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdEntryPxOptionalEx=").append(mdEntryPxOptionalEx());
        builder.append(", mdEntrySizeShortOptional=").append(mdEntrySizeShortOptional());
        builder.append(", securityId=").append(securityId());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", tradingReferenceDate=").append(tradingReferenceDate());
        builder.append(", settlPriceType=").append(settlPriceType());
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append(", mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append(", mdUpdateAction=").append(mdUpdateAction.name());
        }
        MdEntryTypeDailyStatistics mdEntryTypeDailyStatistics = mdEntryTypeDailyStatistics();
        if (mdEntryTypeDailyStatistics == null) {
            builder.append(", mdEntryTypeDailyStatistics=").append(mdEntryTypeDailyStatisticsRaw());
        }
        else {
            builder.append(", mdEntryTypeDailyStatistics=").append(mdEntryTypeDailyStatistics.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
