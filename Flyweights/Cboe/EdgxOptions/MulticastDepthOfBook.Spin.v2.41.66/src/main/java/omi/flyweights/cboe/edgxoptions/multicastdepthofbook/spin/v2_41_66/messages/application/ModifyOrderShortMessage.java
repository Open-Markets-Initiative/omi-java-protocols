package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.spin.v2_41_66.types.Message;

/**
 * Represents the ModifyOrderShortMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message. The Short variant is used when the price can be represented by a Binary Short Price and the quantity by an unsigned 16-bit integer.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #quantityShort()} starts, from the message's start.
     */
    public static final int QUANTITY_SHORT_OFFSET = 12;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 14;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #modifyFlags()} starts, from the message's start.
     */
    public static final int MODIFY_FLAGS_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderShortMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day-specific identifier assigned to this order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of contracts being added to the book (may be less than the number entered).
     *
     * @return the value
     */
    public int quantityShort() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * The limit order price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public int priceShort() {
        return Codec.getShortLE(buffer, offset + PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Modify Flags bit field used in Modify Order Long and Modify Order Short messages.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte modifyFlags() {
        return buffer.getByte(offset + MODIFY_FLAGS_OFFSET);
    }

    /**
     * 0 = Order is not aggregated in the SIP quote, 1 = Order is aggregated in the SIP quote.
     *
     * @return bit 0 of {@link #modifyFlags()}
     */
    public boolean modifyFlagsDisplay() {
        return (modifyFlags() & 1L) != 0L;
    }

    /**
     * 0 = Reset priority, 1 = Maintain priority.
     *
     * @return bit 1 of {@link #modifyFlags()}
     */
    public boolean modifyFlagsMaintainPriority() {
        return ((modifyFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved.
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
        builder.append(", quantityShort=").append(quantityShort());
        builder.append(", priceShort=").append(priceShort());
        builder.append(", modifyFlags=").append(modifyFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
