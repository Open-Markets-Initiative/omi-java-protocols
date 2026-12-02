package omi.flyweights.txse.txseequities.feed.rake.v1_0.messages.application;

import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Codec;
import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Flyweight;
import omi.flyweights.txse.txseequities.feed.rake.v1_0.types.Message;

/**
 * Represents the ReplaceOrderMessage message from the Feed protocol.
 *
 * <p>
 * Replace an order, possibly changing price level and size (which can increase), losing priority on the TXSE book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplaceOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replace Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #oldOrderId()} starts, from the message's start.
     */
    public static final int OLD_ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #newOrderId()} starts, from the message's start.
     */
    public static final int NEW_ORDER_ID_OFFSET = 18;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #qty()} starts, from the message's start.
     */
    public static final int QTY_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplaceOrderMessage() {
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
     * Old order identifier which will no longer be used for this trading day.
     *
     * @return the value
     */
    public long oldOrderId() {
        return Codec.getLongLE(buffer, offset + OLD_ORDER_ID_OFFSET);
    }

    /**
     * New order identifier by which activity for this order will be tracked.
     *
     * @return the value
     */
    public long newOrderId() {
        return Codec.getLongLE(buffer, offset + NEW_ORDER_ID_OFFSET);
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
        builder.append(", oldOrderId=").append(oldOrderId());
        builder.append(", newOrderId=").append(newOrderId());
        builder.append(", price=").append(price());
        builder.append(", qty=").append(qty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
