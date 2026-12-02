package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application;

import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Codec;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Flyweight;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Message;

/**
 * Represents the OrderPartialCancelMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Part of a resting order is canceled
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
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #quantityCanceled()} starts, from the message's start.
     */
    public static final int QUANTITY_CANCELED_OFFSET = 16;

    /**
     * The decimal places of {@link #quantityCanceled()}: its raw integer is the value times ten to this power.
     */
    public static final int QUANTITY_CANCELED_DECIMALS = 6;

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
     * Quantity canceled - Quantity 6 implied decimals
     *
     * @return the raw integer, the value times ten to the power of QUANTITY_CANCELED_DECIMALS
     */
    public long quantityCanceled() {
        return Codec.getLongLE(buffer, offset + QUANTITY_CANCELED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", quantityCanceled=").append(Long.toUnsignedString(quantityCanceled()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
