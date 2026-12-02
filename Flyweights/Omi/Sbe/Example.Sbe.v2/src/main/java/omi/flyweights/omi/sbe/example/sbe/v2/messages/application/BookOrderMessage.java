package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.enums.ExchangeId;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.Side;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;
import omi.flyweights.omi.sbe.example.sbe.v2.types.TextView;

/**
 * Represents the BookOrderMessage message from the Example protocol.
 *
 * <p>
 * BookOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BookOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Book Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #unitId()} starts, from the message's start.
     */
    public static final int UNIT_ID_OFFSET = 4;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #bookId()} starts, from the message's start.
     */
    public static final int BOOK_ID_OFFSET = 14;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 22;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 30;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 46;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 47;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 55;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 59;

    /**
     * Where {@link #priority()} starts, from the message's start.
     */
    public static final int PRIORITY_OFFSET = 67;

    /**
     * Where {@link #implied()} starts, from the message's start.
     */
    public static final int IMPLIED_OFFSET = 75;

    private final TextView symbolView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BookOrderMessage() {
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
     * exchangeId
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * exchangeId
     *
     * @return the value as it was sent
     */
    public long exchangeIdRaw() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * unitId
     *
     * @return the value
     */
    public int unitId() {
        return Codec.getShortLE(buffer, offset + UNIT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * instrumentId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * bookId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bookId() {
        return Codec.getLongLE(buffer, offset + BOOK_ID_OFFSET);
    }

    /**
     * orderId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * size
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * priority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long priority() {
        return Codec.getLongLE(buffer, offset + PRIORITY_OFFSET);
    }

    /**
     * implied
     *
     * @return the value
     */
    public short implied() {
        return (short) (buffer.getByte(offset + IMPLIED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append("exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append("exchangeId=").append(exchangeId.name());
        }
        builder.append(", unitId=").append(unitId());
        builder.append(", instrumentId=").append(Long.toUnsignedString(instrumentId()));
        builder.append(", bookId=").append(Long.toUnsignedString(bookId()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", symbol=").append(symbol());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", priority=").append(Long.toUnsignedString(priority()));
        builder.append(", implied=").append(implied());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
