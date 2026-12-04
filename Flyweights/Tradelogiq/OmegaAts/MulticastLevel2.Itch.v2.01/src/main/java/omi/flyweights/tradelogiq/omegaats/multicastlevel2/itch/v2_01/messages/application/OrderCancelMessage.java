package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application;

import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;

/**
 * Represents the OrderCancelMessage message from the MulticastLevel2 protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is modified as a result of a partial cancellation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 1;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 3;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 11;

    /**
     * Where {@link #cancelledShares()} starts, from the message's start.
     */
    public static final int CANCELLED_SHARES_OFFSET = 15;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelMessage() {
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
     * Unique reference number assigned to the new order.
     *
     * @return the value
     */
    public long orderReferenceNumber() {
        return Codec.getIntBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of shares to be removed from the display size of the order as the result of a cancellation
     *
     * @return the value
     */
    public long cancelledShares() {
        return Codec.getIntBE(buffer, offset + CANCELLED_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderReferenceNumber=").append(orderReferenceNumber());
        builder.append(", cancelledShares=").append(cancelledShares());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
