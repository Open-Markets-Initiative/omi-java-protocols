package omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums.MdEntryType;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums.OpenCloseSettlFlag;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Snapshot Full Refresh Long Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SnapshotFullRefreshLongGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #mdEntryPxOptionalEx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_EX_OFFSET = 0;

    /**
     * The decimal places of {@link #mdEntryPxOptionalEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_EX_DECIMALS = 9;

    /**
     * Where {@link #mdEntrySizeOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #numberOfOrdersOptional()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #mdPriceLevelUnsignedOptional()} starts, from the entry's start.
     */
    public static final int MD_PRICE_LEVEL_UNSIGNED_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #openCloseSettlFlag()} starts, from the entry's start.
     */
    public static final int OPEN_CLOSE_SETTL_FLAG_OFFSET = 21;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 22;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SnapshotFullRefreshLongGroupEntry() {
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
     * Aggregate booked qty at price level, notional
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdEntrySizeOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OPTIONAL_OFFSET);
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
     * Aggregate book level
     *
     * @return the value
     */
    public short mdPriceLevelUnsignedOptional() {
        return (short) (buffer.getByte(offset + MD_PRICE_LEVEL_UNSIGNED_OPTIONAL_OFFSET) & 0xFF);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdEntryPxOptionalEx=").append(mdEntryPxOptionalEx());
        builder.append(", mdEntrySizeOptional=").append(Long.toUnsignedString(mdEntrySizeOptional()));
        builder.append(", numberOfOrdersOptional=").append(numberOfOrdersOptional());
        builder.append(", mdPriceLevelUnsignedOptional=").append(mdPriceLevelUnsignedOptional());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
