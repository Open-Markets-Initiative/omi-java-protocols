package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application;

import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;

/**
 * Represents the OrderReplaceMessage message from the MulticastLevel2 protocol.
 *
 * <p>
 * This message is sent whenever an order on the book has been cancelled and replaced.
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
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 1;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 3;

    /**
     * Where {@link #originalOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET = 11;

    /**
     * Where {@link #newOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int NEW_ORDER_REFERENCE_NUMBER_OFFSET = 15;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 19;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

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
     * Internal instrument identifier for Omega ATS and Lynx ATS
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFF;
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
     * The original reference number of the order being replaced
     *
     * @return the value
     */
    public long originalOrderReferenceNumber() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The order reference number for this order at time of replacement
     *
     * @return the value
     */
    public long newOrderReferenceNumber() {
        return Codec.getIntBE(buffer, offset + NEW_ORDER_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of shares associated with the order being added to the book
     *
     * @return the value
     */
    public long shares() {
        return Codec.getIntBE(buffer, offset + SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display price of the new order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", originalOrderReferenceNumber=").append(originalOrderReferenceNumber());
        builder.append(", newOrderReferenceNumber=").append(newOrderReferenceNumber());
        builder.append(", shares=").append(shares());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
