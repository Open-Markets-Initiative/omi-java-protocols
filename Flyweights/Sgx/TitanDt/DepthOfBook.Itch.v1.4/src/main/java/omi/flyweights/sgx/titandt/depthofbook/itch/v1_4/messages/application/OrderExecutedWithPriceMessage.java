package omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.messages.application;

import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.enums.OccurredAtCross;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.enums.Printable;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.enums.Side;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.types.Codec;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.types.Flyweight;
import omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.types.Message;

/**
 * Represents the OrderExecutedWithPriceMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent when an order executes at a price different than the initial display price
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
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 17;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 25;

    /**
     * Where {@link #comboGroupId()} starts, from the message's start.
     */
    public static final int COMBO_GROUP_ID_OFFSET = 33;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 51;

    /**
     * Where {@link #occurredAtCross()} starts, from the message's start.
     */
    public static final int OCCURRED_AT_CROSS_OFFSET = 55;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 56;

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
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The identifier assigned to the new order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Primary identifier of an Order Book
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of order being added
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The type of order being added
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The quantity being executed
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * Assigned by the system to each match executed
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchId() {
        return Codec.getLongBE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * Groups Combination Order Book executions with constituent trades
     *
     * @return the value
     */
    public long comboGroupId() {
        return Codec.getIntBE(buffer, offset + COMBO_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Price
     *
     * @return the value
     */
    public int tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Whether the trade occurred at the cross
     *
     * @return the value, or null when the protocol declares none for {@link #occurredAtCrossRaw()}
     */
    public OccurredAtCross occurredAtCross() {
        return OccurredAtCross.get(occurredAtCrossRaw());
    }

    /**
     * Whether the trade occurred at the cross
     *
     * @return the value as it was sent
     */
    public char occurredAtCrossRaw() {
        return (char) (buffer.getByte(offset + OCCURRED_AT_CROSS_OFFSET) & 0xFF);
    }

    /**
     * Whether the trade should be included in trade tickers
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Whether the trade should be included in trade tickers
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", executedQuantity=").append(Long.toUnsignedString(executedQuantity()));
        builder.append(", matchId=").append(Long.toUnsignedString(matchId()));
        builder.append(", comboGroupId=").append(comboGroupId());
        builder.append(", tradePrice=").append(tradePrice());
        OccurredAtCross occurredAtCross = occurredAtCross();
        if (occurredAtCross == null) {
            builder.append(", occurredAtCross=").append(occurredAtCrossRaw());
        }
        else {
            builder.append(", occurredAtCross=").append(occurredAtCross.name());
        }
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
