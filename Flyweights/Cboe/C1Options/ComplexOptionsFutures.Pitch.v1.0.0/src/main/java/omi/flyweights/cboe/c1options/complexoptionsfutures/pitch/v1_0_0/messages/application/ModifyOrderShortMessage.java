package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.messages.application;

import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Codec;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Flyweight;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Message;

/**
 * Represents the ModifyOrderShortMessage message from the ComplexOptionsFutures protocol.
 *
 * <p>
 * The Modify Order message is sent whenever an open complex order is visibly modified. The Order Id refers to the Order Id of the original Add Order message. Note that Modify Order messages that appear to be "no ops" (i.e. they do not appear to modify any relevant fields) will still lose priority.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #quantityShort()} starts, from the message's start.
     */
    public static final int QUANTITY_SHORT_OFFSET = 12;

    /**
     * Where {@link #signedPriceShort()} starts, from the message's start.
     */
    public static final int SIGNED_PRICE_SHORT_OFFSET = 14;

    /**
     * The decimal places of {@link #signedPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int SIGNED_PRICE_SHORT_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderShortMessage() {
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
     * Day-specific identifier assigned to this order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Instrument quantity being added to the complex book (may be less than the number entered).
     *
     * @return the value
     */
    public int quantityShort() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * The limit order price. This is the price of the option legs only and does not include the futures leg price.
     *
     * @return the raw integer, the value times ten to the power of SIGNED_PRICE_SHORT_DECIMALS
     */
    public short signedPriceShort() {
        return Codec.getShortLE(buffer, offset + SIGNED_PRICE_SHORT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", quantityShort=").append(quantityShort());
        builder.append(", signedPriceShort=").append(signedPriceShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
