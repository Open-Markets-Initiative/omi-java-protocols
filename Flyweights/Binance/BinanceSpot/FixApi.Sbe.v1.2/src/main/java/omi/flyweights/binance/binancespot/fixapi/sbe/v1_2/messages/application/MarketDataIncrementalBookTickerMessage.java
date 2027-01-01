package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.groups.BookTickerMdEntriesAsksGroupEntry;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.groups.BookTickerMdEntriesAsksGroupList;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.groups.BookTickerMdEntriesBidsGroupEntry;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.groups.BookTickerMdEntriesBidsGroupList;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.types.TextView;

/**
 * Represents the MarketDataIncrementalBookTickerMessage message from the FixApi protocol.
 *
 * <p>
 * MarketDataIncrementalBookTickerMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataIncrementalBookTickerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Incremental Book Ticker Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 15;

    /**
     * Where {@link #lastBookUpdateId()} starts, from the message's start.
     */
    public static final int LAST_BOOK_UPDATE_ID_OFFSET = 0;

    /**
     * Where {@link #priceExponent()} starts, from the message's start.
     */
    public static final int PRICE_EXPONENT_OFFSET = 8;

    /**
     * Where {@link #qtyExponent()} starts, from the message's start.
     */
    public static final int QTY_EXPONENT_OFFSET = 9;

    /**
     * Where {@link #bookTickerMdEntriesBidsGroupsBlockLengthUint()} starts, from the message's start.
     */
    public static final int BOOK_TICKER_MD_ENTRIES_BIDS_GROUPS_BLOCK_LENGTH_UINT_OFFSET = 10;

    /**
     * Where {@link #bookTickerMdEntriesBidsGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int BOOK_TICKER_MD_ENTRIES_BIDS_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 11;

    /**
     * Where {@link #bookTickerMdEntriesBidsGroup()} starts, from the message's start.
     */
    public static final int BOOK_TICKER_MD_ENTRIES_BIDS_GROUP_OFFSET = 12;

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private final BookTickerMdEntriesBidsGroupList bookTickerMdEntriesBidsGroupList = new BookTickerMdEntriesBidsGroupList();

    private final BookTickerMdEntriesAsksGroupList bookTickerMdEntriesAsksGroupList = new BookTickerMdEntriesAsksGroupList();

    private int bookTickerMdEntriesBidsGroupStart;

    private int bookTickerMdEntriesBidsGroupCount;

    private int bookTickerMdEntriesBidsGroupStride;

    private int bookTickerMdEntriesBidsGroupEnd;

    private int bookTickerMdEntriesAsksGroupStart;

    private int bookTickerMdEntriesAsksGroupCount;

    private int bookTickerMdEntriesAsksGroupStride;

    private int bookTickerMdEntriesAsksGroupEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataIncrementalBookTickerMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = BOOK_TICKER_MD_ENTRIES_BIDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = bookTickerMdEntriesBidsGroupsNumInGroupUint();
        stride = bookTickerMdEntriesBidsGroupsBlockLengthUint();
        if (stride < BookTickerMdEntriesBidsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Data Incremental Book Ticker Message states its Book Ticker Md Entries Bids Group entries are " + stride + " bytes, fewer than the " + BookTickerMdEntriesBidsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        bookTickerMdEntriesBidsGroupStart = (int) at;
        bookTickerMdEntriesBidsGroupCount = (int) count;
        bookTickerMdEntriesBidsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        bookTickerMdEntriesBidsGroupEnd = (int) at;

        at = bookTickerMdEntriesBidsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = bookTickerMdEntriesAsksGroupsNumInGroupUint();
        stride = bookTickerMdEntriesAsksGroupsBlockLengthUint();
        if (stride < BookTickerMdEntriesAsksGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Data Incremental Book Ticker Message states its Book Ticker Md Entries Asks Group entries are " + stride + " bytes, fewer than the " + BookTickerMdEntriesAsksGroupEntry.BYTE_LENGTH + " this library reads");
        }
        bookTickerMdEntriesAsksGroupStart = (int) at;
        bookTickerMdEntriesAsksGroupCount = (int) count;
        bookTickerMdEntriesAsksGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        bookTickerMdEntriesAsksGroupEnd = (int) at;

        at = bookTickerMdEntriesAsksGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Market Data Incremental Book Ticker Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * LastBookUpdateID
     *
     * @return the value
     */
    public long lastBookUpdateId() {
        return Codec.getLongLE(buffer, offset + LAST_BOOK_UPDATE_ID_OFFSET);
    }

    /**
     * PriceExponent
     *
     * @return the value
     */
    public byte priceExponent() {
        return buffer.getByte(offset + PRICE_EXPONENT_OFFSET);
    }

    /**
     * QtyExponent
     *
     * @return the value
     */
    public byte qtyExponent() {
        return buffer.getByte(offset + QTY_EXPONENT_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short bookTickerMdEntriesBidsGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + BOOK_TICKER_MD_ENTRIES_BIDS_GROUPS_BLOCK_LENGTH_UINT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short bookTickerMdEntriesBidsGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + BOOK_TICKER_MD_ENTRIES_BIDS_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short bookTickerMdEntriesAsksGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + offsetOfBookTickerMdEntriesAsksGroupsBlockLengthUint()) & 0xFF);
    }

    private int offsetOfBookTickerMdEntriesAsksGroupsBlockLengthUint() {
        return bookTickerMdEntriesBidsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short bookTickerMdEntriesAsksGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + offsetOfBookTickerMdEntriesAsksGroupsNumInGroupUint()) & 0xFF);
    }

    private int offsetOfBookTickerMdEntriesAsksGroupsNumInGroupUint() {
        return bookTickerMdEntriesBidsGroupEnd + 1;
    }

    /**
     * Symbol Length
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + offsetOfSymbolSymbolLength()) & 0xFF);
    }

    private int offsetOfSymbolSymbolLength() {
        return bookTickerMdEntriesAsksGroupEnd;
    }

    /**
     * Symbol Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolData() {
        return symbolDataView.wrap(buffer, offset + offsetOfSymbolData(), symbolDataEnd - symbolDataStart);
    }

    private int offsetOfSymbolData() {
        return bookTickerMdEntriesAsksGroupEnd + 1;
    }

    /**
     * MDEntriesBids
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #bookTickerMdEntriesBidsGroupsNumInGroupUint()} counts
     */
    public BookTickerMdEntriesBidsGroupList bookTickerMdEntriesBidsGroup() {
        return bookTickerMdEntriesBidsGroupList.wrap(buffer, offset + bookTickerMdEntriesBidsGroupStart, bookTickerMdEntriesBidsGroupCount, bookTickerMdEntriesBidsGroupStride);
    }

    /**
     * MDEntriesAsks
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #bookTickerMdEntriesAsksGroupsNumInGroupUint()} counts
     */
    public BookTickerMdEntriesAsksGroupList bookTickerMdEntriesAsksGroup() {
        return bookTickerMdEntriesAsksGroupList.wrap(buffer, offset + bookTickerMdEntriesAsksGroupStart, bookTickerMdEntriesAsksGroupCount, bookTickerMdEntriesAsksGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastBookUpdateId=").append(lastBookUpdateId());
        builder.append(", priceExponent=").append(priceExponent());
        builder.append(", qtyExponent=").append(qtyExponent());
        builder.append(", bookTickerMdEntriesBidsGroupsBlockLengthUint=").append(bookTickerMdEntriesBidsGroupsBlockLengthUint());
        builder.append(", bookTickerMdEntriesBidsGroupsNumInGroupUint=").append(bookTickerMdEntriesBidsGroupsNumInGroupUint());
        builder.append(", bookTickerMdEntriesAsksGroupsBlockLengthUint=").append(bookTickerMdEntriesAsksGroupsBlockLengthUint());
        builder.append(", bookTickerMdEntriesAsksGroupsNumInGroupUint=").append(bookTickerMdEntriesAsksGroupsNumInGroupUint());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        builder.append(", bookTickerMdEntriesBidsGroup=[");
        BookTickerMdEntriesBidsGroupList entries = bookTickerMdEntriesBidsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", bookTickerMdEntriesAsksGroup=[");
        BookTickerMdEntriesAsksGroupList entries1 = bookTickerMdEntriesAsksGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
