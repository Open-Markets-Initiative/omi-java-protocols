package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums.Side;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Message;

/**
 * Represents the AddOrderMessage message from the Level2Recovery protocol.
 *
 * <p>
 * Sent to indicate that an anonymous limit or market order is added to the order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 13;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 17;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #addOrderFlags()} starts, from the message's start.
     */
    public static final int ADD_ORDER_FLAGS_OFFSET = 31;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderMessage() {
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
     * Nanoseconds since last Time message, accurate to the nearest microsecond.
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
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Displayed quantity of the order.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument the request relates to. The field should contain only zeros if it does not relate to an instrument.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Add Order Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte addOrderFlags() {
        return buffer.getByte(offset + ADD_ORDER_FLAGS_OFFSET);
    }

    /**
     * Unused
     *
     * @return bits 0 through 3 of {@link #addOrderFlags()}
     */
    public int addOrderFlagsUnused4() {
        return (int) (addOrderFlags() & 0xFL);
    }

    /**
     * Market Order
     *
     * @return bit 4 of {@link #addOrderFlags()}
     */
    public boolean addOrderFlagsMarketOrder() {
        return ((addOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bit 5 of {@link #addOrderFlags()}
     */
    public boolean addOrderFlagsUnused1() {
        return ((addOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Private RFQ
     *
     * @return bit 6 of {@link #addOrderFlags()}
     */
    public boolean addOrderFlagsPrivateRfq() {
        return ((addOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bit 7 of {@link #addOrderFlags()}
     */
    public boolean addOrderFlagsSecondUnused() {
        return ((addOrderFlags() >>> 7) & 1L) != 0L;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", addOrderFlags=").append(addOrderFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
