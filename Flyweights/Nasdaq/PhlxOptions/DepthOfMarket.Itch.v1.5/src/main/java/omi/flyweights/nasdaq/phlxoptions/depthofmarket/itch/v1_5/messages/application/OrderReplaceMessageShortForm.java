package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Message;

/**
 * Represents the OrderReplaceMessageShortForm message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is replaced. The replacement has a new reference number and replaces the prior reference number.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderReplaceMessageShortForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Replace Message Short Form";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #originalReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int ORIGINAL_REFERENCE_NUMBER_DELTA_OFFSET = 4;

    /**
     * Where {@link #newReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int NEW_REFERENCE_NUMBER_DELTA_OFFSET = 8;

    /**
     * Where {@link #shortPrice()} starts, from the message's start.
     */
    public static final int SHORT_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #shortPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SHORT_PRICE_DECIMALS = 2;

    /**
     * Where {@link #shortVolume()} starts, from the message's start.
     */
    public static final int SHORT_VOLUME_OFFSET = 14;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderReplaceMessageShortForm() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The original reference number delta associated with the order being replaced.
     *
     * @return the value
     */
    public long originalReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The new reference number delta associated with the new order.
     *
     * @return the value
     */
    public long newReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + NEW_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display price of the new order being added to the book. NOTE: When converted to a decimal format, this price is in fixed point format with 3 whole number places followed by 2 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of SHORT_PRICE_DECIMALS
     */
    public int shortPrice() {
        return Codec.getShortBE(buffer, offset + SHORT_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The total number of contracts of the new order being added to the book.
     *
     * @return the value
     */
    public int shortVolume() {
        return Codec.getShortBE(buffer, offset + SHORT_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * PHLX ® assigned order ID.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntBE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", originalReferenceNumberDelta=").append(originalReferenceNumberDelta());
        builder.append(", newReferenceNumberDelta=").append(newReferenceNumberDelta());
        builder.append(", shortPrice=").append(shortPrice());
        builder.append(", shortVolume=").append(shortVolume());
        builder.append(", orderId=").append(orderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
