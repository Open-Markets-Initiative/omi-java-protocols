package omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.messages.application;

import omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.types.Codec;
import omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.types.Flyweight;
import omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.types.Message;
import omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.types.TextView;

/**
 * Represents the AuctionSummaryMessage message from the AuctionFeed protocol.
 *
 * <p>
 * Disseminates the results of an auction in a Cboe auction-eligible security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 28;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionSummaryMessage() {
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
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * O=Opening C=Closing H=Halt V=Volatility P=Periodic U=Cboe Closing Cross
     *
     * @return the character
     */
    public char auctionType() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Auction price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long price() {
        return Codec.getTextDecimal(buffer, offset + PRICE_OFFSET, 19, 6, false);
    }

    /**
     * Cumulative number of shares executed during the auction.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long shares() {
        return Codec.getDigits(buffer, offset + SHARES_OFFSET, 10);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", auctionType=").append(auctionType());
        builder.append(", price=");
        Codec.appendText(builder, buffer, offset + PRICE_OFFSET, 19);
        builder.append(", shares=");
        Codec.appendText(builder, buffer, offset + SHARES_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
