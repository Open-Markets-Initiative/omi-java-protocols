package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.messages.application;

import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.enums.SideIndicator;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.types.Codec;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.types.Flyweight;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.types.Message;
import omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.types.TextView;

/**
 * Represents the AddOrderExpandedMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Add Order — Expanded
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderExpandedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Expanded Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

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
     * Where {@link #quantityLong()} starts, from the message's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 13;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 17;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 25;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #addFlags()} starts, from the message's start.
     */
    public static final int ADD_FLAGS_OFFSET = 33;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 34;

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    private final TextView participantIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderExpandedMessage() {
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
     * B = Buy Order S = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #sideIndicatorRaw()}
     */
    public SideIndicator sideIndicator() {
        return SideIndicator.get(sideIndicatorRaw());
    }

    /**
     * B = Buy Order S = Sell Order
     *
     * @return the value as it was sent
     */
    public char sideIndicatorRaw() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of shares being added to the book (may be less than the number entered)
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntLE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Symbol right padded with spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolLongRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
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
     * Reserved
     *
     * @return bit 0 of {@link #addFlags()}
     */
    public boolean addFlagsUnused1() {
        return (addFlags() & 1L) != 0L;
    }

    /**
     * ‘SI Quote’ indicator. If set, indicates this Add represents an ”SI Quote”.
     *
     * @return bit 1 of {@link #addFlags()}
     */
    public boolean addFlagsSiQuote() {
        return ((addFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 2 through 7 of {@link #addFlags()}
     */
    public int addFlagsUnused6() {
        return (int) ((addFlags() >>> 2) & 0x3FL);
    }

    /**
     * Attributes this quote to a particular participant.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Attributes this quote to a particular participant.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdRaw() {
        return (Codec.getIntBE(buffer, offset + PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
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
        builder.append(", quantityLong=").append(quantityLong());
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", priceLong=").append(Long.toUnsignedString(priceLong()));
        builder.append(", addFlags=").append(addFlags());
        builder.append(", participantId=").append(participantId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
