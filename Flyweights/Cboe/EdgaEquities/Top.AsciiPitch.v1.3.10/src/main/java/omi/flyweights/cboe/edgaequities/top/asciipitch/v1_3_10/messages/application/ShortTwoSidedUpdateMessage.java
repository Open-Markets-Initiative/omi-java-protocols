package omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.Message;
import omi.flyweights.cboe.edgaequities.top.asciipitch.v1_3_10.types.TextView;

/**
 * Represents the ShortTwoSidedUpdateMessage message from the Top protocol.
 *
 * <p>
 * Short Two-Sided Update Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ShortTwoSidedUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Short Two Sided Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 0;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 4;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidQuantityShort()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_SHORT_OFFSET = 9;

    /**
     * Where {@link #askPriceShort()} starts, from the message's start.
     */
    public static final int ASK_PRICE_SHORT_OFFSET = 14;

    /**
     * The decimal places of {@link #askPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askQuantityShort()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_SHORT_OFFSET = 19;

    private final TextView symbolShortView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ShortTwoSidedUpdateMessage() {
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
     * Bid price; 0 if no bids
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidPriceShort() {
        return Codec.getTextDecimal(buffer, offset + BID_PRICE_SHORT_OFFSET, 5, 2, false);
    }

    /**
     * Bid size; 0 if no bids
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidQuantityShort() {
        return Codec.getDigits(buffer, offset + BID_QUANTITY_SHORT_OFFSET, 5);
    }

    /**
     * Ask price; 0 if no offers
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askPriceShort() {
        return Codec.getTextDecimal(buffer, offset + ASK_PRICE_SHORT_OFFSET, 5, 2, false);
    }

    /**
     * Ask size; 0 if no offers
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askQuantityShort() {
        return Codec.getDigits(buffer, offset + ASK_QUANTITY_SHORT_OFFSET, 5);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolShort=").append(symbolShort());
        builder.append(", bidPriceShort=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_SHORT_OFFSET, 5);
        builder.append(", bidQuantityShort=");
        Codec.appendText(builder, buffer, offset + BID_QUANTITY_SHORT_OFFSET, 5);
        builder.append(", askPriceShort=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_SHORT_OFFSET, 5);
        builder.append(", askQuantityShort=");
        Codec.appendText(builder, buffer, offset + ASK_QUANTITY_SHORT_OFFSET, 5);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
