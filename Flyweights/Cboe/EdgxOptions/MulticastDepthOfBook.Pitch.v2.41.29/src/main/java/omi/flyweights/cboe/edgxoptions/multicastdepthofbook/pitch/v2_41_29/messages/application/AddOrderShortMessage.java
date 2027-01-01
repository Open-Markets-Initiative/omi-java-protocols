package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_29.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_29.enums.SideIndicator;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_29.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_29.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_29.types.Message;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_29.types.TextView;

/**
 * Represents the AddOrderShortMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * An Add Order message represents a newly accepted visible order on the Cboe book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #quantityShort()} starts, from the message's start.
     */
    public static final int QUANTITY_SHORT_OFFSET = 13;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 15;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 21;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #addFlags()} starts, from the message's start.
     */
    public static final int ADD_FLAGS_OFFSET = 23;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderShortMessage() {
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
     * Order Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideIndicatorRaw()}
     */
    public SideIndicator sideIndicator() {
        return SideIndicator.get(sideIndicatorRaw());
    }

    /**
     * Order Side
     *
     * @return the value as it was sent
     */
    public char sideIndicatorRaw() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Instrument quantity being added to the complex book (may be less than the number entered).
     *
     * @return the value
     */
    public int quantityShort() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public int priceShort() {
        return Codec.getShortLE(buffer, offset + PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Add Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte addFlags() {
        return buffer.getByte(offset + ADD_FLAGS_OFFSET);
    }

    /**
     * Order is displayed in the Cboe SIP quote
     *
     * @return bit 0 of {@link #addFlags()}
     */
    public boolean addFlagsDisplay() {
        return (addFlags() & 1L) != 0L;
    }

    /**
     * Reserved 1 Bit
     *
     * @return bit 1 of {@link #addFlags()}
     */
    public boolean addFlagsReservedBit1() {
        return ((addFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved 1 Bit
     *
     * @return bit 2 of {@link #addFlags()}
     */
    public boolean addFlagsReservedBit2() {
        return ((addFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * All or none
     *
     * @return bit 3 of {@link #addFlags()}
     */
    public boolean addFlagsAon() {
        return ((addFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved 4-7 Bits
     *
     * @return bits 4 through 7 of {@link #addFlags()}
     */
    public int addFlagsReservedFlags() {
        return (int) ((addFlags() >>> 4) & 0xFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        SideIndicator sideIndicator = sideIndicator();
        if (sideIndicator == null) {
            builder.append(", sideIndicator=").append(sideIndicatorRaw());
        }
        else {
            builder.append(", sideIndicator=").append(sideIndicator.name());
        }
        builder.append(", quantityShort=").append(quantityShort());
        builder.append(", symbol=").append(symbol());
        builder.append(", priceShort=").append(priceShort());
        builder.append(", addFlags=").append(addFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
