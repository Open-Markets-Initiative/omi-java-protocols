package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.messages.application;

import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums.OrderType;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Codec;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Flyweight;
import omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.types.Message;

/**
 * Represents the OrderModificationMessage message from the MtbtNdal protocol.
 *
 * <p>
 * For every order modification request, this message is sent. Modifications must be handled on the basis of Order Id and not on Price; one whose original Order Id is not found should be treated as a New Order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 16;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 20;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 25;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModificationMessage() {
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
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Day Unique Order Reference Number
     *
     * @return the whole number the double carries, or -1 when {@link #orderIdRaw()} is no whole number from 0 to 2^53
     */
    public long orderId() {
        double carried = orderIdRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Day Unique Order Reference Number
     *
     * @return the double as it was sent
     */
    public double orderIdRaw() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET));
    }

    /**
     * Unique Contract Identifier
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntLE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Order Type Values
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Order Type Values
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price of the order (In cents), at which the order is placed, in multiples of the tick size; divided by 10000 for converting into USD
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity of the order
     *
     * @return the value
     */
    public int quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        long orderId = orderId();
        if (orderId < 0) {
            builder.append(", orderId=").append(orderIdRaw());
        }
        else {
            builder.append(", orderId=").append(orderId);
        }
        builder.append(", token=").append(token());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
