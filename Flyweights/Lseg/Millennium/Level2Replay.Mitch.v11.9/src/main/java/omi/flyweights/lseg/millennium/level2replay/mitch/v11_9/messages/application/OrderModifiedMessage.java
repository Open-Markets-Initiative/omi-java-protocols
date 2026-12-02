package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Message;

/**
 * Represents the OrderModifiedMessage message from the Level2Replay protocol.
 *
 * <p>
 * Indicates that the displayed quantity or price of a displayed order has been updated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifiedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modified Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #newQuantity()} starts, from the message's start.
     */
    public static final int NEW_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #newPrice()} starts, from the message's start.
     */
    public static final int NEW_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #newPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderModifiedFlags()} starts, from the message's start.
     */
    public static final int ORDER_MODIFIED_FLAGS_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifiedMessage() {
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
     * New displayed quantity of the order.
     *
     * @return the value
     */
    public long newQuantity() {
        return Codec.getIntLE(buffer, offset + NEW_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * New limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of NEW_PRICE_DECIMALS
     */
    public long newPrice() {
        return Codec.getLongLE(buffer, offset + NEW_PRICE_OFFSET);
    }

    /**
     * Order Modified Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderModifiedFlags() {
        return buffer.getByte(offset + ORDER_MODIFIED_FLAGS_OFFSET);
    }

    /**
     * Priority Flag
     *
     * @return bit 0 of {@link #orderModifiedFlags()}
     */
    public boolean orderModifiedFlagsPriorityFlag() {
        return (orderModifiedFlags() & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 1 through 4 of {@link #orderModifiedFlags()}
     */
    public int orderModifiedFlagsUnused4() {
        return (int) ((orderModifiedFlags() >>> 1) & 0xFL);
    }

    /**
     * Firm Quote
     *
     * @return bit 5 of {@link #orderModifiedFlags()}
     */
    public boolean orderModifiedFlagsFirmQuote() {
        return ((orderModifiedFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 6 through 7 of {@link #orderModifiedFlags()}
     */
    public int orderModifiedFlagsUnused2() {
        return (int) ((orderModifiedFlags() >>> 6) & 0x3L);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", newQuantity=").append(newQuantity());
        builder.append(", newPrice=").append(newPrice());
        builder.append(", orderModifiedFlags=").append(orderModifiedFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
