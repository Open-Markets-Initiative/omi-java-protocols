package omi.flyweights.nasdaq.nsmequities.matchview.asciiitch.v1_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.matchview.asciiitch.v1_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.matchview.asciiitch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.matchview.asciiitch.v1_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.matchview.asciiitch.v1_0.types.TextView;

/**
 * Represents the BestBidAndOfferMessage message from the MatchView protocol.
 *
 * <p>
 * Nasdaq's internal view of the National Best Bid and Offer, used with OUCH to prevent trade-throughs and quote-throughs. For this feed, the only message type is "U".
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidAndOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid And Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 6;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 4;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidAndOfferMessage() {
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
     * The Stock Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The Stock Symbol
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
     * The price on the bid with 6 whole number places followed by 4 decimal digits. The decimal point is implied by position; it does not appear inside the price field. The price is padded with spaces on the left.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidPrice() {
        return Codec.getTextDecimal(buffer, offset + BID_PRICE_OFFSET, 10, 4, false);
    }

    /**
     * The price on the ask with 6 whole number places followed by 4 decimal digits. The decimal point is implied by position; it does not appear inside the price field. The price is padded with spaces on the left.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askPrice() {
        return Codec.getTextDecimal(buffer, offset + ASK_PRICE_OFFSET, 10, 4, false);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", bidPrice=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_OFFSET, 10);
        builder.append(", askPrice=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
