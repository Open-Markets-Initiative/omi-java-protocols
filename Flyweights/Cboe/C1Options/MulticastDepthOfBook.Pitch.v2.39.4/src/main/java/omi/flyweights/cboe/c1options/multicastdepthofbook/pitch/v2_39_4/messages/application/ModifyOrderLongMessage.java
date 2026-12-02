package omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.messages.application;

import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Codec;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Flyweight;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Message;

/**
 * Represents the ModifyOrderLongMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderLongMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Long Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #longQuantity()} starts, from the message's start.
     */
    public static final int LONG_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #longPrice()} starts, from the message's start.
     */
    public static final int LONG_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #longPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LONG_PRICE_DECIMALS = 4;

    /**
     * Where {@link #modifyFlags()} starts, from the message's start.
     */
    public static final int MODIFY_FLAGS_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderLongMessage() {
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
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day-specific identifier assigned to this order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares/contracts being added to the book (may be less than the number entered).
     *
     * @return the value
     */
    public long longQuantity() {
        return Codec.getIntLE(buffer, offset + LONG_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of LONG_PRICE_DECIMALS
     */
    public long longPrice() {
        return Codec.getLongLE(buffer, offset + LONG_PRICE_OFFSET);
    }

    /**
     * Modify Flags bit field struct
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte modifyFlags() {
        return buffer.getByte(offset + MODIFY_FLAGS_OFFSET);
    }

    /**
     * Display bits
     *
     * @return bit 0 of {@link #modifyFlags()}
     */
    public boolean modifyFlagsDisplay() {
        return (modifyFlags() & 1L) != 0L;
    }

    /**
     * Maintain Priority bits
     *
     * @return bit 1 of {@link #modifyFlags()}
     */
    public boolean modifyFlagsMaintainPriority() {
        return ((modifyFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved 6 Bits
     *
     * @return bits 2 through 7 of {@link #modifyFlags()}
     */
    public int modifyFlagsReserved() {
        return (int) ((modifyFlags() >>> 2) & 0x3FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", longQuantity=").append(longQuantity());
        builder.append(", longPrice=").append(Long.toUnsignedString(longPrice()));
        builder.append(", modifyFlags=").append(modifyFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
