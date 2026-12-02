package omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.messages.application;

import omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.types.Message;

/**
 * Represents the DeleteOrderMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * used to indicate that an order has been removed from the MIAX Futures Onyx book
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeleteOrderMessage() {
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
     * Matching Engine time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Unique ID assigned by MIAX Futures Onyx for
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching engine assigned Order ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
