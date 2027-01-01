package omi.flyweights.cme.globex.mdp3.sbe.v1_11.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums.MdEntryTypeBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_11.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Snapshot Full Refresh Order Book Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SnapshotFullRefreshOrderBookGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #mdOrderPriorityOptional()} starts, from the entry's start.
     */
    public static final int MD_ORDER_PRIORITY_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #mdEntryPxEx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_EX_OFFSET = 16;

    /**
     * The decimal places of {@link #mdEntryPxEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_EX_DECIMALS = 9;

    /**
     * Where {@link #mdDisplayQty()} starts, from the entry's start.
     */
    public static final int MD_DISPLAY_QTY_OFFSET = 24;

    /**
     * Where {@link #mdEntryTypeBook()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_BOOK_OFFSET = 28;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SnapshotFullRefreshOrderBookGroupEntry() {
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
     * Unique Order ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order priority for execution on the order book
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdOrderPriorityOptional() {
        return Codec.getLongLE(buffer, offset + MD_ORDER_PRIORITY_OPTIONAL_OFFSET);
    }

    /**
     * Trade price
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_EX_DECIMALS
     */
    public long mdEntryPxEx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_EX_OFFSET);
    }

    /**
     * Visible order qty
     *
     * @return the value
     */
    public int mdDisplayQty() {
        return Codec.getIntLE(buffer, offset + MD_DISPLAY_QTY_OFFSET);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", mdOrderPriorityOptional=").append(Long.toUnsignedString(mdOrderPriorityOptional()));
        builder.append(", mdEntryPxEx=").append(mdEntryPxEx());
        builder.append(", mdDisplayQty=").append(mdDisplayQty());
        MdEntryTypeBook mdEntryTypeBook = mdEntryTypeBook();
        if (mdEntryTypeBook == null) {
            builder.append(", mdEntryTypeBook=").append(mdEntryTypeBookRaw());
        }
        else {
            builder.append(", mdEntryTypeBook=").append(mdEntryTypeBook.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
