package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application;

import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;

/**
 * Represents the OrderExecutedWithPriceMessage message from the MulticastLevel2 protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is executed at a display price different from the original.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedWithPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed With Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #marker()} starts, from the message's start.
     */
    public static final int MARKER_OFFSET = 0;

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
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 15;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 23;

    /**
     * Where {@link #contraBrokerId()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_ID_OFFSET = 27;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedWithPriceMessage() {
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
     * Used to denote specialty markers
     *
     * @return the character
     */
    public char marker() {
        return (char) (buffer.getByte(offset + MARKER_OFFSET) & 0xFF);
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
     * The number of shares executed
     *
     * @return the value
     */
    public long executedShares() {
        return Codec.getIntBE(buffer, offset + EXECUTED_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display price of this execution if different from the original.
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day unique Match Number for this execution.
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Broker number for contra side or '1' for anonymous
     *
     * @return the value
     */
    public int contraBrokerId() {
        return Codec.getShortBE(buffer, offset + CONTRA_BROKER_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marker=").append(marker());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderReferenceNumber=").append(orderReferenceNumber());
        builder.append(", executedShares=").append(executedShares());
        builder.append(", executionPrice=").append(executionPrice());
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", contraBrokerId=").append(contraBrokerId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
