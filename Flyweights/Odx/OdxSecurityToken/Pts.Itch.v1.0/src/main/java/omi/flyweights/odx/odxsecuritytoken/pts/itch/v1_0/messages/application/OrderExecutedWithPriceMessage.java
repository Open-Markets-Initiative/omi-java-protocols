package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.messages.application;

import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.enums.OccurredAsCross;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.types.Codec;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.types.Flyweight;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.types.Message;

/**
 * Represents the OrderExecutedWithPriceMessage message from the Pts protocol.
 *
 * <p>
 * An Order Executed with Price Message is sent whenever an order on the book is executed in whole or in part with a specific trade price.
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
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 16;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #occurredAsCross()} starts, from the message's start.
     */
    public static final int OCCURRED_AS_CROSS_OFFSET = 28;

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
     * Number of nanoseconds since last Timestamp Seconds Message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference number of the accepted order. Zero indicates reference price message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * Number of shares executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference number of the match.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Trade Price.
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Y = trade occurred at the cross.
     *
     * @return the value, or null when the protocol declares none for {@link #occurredAsCrossRaw()}
     */
    public OccurredAsCross occurredAsCross() {
        return OccurredAsCross.get(occurredAsCrossRaw());
    }

    /**
     * Y = trade occurred at the cross.
     *
     * @return the value as it was sent
     */
    public char occurredAsCrossRaw() {
        return (char) (buffer.getByte(offset + OCCURRED_AS_CROSS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        builder.append(", tradePrice=").append(tradePrice());
        OccurredAsCross occurredAsCross = occurredAsCross();
        if (occurredAsCross == null) {
            builder.append(", occurredAsCross=").append(occurredAsCrossRaw());
        }
        else {
            builder.append(", occurredAsCross=").append(occurredAsCross.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
