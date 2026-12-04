package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.BookLevel;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.SubBook;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;

/**
 * Represents the OrderBookClearMessage message from the MarketData protocol.
 *
 * <p>
 * Sent to instruct the recipient to discard every order held for an instrument on the named book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookClearMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Clear Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 8;

    /**
     * Where {@link #bookLevel()} starts, from the message's start.
     */
    public static final int BOOK_LEVEL_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookClearMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Nanoseconds since the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order book to be cleared.
     *
     * @return the value, or null when the protocol declares none for {@link #subBookRaw()}
     */
    public SubBook subBook() {
        return SubBook.get(subBookRaw());
    }

    /**
     * Order book to be cleared.
     *
     * @return the value as it was sent
     */
    public short subBookRaw() {
        return (short) (buffer.getByte(offset + SUB_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Whether the book being cleared is order by order or top of book.
     *
     * @return the value, or null when the protocol declares none for {@link #bookLevelRaw()}
     */
    public BookLevel bookLevel() {
        return BookLevel.get(bookLevelRaw());
    }

    /**
     * Whether the book being cleared is order by order or top of book.
     *
     * @return the value as it was sent
     */
    public char bookLevelRaw() {
        return (char) (buffer.getByte(offset + BOOK_LEVEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        BookLevel bookLevel = bookLevel();
        if (bookLevel == null) {
            builder.append(", bookLevel=").append(bookLevelRaw());
        }
        else {
            builder.append(", bookLevel=").append(bookLevel.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
