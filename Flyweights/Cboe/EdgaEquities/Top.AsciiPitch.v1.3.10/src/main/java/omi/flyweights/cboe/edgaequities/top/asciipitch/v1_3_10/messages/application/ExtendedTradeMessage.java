package omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Message;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.TextView;

/**
 * Represents the ExtendedTradeMessage message from the Top protocol.
 *
 * <p>
 * Extended Trade Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExtendedTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Extended Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #symbolExtended()} starts, from the message's start.
     */
    public static final int SYMBOL_EXTENDED_OFFSET = 0;

    /**
     * Where {@link #lastPriceExtended()} starts, from the message's start.
     */
    public static final int LAST_PRICE_EXTENDED_OFFSET = 8;

    /**
     * The decimal places of {@link #lastPriceExtended()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_EXTENDED_DECIMALS = 2;

    /**
     * Where {@link #lastQuantityLong()} starts, from the message's start.
     */
    public static final int LAST_QUANTITY_LONG_OFFSET = 22;

    /**
     * Where {@link #cumulativeVolumeLong()} starts, from the message's start.
     */
    public static final int CUMULATIVE_VOLUME_LONG_OFFSET = 28;

    private final TextView symbolExtendedView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExtendedTradeMessage() {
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
    public TextView symbolExtended() {
        return symbolExtendedView.wrap(buffer, offset + SYMBOL_EXTENDED_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolExtendedRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_EXTENDED_OFFSET);
    }

    /**
     * Last trade price
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_EXTENDED_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lastPriceExtended() {
        return Codec.getTextDecimal(buffer, offset + LAST_PRICE_EXTENDED_OFFSET, 14, 2, false);
    }

    /**
     * Last trade quantity
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastQuantityLong() {
        return Codec.getDigits(buffer, offset + LAST_QUANTITY_LONG_OFFSET, 6);
    }

    /**
     * Cumulative volume executed today; 0 if no trades
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long cumulativeVolumeLong() {
        return Codec.getDigits(buffer, offset + CUMULATIVE_VOLUME_LONG_OFFSET, 9);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolExtended=").append(symbolExtended());
        builder.append(", lastPriceExtended=");
        Codec.appendText(builder, buffer, offset + LAST_PRICE_EXTENDED_OFFSET, 14);
        builder.append(", lastQuantityLong=");
        Codec.appendText(builder, buffer, offset + LAST_QUANTITY_LONG_OFFSET, 6);
        builder.append(", cumulativeVolumeLong=");
        Codec.appendText(builder, buffer, offset + CUMULATIVE_VOLUME_LONG_OFFSET, 9);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
