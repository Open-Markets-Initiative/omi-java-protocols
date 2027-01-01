package omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.messages.application;

import omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.types.Codec;
import omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.types.Flyweight;
import omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.types.Message;
import omi.flyweights.cboe.bxeequities.auctionfeed.asciipitch.v1_4.types.TextView;

/**
 * Represents the AuctionUpdateMessage message from the AuctionFeed protocol.
 *
 * <p>
 * Disseminates indicative price and size information during auctions for Cboe auction-eligible securities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 8;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #indicativePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #indicativeShares()} starts, from the message's start.
     */
    public static final int INDICATIVE_SHARES_OFFSET = 47;

    /**
     * Where {@link #outsideTolerance()} starts, from the message's start.
     */
    public static final int OUTSIDE_TOLERANCE_OFFSET = 57;

    /**
     * Where {@link #includesPrimary()} starts, from the message's start.
     */
    public static final int INCLUDES_PRIMARY_OFFSET = 58;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionUpdateMessage() {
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
     * Reference price used in tie-breaker situations.
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long referencePrice() {
        return Codec.getTextDecimal(buffer, offset + REFERENCE_PRICE_OFFSET, 19, 6, false);
    }

    /**
     * Price at which the auction would match if executed now.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long indicativePrice() {
        return Codec.getTextDecimal(buffer, offset + INDICATIVE_PRICE_OFFSET, 19, 6, false);
    }

    /**
     * Number of shares at the Indicative Price.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long indicativeShares() {
        return Codec.getDigits(buffer, offset + INDICATIVE_SHARES_OFFSET, 10);
    }

    /**
     * O=Outside tolerance I=Inside tolerance -=Not specified
     *
     * @return the character
     */
    public char outsideTolerance() {
        return (char) (buffer.getByte(offset + OUTSIDE_TOLERANCE_OFFSET) & 0xFF);
    }

    /**
     * P=Includes Primary N=Excludes Primary -=Not specified
     *
     * @return the character
     */
    public char includesPrimary() {
        return (char) (buffer.getByte(offset + INCLUDES_PRIMARY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", auctionType=").append(auctionType());
        builder.append(", referencePrice=");
        Codec.appendText(builder, buffer, offset + REFERENCE_PRICE_OFFSET, 19);
        builder.append(", indicativePrice=");
        Codec.appendText(builder, buffer, offset + INDICATIVE_PRICE_OFFSET, 19);
        builder.append(", indicativeShares=");
        Codec.appendText(builder, buffer, offset + INDICATIVE_SHARES_OFFSET, 10);
        builder.append(", outsideTolerance=").append(outsideTolerance());
        builder.append(", includesPrimary=").append(includesPrimary());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
