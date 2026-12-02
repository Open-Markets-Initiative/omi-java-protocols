package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.SettlementType;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.Side;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.SubBook;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the AddOrderMessage message from the RealTime protocol.
 *
 * <p>
 * Sent to indicate that an anonymous limit or market order is added to the order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Message";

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
     * Where {@link #addOrderFlags()} starts, from the message's start.
     */
    public static final int ADD_ORDER_FLAGS_OFFSET = 33;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 34;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 35;

    /**
     * Where {@link #interestRate()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_OFFSET = 36;

    /**
     * The decimal places of {@link #interestRate()}: its raw integer is the value times ten to this power.
     */
    public static final int INTEREST_RATE_DECIMALS = 4;

    /**
     * Where {@link #term()} starts, from the message's start.
     */
    public static final int TERM_OFFSET = 40;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderMessage() {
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
     * Flags of the Add Order message, which the document labels Flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte addOrderFlags() {
        return buffer.getByte(offset + ADD_ORDER_FLAGS_OFFSET);
    }

    /**
     * Not defined
     *
     * @return bits 0 through 3 of {@link #addOrderFlags()}
     */
    public int addOrderFlagsReserved03() {
        return (int) (addOrderFlags() & 0xFL);
    }

    /**
     * Market order
     *
     * @return bit 4 of {@link #addOrderFlags()}
     */
    public boolean addOrderFlagsMarketOrder() {
        return ((addOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Bulletin Board order book
     *
     * @return bit 5 of {@link #addOrderFlags()}
     */
    public boolean addOrderFlagsBulletinBoard() {
        return ((addOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Not defined
     *
     * @return bits 6 through 7 of {@link #addOrderFlags()}
     */
    public int addOrderFlagsReserved67() {
        return (int) ((addOrderFlags() >>> 6) & 0x3L);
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

    /**
     * Type of settlement. Only valid when Order Book is Block Trade (4).
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Type of settlement. Only valid when Order Book is Block Trade (4).
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Gives the interest rate for a Repo order. Only valid when Order Book is Block Trade (4).
     *
     * @return the raw integer, the value times ten to the power of INTEREST_RATE_DECIMALS
     */
    public int interestRate() {
        return Codec.getIntLE(buffer, offset + INTEREST_RATE_OFFSET);
    }

    /**
     * Gives the term of settlement of the 2nd leg of the Repo. Only valid when Order Book is Block Trade (4).
     *
     * @return the value
     */
    public short term() {
        return (short) (buffer.getByte(offset + TERM_OFFSET) & 0xFF);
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
        builder.append(", addOrderFlags=").append(addOrderFlags());
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", interestRate=").append(interestRate());
        builder.append(", term=").append(term());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
