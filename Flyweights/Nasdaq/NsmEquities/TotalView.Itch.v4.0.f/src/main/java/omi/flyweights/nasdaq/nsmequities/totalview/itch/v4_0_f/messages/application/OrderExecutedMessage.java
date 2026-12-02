package omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v4_0_f.types.Message;

/**
 * Represents the OrderExecutedMessage message from the TotalView protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is executed in whole or in part.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 12;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * The unique reference number assigned to the new order at the time of receipt.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The number of shares executed.
     *
     * @return the value
     */
    public long executedShares() {
        return Codec.getIntBE(buffer, offset + EXECUTED_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The NASDAQ generated day-unique Match Number of this execution. The match number is also referenced in the Trade Break Message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        builder.append(", executedShares=").append(executedShares());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
