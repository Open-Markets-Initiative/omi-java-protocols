package omi.flyweights.cme.globex.mdp3.sbe.v1_10.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums.MdEntryTypeBook;
import omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums.MdUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_10.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_10.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Order Book Group.
 *
 * <p>
 * Number of entries in Market Data message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshOrderBookGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #orderIdOptional()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #mdOrderPriorityOptional()} starts, from the entry's start.
     */
    public static final int MD_ORDER_PRIORITY_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #mdEntryPxOptionalEx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_EX_OFFSET = 16;

    /**
     * The decimal places of {@link #mdEntryPxOptionalEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_EX_DECIMALS = 9;

    /**
     * Where {@link #mdDisplayQtyOptional()} starts, from the entry's start.
     */
    public static final int MD_DISPLAY_QTY_OPTIONAL_OFFSET = 24;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 28;

    /**
     * Where {@link #mdUpdateAction()} starts, from the entry's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 32;

    /**
     * Where {@link #mdEntryTypeBook()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_TYPE_BOOK_OFFSET = 33;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshOrderBookGroupEntry() {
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
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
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
     * Workup price
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_OPTIONAL_EX_DECIMALS
     */
    public long mdEntryPxOptionalEx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OPTIONAL_EX_OFFSET);
    }

    /**
     * Visible qty of order
     *
     * @return the value
     */
    public int mdDisplayQtyOptional() {
        return Codec.getIntLE(buffer, offset + MD_DISPLAY_QTY_OPTIONAL_OFFSET);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", mdOrderPriorityOptional=").append(Long.toUnsignedString(mdOrderPriorityOptional()));
        builder.append(", mdEntryPxOptionalEx=").append(mdEntryPxOptionalEx());
        builder.append(", mdDisplayQtyOptional=").append(mdDisplayQtyOptional());
        builder.append(", securityId=").append(securityId());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
