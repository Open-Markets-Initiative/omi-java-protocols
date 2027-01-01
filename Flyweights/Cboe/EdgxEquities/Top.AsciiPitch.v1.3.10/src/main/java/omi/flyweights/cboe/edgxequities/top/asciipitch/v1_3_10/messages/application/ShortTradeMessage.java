package omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Message;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.TextView;

/**
 * Represents the ShortTradeMessage message from the Top protocol.
 *
 * <p>
 * Short Trade Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ShortTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Short Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 0;

    /**
     * Where {@link #lastPriceShort()} starts, from the message's start.
     */
    public static final int LAST_PRICE_SHORT_OFFSET = 4;

    /**
     * The decimal places of {@link #lastPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #lastQuantityShort()} starts, from the message's start.
     */
    public static final int LAST_QUANTITY_SHORT_OFFSET = 9;

    /**
     * Where {@link #cumulativeVolumeShort()} starts, from the message's start.
     */
    public static final int CUMULATIVE_VOLUME_SHORT_OFFSET = 14;

    private final TextView symbolShortView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ShortTradeMessage() {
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
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return (Codec.getIntBE(buffer, offset + SYMBOL_SHORT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Last trade price
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lastPriceShort() {
        return Codec.getTextDecimal(buffer, offset + LAST_PRICE_SHORT_OFFSET, 5, 2, false);
    }

    /**
     * Last trade quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastQuantityShort() {
        return Codec.getDigits(buffer, offset + LAST_QUANTITY_SHORT_OFFSET, 5);
    }

    /**
     * Cumulative number of shares traded today
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long cumulativeVolumeShort() {
        return Codec.getDigits(buffer, offset + CUMULATIVE_VOLUME_SHORT_OFFSET, 7);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolShort=").append(symbolShort());
        builder.append(", lastPriceShort=");
        Codec.appendText(builder, buffer, offset + LAST_PRICE_SHORT_OFFSET, 5);
        builder.append(", lastQuantityShort=");
        Codec.appendText(builder, buffer, offset + LAST_QUANTITY_SHORT_OFFSET, 5);
        builder.append(", cumulativeVolumeShort=");
        Codec.appendText(builder, buffer, offset + CUMULATIVE_VOLUME_SHORT_OFFSET, 7);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
