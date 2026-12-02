package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Message;

/**
 * Represents the SingleSideDeleteMessage message from the SpreadDepthOfMarket protocol.
 *
 * <p>
 * The message is sent when an order is being cancelled. All remaining contracts are no longer accessible so the side should be removed from the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideDeleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Delete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #strategyIdOrderReference()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_ORDER_REFERENCE_OFFSET = 10;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideDeleteMessage() {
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
     * Internal system tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Integer ID of the Strategy, as defined in the Complex Strategy Message
     *
     * @return the value
     */
    public long strategyIdOrderReference() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_ORDER_REFERENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique reference number assigned to the new order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", strategyIdOrderReference=").append(strategyIdOrderReference());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
