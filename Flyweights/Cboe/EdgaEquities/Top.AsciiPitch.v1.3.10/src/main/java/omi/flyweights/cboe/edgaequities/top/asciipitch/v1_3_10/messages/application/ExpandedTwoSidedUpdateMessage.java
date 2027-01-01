package omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Message;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.TextView;

/**
 * Represents the ExpandedTwoSidedUpdateMessage message from the Top protocol.
 *
 * <p>
 * Expanded Two-Sided Update Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExpandedTwoSidedUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Expanded Two Sided Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #symbolExtended()} starts, from the message's start.
     */
    public static final int SYMBOL_EXTENDED_OFFSET = 0;

    /**
     * Where {@link #bidPriceLong()} starts, from the message's start.
     */
    public static final int BID_PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #bidQuantityLong()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_LONG_OFFSET = 18;

    /**
     * Where {@link #askPriceLong()} starts, from the message's start.
     */
    public static final int ASK_PRICE_LONG_OFFSET = 24;

    /**
     * The decimal places of {@link #askPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #askQuantityLong()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_LONG_OFFSET = 34;

    private final TextView symbolExtendedView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExpandedTwoSidedUpdateMessage() {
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
     * Bid price; 0 if no bids
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidPriceLong() {
        return Codec.getTextDecimal(buffer, offset + BID_PRICE_LONG_OFFSET, 10, 4, false);
    }

    /**
     * Bid quantity; 0 if no bids
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidQuantityLong() {
        return Codec.getDigits(buffer, offset + BID_QUANTITY_LONG_OFFSET, 6);
    }

    /**
     * Ask price; 0 if no offers
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askPriceLong() {
        return Codec.getTextDecimal(buffer, offset + ASK_PRICE_LONG_OFFSET, 10, 4, false);
    }

    /**
     * Ask quantity; 0 if no offers
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askQuantityLong() {
        return Codec.getDigits(buffer, offset + ASK_QUANTITY_LONG_OFFSET, 6);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolExtended=").append(symbolExtended());
        builder.append(", bidPriceLong=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_LONG_OFFSET, 10);
        builder.append(", bidQuantityLong=");
        Codec.appendText(builder, buffer, offset + BID_QUANTITY_LONG_OFFSET, 6);
        builder.append(", askPriceLong=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_LONG_OFFSET, 10);
        builder.append(", askQuantityLong=");
        Codec.appendText(builder, buffer, offset + ASK_QUANTITY_LONG_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
