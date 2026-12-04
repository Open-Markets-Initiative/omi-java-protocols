package omi.flyweights.txse.txseequities.feed.rake.v1_1.messages.application;

import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Codec;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Flyweight;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Message;

/**
 * Represents the AddOrderMessage message from the Feed protocol.
 *
 * <p>
 * Details for a newly added order for display to the TXSE book.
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
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #orderBitFields()} starts, from the message's start.
     */
    public static final int ORDER_BIT_FIELDS_OFFSET = 18;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #qty()} starts, from the message's start.
     */
    public static final int QTY_OFFSET = 27;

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
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Symbol identifier
     *
     * @return the value
     */
    public short symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET);
    }

    /**
     * Order identifier
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Bitfield used in messages that reference orderBitFields.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderBitFields() {
        return buffer.getByte(offset + ORDER_BIT_FIELDS_OFFSET);
    }

    /**
     * True if resting displayed order is a bid/buy, false if resting displayed order is an offer/sell.
     *
     * @return bit 0 of {@link #orderBitFields()}
     */
    public boolean orderBitFieldsIsBuy() {
        return (orderBitFields() & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 1 through 7 of {@link #orderBitFields()}
     */
    public int orderBitFieldsReserved() {
        return (int) ((orderBitFields() >>> 1) & 0x7FL);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public int qty() {
        return Codec.getIntLE(buffer, offset + QTY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", orderId=").append(orderId());
        builder.append(", orderBitFields=").append(orderBitFields());
        builder.append(", price=").append(price());
        builder.append(", qty=").append(qty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
