package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.types.Message;

/**
 * Represents the ReduceSizeShortMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Reduce Size messages are sent when a visible order on the Cboe book is partially reduced. The Short variant is used when the canceled quantity can be represented by an unsigned 16-bit integer.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReduceSizeShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reduce Size Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #canceledQuantityShort()} starts, from the message's start.
     */
    public static final int CANCELED_QUANTITY_SHORT_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReduceSizeShortMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day-specific identifier assigned to this order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of contracts canceled.
     *
     * @return the value
     */
    public int canceledQuantityShort() {
        return Codec.getShortLE(buffer, offset + CANCELED_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", canceledQuantityShort=").append(canceledQuantityShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
