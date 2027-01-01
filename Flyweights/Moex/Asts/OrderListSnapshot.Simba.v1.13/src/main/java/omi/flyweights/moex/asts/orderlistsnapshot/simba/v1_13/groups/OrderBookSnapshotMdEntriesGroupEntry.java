package omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.groups;

import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.enums.MdEntryType;
import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.types.Codec;
import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Order Book Snapshot Md Entries Group.
 *
 * <p>
 * NoMDEntries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrderBookSnapshotMdEntriesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #mdEntryId()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_ID_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the entry's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 8;

    /**
     * Where {@link #mdEntryPx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #mdEntryPx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_DECIMALS = 9;

    /**
     * Where {@link #mdEntrySize()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 24;

    /**
     * Where {@link #mdFlags()} starts, from the entry's start.
     */
    public static final int MD_FLAGS_OFFSET = 32;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 36;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrderBookSnapshotMdEntriesGroupEntry() {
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
     * MDEntryID
     *
     * @return the value
     */
    public long mdEntryId() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_ID_OFFSET);
    }

    /**
     * TransactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * MDEntryPx
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_DECIMALS
     */
    public long mdEntryPx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OFFSET);
    }

    /**
     * MDEntrySize
     *
     * @return the value
     */
    public long mdEntrySize() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OFFSET);
    }

    /**
     * MDFlagSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int mdFlags() {
        return Codec.getIntLE(buffer, offset + MD_FLAGS_OFFSET);
    }

    /**
     * Order
     *
     * @return bit 0 of {@link #mdFlags()}
     */
    public boolean mdFlagsOrder() {
        return (mdFlags() & 1L) != 0L;
    }

    /**
     * Quote
     *
     * @return bit 1 of {@link #mdFlags()}
     */
    public boolean mdFlagsQuote() {
        return ((mdFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * MarketInAuction
     *
     * @return bit 2 of {@link #mdFlags()}
     */
    public boolean mdFlagsMarketInAuction() {
        return ((mdFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * LastFragment
     *
     * @return bit 3 of {@link #mdFlags()}
     */
    public boolean mdFlagsMdLastFragment() {
        return ((mdFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Negotiated
     *
     * @return bit 4 of {@link #mdFlags()}
     */
    public boolean mdFlagsNegotiated() {
        return ((mdFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Confirmed
     *
     * @return bit 5 of {@link #mdFlags()}
     */
    public boolean mdFlagsConfirmed() {
        return ((mdFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * DarkPool
     *
     * @return bit 6 of {@link #mdFlags()}
     */
    public boolean mdFlagsDarkPool() {
        return ((mdFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * AuctionResult
     *
     * @return bit 7 of {@link #mdFlags()}
     */
    public boolean mdFlagsAuctionResult() {
        return ((mdFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * 24 reserved bits
     *
     * @return bits 8 through 31 of {@link #mdFlags()}
     */
    public int mdFlagsReserved9To() {
        return (int) ((mdFlags() >>> 8) & 0xFFFFFFL);
    }

    /**
     * MDEntryType
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * MDEntryType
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
        builder.append("mdEntryId=").append(mdEntryId());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", mdEntryPx=").append(mdEntryPx());
        builder.append(", mdEntrySize=").append(mdEntrySize());
        builder.append(", mdFlags=").append(mdFlags());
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
