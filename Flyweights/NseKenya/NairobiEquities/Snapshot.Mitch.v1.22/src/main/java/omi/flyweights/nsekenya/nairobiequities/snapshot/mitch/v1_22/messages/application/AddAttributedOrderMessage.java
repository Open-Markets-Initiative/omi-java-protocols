package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums.Side;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums.SubBook;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.TextView;

/**
 * Represents the AddAttributedOrderMessage message from the Snapshot protocol.
 *
 * <p>
 * Indicates that an attributable limit order is added to the order book. The identity of the submitting firm is included in the message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddAttributedOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Attributed Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 13;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 17;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #attribution()} starts, from the message's start.
     */
    public static final int ATTRIBUTION_OFFSET = 33;

    /**
     * Where {@link #addAttributedOrderFlags()} starts, from the message's start.
     */
    public static final int ADD_ATTRIBUTED_ORDER_FLAGS_OFFSET = 39;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 40;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView attributionView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddAttributedOrderMessage() {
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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Displayed quantity of the order.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Identity of firm that submitted the order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView attribution() {
        return attributionView.wrap(buffer, offset + ATTRIBUTION_OFFSET);
    }

    /**
     * Identity of firm that submitted the order.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long attributionRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ATTRIBUTION_OFFSET);
    }

    /**
     * Flags of the Add Attributed Order message, which the document labels Flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte addAttributedOrderFlags() {
        return buffer.getByte(offset + ADD_ATTRIBUTED_ORDER_FLAGS_OFFSET);
    }

    /**
     * Not defined
     *
     * @return bits 0 through 4 of {@link #addAttributedOrderFlags()}
     */
    public int addAttributedOrderFlagsReserved04() {
        return (int) (addAttributedOrderFlags() & 0x1FL);
    }

    /**
     * Bulletin Board order book
     *
     * @return bit 5 of {@link #addAttributedOrderFlags()}
     */
    public boolean addAttributedOrderFlagsBulletinBoard() {
        return ((addAttributedOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Not defined
     *
     * @return bits 6 through 7 of {@link #addAttributedOrderFlags()}
     */
    public int addAttributedOrderFlagsReserved67() {
        return (int) ((addAttributedOrderFlags() >>> 6) & 0x3L);
    }

    /**
     * Order book the status relates to.
     *
     * @return the value, or null when the protocol declares none for {@link #subBookRaw()}
     */
    public SubBook subBook() {
        return SubBook.get(subBookRaw());
    }

    /**
     * Order book the status relates to.
     *
     * @return the value as it was sent
     */
    public short subBookRaw() {
        return (short) (buffer.getByte(offset + SUB_BOOK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(price());
        builder.append(", attribution=").append(attribution());
        builder.append(", addAttributedOrderFlags=").append(addAttributedOrderFlags());
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
