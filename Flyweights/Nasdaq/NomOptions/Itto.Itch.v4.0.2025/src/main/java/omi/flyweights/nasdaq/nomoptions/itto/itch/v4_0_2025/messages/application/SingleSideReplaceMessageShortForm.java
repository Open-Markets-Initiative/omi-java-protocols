package omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Codec;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Flyweight;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Message;

/**
 * Represents the SingleSideReplaceMessageShortForm message from the Itto protocol.
 *
 * <p>
 * This message is sent whenever an order or one side of a quote on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideReplaceMessageShortForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Replace Message Short Form";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #originalReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_REFERENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #newReferenceNumber()} starts, from the message's start.
     */
    public static final int NEW_REFERENCE_NUMBER_OFFSET = 16;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 24;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #volumeShort()} starts, from the message's start.
     */
    public static final int VOLUME_SHORT_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideReplaceMessageShortForm() {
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
     * Nasdaq Internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsignedBE(buffer, offset + TIMESTAMP_OFFSET, 6);
    }

    /**
     * The original reference number associated with the order being replaced.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The new reference number associated with the new order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newReferenceNumber() {
        return Codec.getLongBE(buffer, offset + NEW_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The display price of the new order being added to the book. NOTE: When converted to a decimal format, this price is in fixed point format with 3 whole number places followed by 2 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public int priceShort() {
        return Codec.getShortBE(buffer, offset + PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * The total number of contracts of the new order being added to the book.
     *
     * @return the value
     */
    public int volumeShort() {
        return Codec.getShortBE(buffer, offset + VOLUME_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", originalReferenceNumber=").append(Long.toUnsignedString(originalReferenceNumber()));
        builder.append(", newReferenceNumber=").append(Long.toUnsignedString(newReferenceNumber()));
        builder.append(", priceShort=").append(priceShort());
        builder.append(", volumeShort=").append(volumeShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
