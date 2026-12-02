package omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.messages.application;

import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.enums.LotType;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.enums.Side;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.types.Codec;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.types.Flyweight;
import omi.flyweights.sgx.titandt.depthofbook.glimpse.v1_4.types.Message;

/**
 * Represents the AddOrderMessage message from the DepthOfBook protocol.
 *
 * <p>
 * A new order has been accepted and added to the displayable book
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
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #orderBookPosition()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_POSITION_OFFSET = 17;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 29;

    /**
     * Where {@link #orderAttributes()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTES_OFFSET = 33;

    /**
     * Where {@link #lotType()} starts, from the message's start.
     */
    public static final int LOT_TYPE_OFFSET = 35;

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
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The identifier assigned to the new order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Primary identifier of an Order Book
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of order being added
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The type of order being added
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Rank within the Order Book
     *
     * @return the value
     */
    public long orderBookPosition() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The visible quantity of the order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The display price of the new order
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Additional order attributes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderAttributes() {
        return Codec.getShortBE(buffer, offset + ORDER_ATTRIBUTES_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 12 of {@link #orderAttributes()}
     */
    public int orderAttributesReservedBits1To() {
        return (int) (orderAttributes() & 0x1FFFL);
    }

    /**
     * Bait or implied order
     *
     * @return bit 13 of {@link #orderAttributes()}
     */
    public boolean orderAttributesBaitImpliedOrder() {
        return ((orderAttributes() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 14 through 15 of {@link #orderAttributes()}
     */
    public int orderAttributesReservedBits15To() {
        return (int) ((orderAttributes() >>> 14) & 0x3L);
    }

    /**
     * Lot Type
     *
     * @return the value, or null when the protocol declares none for {@link #lotTypeRaw()}
     */
    public LotType lotType() {
        return LotType.get(lotTypeRaw());
    }

    /**
     * Lot Type
     *
     * @return the value as it was sent
     */
    public short lotTypeRaw() {
        return (short) (buffer.getByte(offset + LOT_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderBookPosition=").append(orderBookPosition());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        builder.append(", orderAttributes=").append(orderAttributes());
        LotType lotType = lotType();
        if (lotType == null) {
            builder.append(", lotType=").append(lotTypeRaw());
        }
        else {
            builder.append(", lotType=").append(lotType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
