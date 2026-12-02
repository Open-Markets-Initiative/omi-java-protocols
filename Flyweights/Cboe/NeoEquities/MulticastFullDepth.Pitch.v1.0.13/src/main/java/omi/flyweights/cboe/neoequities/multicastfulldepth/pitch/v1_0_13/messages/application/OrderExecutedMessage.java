package omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.messages.application;

import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.enums.OrderBookType;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.types.Codec;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.types.Flyweight;
import omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_13.types.Message;

/**
 * Represents the OrderExecutedMessage message from the MulticastFullDepth protocol.
 *
 * <p>
 * Sent when a visible order on Cboe Canada NEO is executed in whole or in part. The execution price equals the order price found in the original Add Order message or the order price in the latest Modify Order message referencing the Order Id.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 9;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 17;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 21;

    /**
     * Where {@link #buyBrokerId()} starts, from the message's start.
     */
    public static final int BUY_BROKER_ID_OFFSET = 29;

    /**
     * Where {@link #sellBrokerId()} starts, from the message's start.
     */
    public static final int SELL_BROKER_ID_OFFSET = 31;

    /**
     * Where {@link #executionFlags()} starts, from the message's start.
     */
    public static final int EXECUTION_FLAGS_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book to which the trading status applies.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Unique identifier assigned to this order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cboe Canada NEO generated day-unique execution identifier of this execution.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Trading participant identity of the buyer of the trade (or 1 for anonymous).
     *
     * @return the value
     */
    public int buyBrokerId() {
        return Codec.getShortLE(buffer, offset + BUY_BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Trading participant identity of the seller of the trade (or 1 for anonymous).
     *
     * @return the value
     */
    public int sellBrokerId() {
        return Codec.getShortLE(buffer, offset + SELL_BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Execution flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte executionFlags() {
        return buffer.getByte(offset + EXECUTION_FLAGS_OFFSET);
    }

    /**
     * Reserved.
     *
     * @return bit 0 of {@link #executionFlags()}
     */
    public boolean executionFlagsUnused1() {
        return (executionFlags() & 1L) != 0L;
    }

    /**
     * 0 = Not an Auction Trade, 1 = Auction Trade.
     *
     * @return bit 1 of {@link #executionFlags()}
     */
    public boolean executionFlagsAuction() {
        return ((executionFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved.
     *
     * @return bits 2 through 7 of {@link #executionFlags()}
     */
    public int executionFlagsUnused6() {
        return (int) ((executionFlags() >>> 2) & 0x3FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        builder.append(", executionFlags=").append(executionFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
