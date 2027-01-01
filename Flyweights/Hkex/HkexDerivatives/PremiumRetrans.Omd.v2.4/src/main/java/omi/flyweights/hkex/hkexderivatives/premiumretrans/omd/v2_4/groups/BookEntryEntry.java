package omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.groups;

import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.enums.BookEntrySide;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.enums.UpdateAction;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v2_4.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Book Entry.
 *
 * <p>
 * The aggregate order book is sent whenever there is a orderbook change
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BookEntryEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #aggregateQuantity()} starts, from the entry's start.
     */
    public static final int AGGREGATE_QUANTITY_OFFSET = 0;

    /**
     * Where {@link #aggregateImpQuantity()} starts, from the entry's start.
     */
    public static final int AGGREGATE_IMP_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * Where {@link #numberOfOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ORDERS_OFFSET = 16;

    /**
     * Where {@link #bookEntrySide()} starts, from the entry's start.
     */
    public static final int BOOK_ENTRY_SIDE_OFFSET = 18;

    /**
     * Where {@link #priceLevel()} starts, from the entry's start.
     */
    public static final int PRICE_LEVEL_OFFSET = 20;

    /**
     * Where {@link #updateAction()} starts, from the entry's start.
     */
    public static final int UPDATE_ACTION_OFFSET = 21;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BookEntryEntry() {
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
     * Aggregated quantity of normal order at this Price Level
     *
     * @return the value
     */
    public long aggregateQuantity() {
        return Codec.getIntLE(buffer, offset + AGGREGATE_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Aggregated implied quantity at this Price Level
     *
     * @return the value
     */
    public long aggregateImpQuantity() {
        return Codec.getIntLE(buffer, offset + AGGREGATE_IMP_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Traded Price. Decimal places determined from Class Definition field DecimalInPrice. Null means N/A.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of normal orders; 0 when only implied quantity is presented, but no normal order, at this Price Level
     *
     * @return the value
     */
    public int numberOfOrders() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #bookEntrySideRaw()}
     */
    public BookEntrySide bookEntrySide() {
        return BookEntrySide.get(bookEntrySideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public short bookEntrySideRaw() {
        return (short) (buffer.getByte(offset + BOOK_ENTRY_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the price level (within top 10) of the information carried in the message
     *
     * @return the value
     */
    public short priceLevel() {
        return (short) (buffer.getByte(offset + PRICE_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Type of market data update action
     *
     * @return the value, or null when the protocol declares none for {@link #updateActionRaw()}
     */
    public UpdateAction updateAction() {
        return UpdateAction.get(updateActionRaw());
    }

    /**
     * Type of market data update action
     *
     * @return the value as it was sent
     */
    public short updateActionRaw() {
        return (short) (buffer.getByte(offset + UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("aggregateQuantity=").append(aggregateQuantity());
        builder.append(", aggregateImpQuantity=").append(aggregateImpQuantity());
        builder.append(", price=").append(price());
        builder.append(", numberOfOrders=").append(numberOfOrders());
        BookEntrySide bookEntrySide = bookEntrySide();
        if (bookEntrySide == null) {
            builder.append(", bookEntrySide=").append(bookEntrySideRaw());
        }
        else {
            builder.append(", bookEntrySide=").append(bookEntrySide.name());
        }
        builder.append(", priceLevel=").append(priceLevel());
        UpdateAction updateAction = updateAction();
        if (updateAction == null) {
            builder.append(", updateAction=").append(updateActionRaw());
        }
        else {
            builder.append(", updateAction=").append(updateAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
