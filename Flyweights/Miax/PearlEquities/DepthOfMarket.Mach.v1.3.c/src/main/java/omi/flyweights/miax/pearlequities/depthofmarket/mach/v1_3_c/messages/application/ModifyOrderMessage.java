package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.messages.application;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Codec;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Message;

/**
 * Represents the ModifyOrderMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message format is used to publish price/size changes for an existing displayed order on MIAX Pearl Equities book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 4;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 24;

    /**
     * Where {@link #modifyOrderFlags()} starts, from the message's start.
     */
    public static final int MODIFY_ORDER_FLAGS_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderMessage() {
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
     * Nanosecond part of Matching Engine time.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol ID mapped to a given symbol. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching engine assigned Order ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Displayed price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of displayed shares of the order.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Modify Order flags. Bit 0 indicates Order Position; bits 1-7 are undefined.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte modifyOrderFlags() {
        return buffer.getByte(offset + MODIFY_ORDER_FLAGS_OFFSET);
    }

    /**
     * 0 - Order kept its position in the book; 1 - Order lost its position in the book.
     *
     * @return bit 0 of {@link #modifyOrderFlags()}
     */
    public boolean modifyOrderFlagsOrderPosition() {
        return (modifyOrderFlags() & 1L) != 0L;
    }

    /**
     * Undefined.
     *
     * @return bits 1 through 7 of {@link #modifyOrderFlags()}
     */
    public int modifyOrderFlagsReserved() {
        return (int) ((modifyOrderFlags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", size=").append(size());
        builder.append(", modifyOrderFlags=").append(modifyOrderFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
