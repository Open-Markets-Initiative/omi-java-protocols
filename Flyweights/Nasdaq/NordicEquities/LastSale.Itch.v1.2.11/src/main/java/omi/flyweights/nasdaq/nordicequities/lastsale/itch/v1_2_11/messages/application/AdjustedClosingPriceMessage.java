package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.messages.application;

import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.types.Codec;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.types.Message;

/**
 * Represents the AdjustedClosingPriceMessage message from the LastSale protocol.
 *
 * <p>
 * Adjusted closing price disseminated for all active symbols at the start of each trading day
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AdjustedClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Adjusted Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 10;

    /**
     * Where {@link #adjustedClosingPrice()} starts, from the message's start.
     */
    public static final int ADJUSTED_CLOSING_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #adjustedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ADJUSTED_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AdjustedClosingPriceMessage() {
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
     * Nanoseconds since midnight, the publication time
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Previous trading day closing price adjusted for corporate actions
     *
     * @return the raw integer, the value times ten to the power of ADJUSTED_CLOSING_PRICE_DECIMALS
     */
    public long adjustedClosingPrice() {
        return Codec.getLongBE(buffer, offset + ADJUSTED_CLOSING_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", orderBook=").append(orderBook());
        builder.append(", adjustedClosingPrice=").append(Long.toUnsignedString(adjustedClosingPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
