package omi.flyweights.cme.globex.mdp3.sbe.v1_10.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums.MdEntryTypeBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums.MdUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_10.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_10.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Book Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshBookGroupEntry extends Flyweight {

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
     * Where {@link #numberOfOrdersOptional()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #mdPriceLevel()} starts, from the entry's start.
     */
    public static final int MD_PRICE_LEVEL_OFFSET = 24;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 25;

    /**
     * Where {@link #mdEntryTypeBook()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_BOOK_OFFSET = 26;

    /**
     * Where {@link #tradeableSize()} starts, from the entry's start.
     */
    public static final int TRADEABLE_SIZE_OFFSET = 27;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshBookGroupEntry() {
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
     * Security ID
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
    public short mdPriceLevel() {
        return (short) (buffer.getByte(offset + MD_PRICE_LEVEL_OFFSET) & 0xFF);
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
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeBookRaw()}
     */
    public MdEntryTypeBook mdEntryTypeBook() {
        return MdEntryTypeBook.get(mdEntryTypeBookRaw());
    }

    /**
     * Market Data entry type
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeBookRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_BOOK_OFFSET) & 0xFF);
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
        builder.append(", numberOfOrdersOptional=").append(numberOfOrdersOptional());
        builder.append(", mdPriceLevel=").append(mdPriceLevel());
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append(", mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append(", mdUpdateAction=").append(mdUpdateAction.name());
        }
        MdEntryTypeBook mdEntryTypeBook = mdEntryTypeBook();
        if (mdEntryTypeBook == null) {
            builder.append(", mdEntryTypeBook=").append(mdEntryTypeBookRaw());
        }
        else {
            builder.append(", mdEntryTypeBook=").append(mdEntryTypeBook.name());
        }
        builder.append(", tradeableSize=").append(tradeableSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
