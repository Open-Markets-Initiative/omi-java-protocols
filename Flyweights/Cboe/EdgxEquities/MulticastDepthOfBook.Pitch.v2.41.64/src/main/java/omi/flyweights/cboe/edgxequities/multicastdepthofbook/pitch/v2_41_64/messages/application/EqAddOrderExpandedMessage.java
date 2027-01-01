package omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.messages.application;

import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.enums.CustomerIndicator;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.enums.SideIndicator;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.types.Codec;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.types.Flyweight;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.types.Message;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_64.types.TextView;

/**
 * Represents the EqAddOrderExpandedMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * An Add Order message represents a newly accepted visible order on the Cboe book. Expanded version accommodates larger symbol sizes possible through the ISRA plan.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EqAddOrderExpandedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Eq Add Order Expanded Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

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

    /**
     * Where {@link #customerIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_INDICATOR_OFFSET = 38;

    private final TextView symbolLongView = new TextView(8, (byte) ' ', false, true);

    private final TextView participantIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EqAddOrderExpandedMessage() {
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
     * Number of shares/contracts being added to the book (may be less than the number entered)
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
     * Order is displayed in the Cboe SIP quote
     *
     * @return bit 0 of {@link #addFlags()}
     */
    public boolean addFlagsDisplay() {
        return (addFlags() & 1L) != 0L;
    }

    /**
     * Reserved 1-7 Bits
     *
     * @return bits 1 through 7 of {@link #addFlags()}
     */
    public int addFlagsUnused() {
        return (int) ((addFlags() >>> 1) & 0x7FL);
    }

    /**
     * Optionally specified. If specified the MPID or Executing Firm ID of firm attributed to this quote. Space filled otherwise.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Optionally specified. If specified the MPID or Executing Firm ID of firm attributed to this quote. Space filled otherwise.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdRaw() {
        return (Codec.getIntBE(buffer, offset + PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Customer Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #customerIndicatorRaw()}
     */
    public CustomerIndicator customerIndicator() {
        return CustomerIndicator.get(customerIndicatorRaw());
    }

    /**
     * Customer Indicator
     *
     * @return the value as it was sent
     */
    public char customerIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_INDICATOR_OFFSET) & 0xFF);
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
        CustomerIndicator customerIndicator = customerIndicator();
        if (customerIndicator == null) {
            builder.append(", customerIndicator=").append(customerIndicatorRaw());
        }
        else {
            builder.append(", customerIndicator=").append(customerIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
