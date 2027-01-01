package omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application;

import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Codec;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Flyweight;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.TextView;

/**
 * Represents the AddOrderMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * An add order message represents a newly accepted visible order on the Cboe book. It includes a day-specific Order ID assigned by Cboe to the order.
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
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #sharesShort()} starts, from the message's start.
     */
    public static final int SHARES_SHORT_OFFSET = 13;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 19;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 25;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 4;

    /**
     * Where {@link #display()} starts, from the message's start.
     */
    public static final int DISPLAY_OFFSET = 35;

    private final TextView orderIdView = new TextView(12, (byte) '0', true, false);

    private final TextView symbolShortView = new TextView(6, (byte) ' ', false, true);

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
     * Day-specific identifier assigned to this order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * B = Buy S = Sell
     *
     * @return the character
     */
    public char sideIndicator() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of shares being added to the book (may be less than the number of shares entered).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sharesShort() {
        return Codec.getDigits(buffer, offset + SHARES_SHORT_OFFSET, 6);
    }

    /**
     * Symbol, right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Symbol, right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Order price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceShort() {
        return Codec.getTextDecimal(buffer, offset + PRICE_SHORT_OFFSET, 10, 4, false);
    }

    /**
     * Always "Y". Maintained for compatibility reasons.
     *
     * @return the character
     */
    public char display() {
        return (char) (buffer.getByte(offset + DISPLAY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", sideIndicator=").append(sideIndicator());
        builder.append(", sharesShort=");
        Codec.appendText(builder, buffer, offset + SHARES_SHORT_OFFSET, 6);
        builder.append(", symbolShort=").append(symbolShort());
        builder.append(", priceShort=");
        Codec.appendText(builder, buffer, offset + PRICE_SHORT_OFFSET, 10);
        builder.append(", display=").append(display());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
