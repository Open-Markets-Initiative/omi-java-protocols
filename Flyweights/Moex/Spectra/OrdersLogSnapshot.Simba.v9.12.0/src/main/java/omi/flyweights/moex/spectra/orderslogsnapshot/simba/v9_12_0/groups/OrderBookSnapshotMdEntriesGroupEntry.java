package omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.groups;

import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.enums.MdEntryType;
import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.types.Flyweight;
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
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #mdEntryIdOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the entry's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 8;

    /**
     * Where {@link #mdEntryPxOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_OFFSET = 16;

    /**
     * The decimal places of {@link #mdEntryPxOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_DECIMALS = 5;

    /**
     * Where {@link #mdEntrySizeOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OPTIONAL_OFFSET = 24;

    /**
     * Where {@link #tradeIdOptional()} starts, from the entry's start.
     */
    public static final int TRADE_ID_OPTIONAL_OFFSET = 32;

    /**
     * Where {@link #mdFlags()} starts, from the entry's start.
     */
    public static final int MD_FLAGS_OFFSET = 40;

    /**
     * Where {@link #mdFlags2()} starts, from the entry's start.
     */
    public static final int MD_FLAGS_2_OFFSET = 48;

    /**
     * Where {@link #mdEntryType()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 56;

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
     * Order ID
     *
     * @return the value
     */
    public long mdEntryIdOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_ID_OPTIONAL_OFFSET);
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
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_OPTIONAL_DECIMALS
     */
    public long mdEntryPxOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OPTIONAL_OFFSET);
    }

    /**
     * MDEntrySize
     *
     * @return the value
     */
    public long mdEntrySizeOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OPTIONAL_OFFSET);
    }

    /**
     * Trade ID
     *
     * @return the value
     */
    public long tradeIdOptional() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OPTIONAL_OFFSET);
    }

    /**
     * MDFlagsSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long mdFlags() {
        return Codec.getLongLE(buffer, offset + MD_FLAGS_OFFSET);
    }

    /**
     * Day
     *
     * @return bit 0 of {@link #mdFlags()}
     */
    public boolean mdFlagsDay() {
        return (mdFlags() & 1L) != 0L;
    }

    /**
     * IOC
     *
     * @return bit 1 of {@link #mdFlags()}
     */
    public boolean mdFlagsIoc() {
        return ((mdFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * NonQuote
     *
     * @return bit 2 of {@link #mdFlags()}
     */
    public boolean mdFlagsNonQuote() {
        return ((mdFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * 9 unused bits
     *
     * @return bits 3 through 11 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits4To() {
        return (int) ((mdFlags() >>> 3) & 0x1FFL);
    }

    /**
     * EndOfTransaction
     *
     * @return bit 12 of {@link #mdFlags()}
     */
    public boolean mdFlagsEndOfTransaction() {
        return ((mdFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * DueToCrossCancel
     *
     * @return bit 13 of {@link #mdFlags()}
     */
    public boolean mdFlagsDueToCrossCancel() {
        return ((mdFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * SecondLeg
     *
     * @return bit 14 of {@link #mdFlags()}
     */
    public boolean mdFlagsSecondLeg() {
        return ((mdFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * 4 unused bits
     *
     * @return bits 15 through 18 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits16To() {
        return (int) ((mdFlags() >>> 15) & 0xFL);
    }

    /**
     * FOK
     *
     * @return bit 19 of {@link #mdFlags()}
     */
    public boolean mdFlagsFok() {
        return ((mdFlags() >>> 19) & 1L) != 0L;
    }

    /**
     * Replace
     *
     * @return bit 20 of {@link #mdFlags()}
     */
    public boolean mdFlagsReplace() {
        return ((mdFlags() >>> 20) & 1L) != 0L;
    }

    /**
     * Cancel
     *
     * @return bit 21 of {@link #mdFlags()}
     */
    public boolean mdFlagsCancel() {
        return ((mdFlags() >>> 21) & 1L) != 0L;
    }

    /**
     * MassCancel
     *
     * @return bit 22 of {@link #mdFlags()}
     */
    public boolean mdFlagsMassCancel() {
        return ((mdFlags() >>> 22) & 1L) != 0L;
    }

    /**
     * 3 unused bits
     *
     * @return bits 23 through 25 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits24To() {
        return (int) ((mdFlags() >>> 23) & 0x7L);
    }

    /**
     * Negotiated
     *
     * @return bit 26 of {@link #mdFlags()}
     */
    public boolean mdFlagsNegotiated() {
        return ((mdFlags() >>> 26) & 1L) != 0L;
    }

    /**
     * MultiLeg
     *
     * @return bit 27 of {@link #mdFlags()}
     */
    public boolean mdFlagsMultiLeg() {
        return ((mdFlags() >>> 27) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 28 of {@link #mdFlags()}
     */
    public boolean mdFlagsUnusedBit29() {
        return ((mdFlags() >>> 28) & 1L) != 0L;
    }

    /**
     * CrossTrade
     *
     * @return bit 29 of {@link #mdFlags()}
     */
    public boolean mdFlagsCrossTrade() {
        return ((mdFlags() >>> 29) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 30 of {@link #mdFlags()}
     */
    public boolean mdFlagsUnusedBit31() {
        return ((mdFlags() >>> 30) & 1L) != 0L;
    }

    /**
     * NegotiatedMatchByRef
     *
     * @return bit 31 of {@link #mdFlags()}
     */
    public boolean mdFlagsNegotiatedMatchByRef() {
        return ((mdFlags() >>> 31) & 1L) != 0L;
    }

    /**
     * COD
     *
     * @return bit 32 of {@link #mdFlags()}
     */
    public boolean mdFlagsCod() {
        return ((mdFlags() >>> 32) & 1L) != 0L;
    }

    /**
     * 8 unused bits
     *
     * @return bits 33 through 40 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits34To() {
        return (int) ((mdFlags() >>> 33) & 0xFFL);
    }

    /**
     * ActiveSide
     *
     * @return bit 41 of {@link #mdFlags()}
     */
    public boolean mdFlagsActiveSide() {
        return ((mdFlags() >>> 41) & 1L) != 0L;
    }

    /**
     * PassiveSide
     *
     * @return bit 42 of {@link #mdFlags()}
     */
    public boolean mdFlagsPassiveSide() {
        return ((mdFlags() >>> 42) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 43 through 44 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits44To() {
        return (int) ((mdFlags() >>> 43) & 0x3L);
    }

    /**
     * Synthetic
     *
     * @return bit 45 of {@link #mdFlags()}
     */
    public boolean mdFlagsSynthetic() {
        return ((mdFlags() >>> 45) & 1L) != 0L;
    }

    /**
     * RFS
     *
     * @return bit 46 of {@link #mdFlags()}
     */
    public boolean mdFlagsRfs() {
        return ((mdFlags() >>> 46) & 1L) != 0L;
    }

    /**
     * 10 unused bits
     *
     * @return bits 47 through 56 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits48To() {
        return (int) ((mdFlags() >>> 47) & 0x3FFL);
    }

    /**
     * SyntheticPassive
     *
     * @return bit 57 of {@link #mdFlags()}
     */
    public boolean mdFlagsSyntheticPassive() {
        return ((mdFlags() >>> 57) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 58 through 59 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits59To() {
        return (int) ((mdFlags() >>> 58) & 0x3L);
    }

    /**
     * BOC
     *
     * @return bit 60 of {@link #mdFlags()}
     */
    public boolean mdFlagsBoc() {
        return ((mdFlags() >>> 60) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 61 of {@link #mdFlags()}
     */
    public boolean mdFlagsUnusedBit62() {
        return ((mdFlags() >>> 61) & 1L) != 0L;
    }

    /**
     * DuringDiscreteAuction
     *
     * @return bit 62 of {@link #mdFlags()}
     */
    public boolean mdFlagsDuringDiscreteAuction() {
        return ((mdFlags() >>> 62) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 63 of {@link #mdFlags()}
     */
    public boolean mdFlagsReserved() {
        return ((mdFlags() >>> 63) & 1L) != 0L;
    }

    /**
     * MDFlags2Set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long mdFlags2() {
        return Codec.getLongLE(buffer, offset + MD_FLAGS_2_OFFSET);
    }

    /**
     * Zero
     *
     * @return bit 0 of {@link #mdFlags2()}
     */
    public boolean mdFlags2Zero() {
        return (mdFlags2() & 1L) != 0L;
    }

    /**
     * 63 reserved bits
     *
     * @return bits 1 through 63 of {@link #mdFlags2()}
     */
    public long mdFlags2Reserved2To() {
        return (mdFlags2() >>> 1) & 0x7FFFFFFFFFFFFFFFL;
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
        builder.append("mdEntryIdOptional=").append(mdEntryIdOptional());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", mdEntryPxOptional=").append(mdEntryPxOptional());
        builder.append(", mdEntrySizeOptional=").append(mdEntrySizeOptional());
        builder.append(", tradeIdOptional=").append(tradeIdOptional());
        builder.append(", mdFlags=").append(mdFlags());
        builder.append(", mdFlags2=").append(mdFlags2());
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
