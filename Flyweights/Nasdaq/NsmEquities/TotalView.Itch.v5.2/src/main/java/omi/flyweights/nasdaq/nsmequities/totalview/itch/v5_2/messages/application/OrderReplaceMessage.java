package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.enums.EloFlag;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_2.types.Message;

/**
 * Represents the OrderReplaceMessage message from the TotalView protocol.
 *
 * <p>
 * This message is sent whenever an order on the book has been cancel-replaced
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderReplaceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Replace Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #originalOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET = 10;

    /**
     * Where {@link #newOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int NEW_ORDER_REFERENCE_NUMBER_OFFSET = 18;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 26;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #eloFlag()} starts, from the message's start.
     */
    public static final int ELO_FLAG_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderReplaceMessage() {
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
     * Locate Code uniquely assigned to the security symbol for the day
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * Nasdaq internal tracking number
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
     * The original reference number of the order being replaced
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalOrderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The new reference number for this order at time of replacement
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newOrderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + NEW_ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The total number of shares associated with the order being added to the book
     *
     * @return the value
     */
    public long shares() {
        return Codec.getIntBE(buffer, offset + SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display price of the new order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether the security is eligible for ELO
     *
     * @return the value, or null when the protocol declares none for {@link #eloFlagRaw()}
     */
    public EloFlag eloFlag() {
        return EloFlag.get(eloFlagRaw());
    }

    /**
     * Indicates whether the security is eligible for ELO
     *
     * @return the value as it was sent
     */
    public char eloFlagRaw() {
        return (char) (buffer.getByte(offset + ELO_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", originalOrderReferenceNumber=").append(Long.toUnsignedString(originalOrderReferenceNumber()));
        builder.append(", newOrderReferenceNumber=").append(Long.toUnsignedString(newOrderReferenceNumber()));
        builder.append(", shares=").append(shares());
        builder.append(", price=").append(price());
        EloFlag eloFlag = eloFlag();
        if (eloFlag == null) {
            builder.append(", eloFlag=").append(eloFlagRaw());
        }
        else {
            builder.append(", eloFlag=").append(eloFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
