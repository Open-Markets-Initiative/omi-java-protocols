package omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.messages.application;

import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Codec;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Message;

/**
 * Represents the OrderPartialCancelMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Order Partial Cancel
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderPartialCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Partial Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #sharesCanceled()} starts, from the message's start.
     */
    public static final int SHARES_CANCELED_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderPartialCancelMessage() {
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
     * Symbol Index
     *
     * @return the value
     */
    public int symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds Since Epoch (UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Market Issued Unique Order ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares cancelled
     *
     * @return the value
     */
    public long sharesCanceled() {
        return Codec.getIntLE(buffer, offset + SHARES_CANCELED_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", sharesCanceled=").append(sharesCanceled());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
