package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.groups.BookEntryEntry;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.groups.BookEntryList;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.Message;

/**
 * Represents the AggregateOrderBookUpdateMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * The aggregate order book is sent whenever there is a orderbook change
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AggregateOrderBookUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Aggregate Order Book Update Message";

    /**
     * The least length of the message in bytes, with no Book Entry entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #noEntries()} starts, from the message's start.
     */
    public static final int NO_ENTRIES_OFFSET = 7;

    /**
     * Where {@link #bookEntry()} starts, from the message's start.
     */
    public static final int BOOK_ENTRY_OFFSET = 8;

    private final BookEntryList bookEntryList = new BookEntryList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AggregateOrderBookUpdateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Book Entry entries as {@link #noEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = BOOK_ENTRY_OFFSET + (long) noEntries() * BookEntryEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of book entries within the message
     *
     * @return the value
     */
    public short noEntries() {
        return (short) (buffer.getByte(offset + NO_ENTRIES_OFFSET) & 0xFF);
    }

    /**
     * The aggregate order book is sent whenever there is a orderbook change
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEntries()} counts
     */
    public BookEntryList bookEntry() {
        return bookEntryList.wrap(buffer, offset + BOOK_ENTRY_OFFSET, (int) noEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", noEntries=").append(noEntries());
        builder.append(", bookEntry=[");
        BookEntryList entries = bookEntry();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
