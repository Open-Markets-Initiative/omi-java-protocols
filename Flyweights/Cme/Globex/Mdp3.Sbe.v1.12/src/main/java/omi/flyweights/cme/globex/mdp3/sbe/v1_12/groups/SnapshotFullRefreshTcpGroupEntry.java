package omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.MdEntryType;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.OpenCloseSettlFlag;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Snapshot Full Refresh Tcp Group.
 *
 * <p>
 * Number of data blocks listed in the Incremental message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SnapshotFullRefreshTcpGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 26;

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
     * Where {@link #tradeableSize()} starts, from the entry's start.
     */
    public static final int TRADEABLE_SIZE_OFFSET = 12;

    /**
     * Where {@link #numberOfOrdersOptional()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #mdPriceLevelOptional()} starts, from the entry's start.
     */
    public static final int MD_PRICE_LEVEL_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #openCloseSettlFlag()} starts, from the entry's start.
     */
    public static final int OPEN_CLOSE_SETTL_FLAG_OFFSET = 21;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 22;

    /**
     * Where {@link #tradingReferenceDate()} starts, from the entry's start.
     */
    public static final int TRADING_REFERENCE_DATE_OFFSET = 23;

    /**
     * Where {@link #settlPriceType()} starts, from the entry's start.
     */
    public static final int SETTL_PRICE_TYPE_OFFSET = 25;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SnapshotFullRefreshTcpGroupEntry() {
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
     * Workup price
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
     * Tradeable qty
     *
     * @return the value
     */
    public int tradeableSize() {
        return Codec.getIntLE(buffer, offset + TRADEABLE_SIZE_OFFSET);
    }

    /**
     * In Book entry - aggregate number of orders at given price level
     *
     * @return the value
     */
    public int numberOfOrdersOptional() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ORDERS_OPTIONAL_OFFSET);
    }

    /**
     * Aggregate book position
     *
     * @return the value
     */
    public byte mdPriceLevelOptional() {
        return buffer.getByte(offset + MD_PRICE_LEVEL_OPTIONAL_OFFSET);
    }

    /**
     * Flag describing IOP and Open Price entries
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseSettlFlagRaw()}
     */
    public OpenCloseSettlFlag openCloseSettlFlag() {
        return OpenCloseSettlFlag.get(openCloseSettlFlagRaw());
    }

    /**
     * Flag describing IOP and Open Price entries
     *
     * @return the value as it was sent
     */
    public short openCloseSettlFlagRaw() {
        return (short) (buffer.getByte(offset + OPEN_CLOSE_SETTL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Market Data entry type
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * Market Data entry type
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdEntryPxOptionalEx=").append(mdEntryPxOptionalEx());
        builder.append(", mdEntrySizeShortOptional=").append(mdEntrySizeShortOptional());
        builder.append(", tradeableSize=").append(tradeableSize());
        builder.append(", numberOfOrdersOptional=").append(numberOfOrdersOptional());
        builder.append(", mdPriceLevelOptional=").append(mdPriceLevelOptional());
        OpenCloseSettlFlag openCloseSettlFlag = openCloseSettlFlag();
        if (openCloseSettlFlag == null) {
            builder.append(", openCloseSettlFlag=").append(openCloseSettlFlagRaw());
        }
        else {
            builder.append(", openCloseSettlFlag=").append(openCloseSettlFlag.name());
        }
        MdEntryType mdEntryType = mdEntryType();
        if (mdEntryType == null) {
            builder.append(", mdEntryType=").append(mdEntryTypeRaw());
        }
        else {
            builder.append(", mdEntryType=").append(mdEntryType.name());
        }
        builder.append(", tradingReferenceDate=").append(tradingReferenceDate());
        builder.append(", settlPriceType=").append(settlPriceType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
