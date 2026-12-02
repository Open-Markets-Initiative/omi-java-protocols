package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.Side;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Codec;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Flyweight;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;

/**
 * Represents the ImpliedOrderReplacedMessage message from the Ntp protocol.
 *
 * <p>
 * This message notifies the subscriber that an existing implied order is to be replaced when the implied price, volume or priority has changed due to a price or volume movement of “real” orders for a side of a single Tradeable Instrument Id
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ImpliedOrderReplacedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Implied Order Replaced Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #tradeableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADEABLE_INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 10;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 11;

    /**
     * Where {@link #orderBookPriority()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_PRIORITY_OFFSET = 19;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 27;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 31;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ImpliedOrderReplacedMessage() {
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
     * Nanoseconds portion of the Nanoseconds, accurate to 1,000 nanoseconds.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date. Represented as number of days since 1 January 1970.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the Order Book.
     *
     * @return the value
     */
    public long tradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Type of order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Public order id of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Time priority of this order within the order book.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderBookPriority() {
        return Codec.getLongBE(buffer, offset + ORDER_BOOK_PRIORITY_OFFSET);
    }

    /**
     * Number of lots added to the book (all volume is visible).
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeableInstrumentId=").append(tradeableInstrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderBookPriority=").append(Long.toUnsignedString(orderBookPriority()));
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
