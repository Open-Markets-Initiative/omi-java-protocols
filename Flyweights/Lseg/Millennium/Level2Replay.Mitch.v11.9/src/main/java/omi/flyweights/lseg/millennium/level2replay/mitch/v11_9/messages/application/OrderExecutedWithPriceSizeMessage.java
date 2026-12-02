package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.enums.Printable;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Message;

/**
 * Represents the OrderExecutedWithPriceSizeMessage message from the Level2Replay protocol.
 *
 * <p>
 * Sent if a displayed order is fully or partially filled at a price that is different from its displayed price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedWithPriceSizeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed With Price Size Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #displayQuantity()} starts, from the message's start.
     */
    public static final int DISPLAY_QUANTITY_OFFSET = 16;

    /**
     * Where {@link #tradeMatchId()} starts, from the message's start.
     */
    public static final int TRADE_MATCH_ID_OFFSET = 20;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedWithPriceSizeMessage() {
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
     * Nanoseconds since last message, accurate to the nearest microsecond.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Quantity executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Displayed quantity of the order after the execution.
     *
     * @return the value
     */
    public long displayQuantity() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeMatchId() {
        return Codec.getLongLE(buffer, offset + TRADE_MATCH_ID_OFFSET);
    }

    /**
     * Printable
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Printable
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", displayQuantity=").append(displayQuantity());
        builder.append(", tradeMatchId=").append(Long.toUnsignedString(tradeMatchId()));
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
