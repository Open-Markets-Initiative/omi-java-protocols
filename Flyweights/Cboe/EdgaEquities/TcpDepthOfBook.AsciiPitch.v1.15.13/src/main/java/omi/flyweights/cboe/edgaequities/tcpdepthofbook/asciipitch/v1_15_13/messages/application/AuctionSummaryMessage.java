package omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.messages.application;

import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.enums.AuctionType;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.types.Codec;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.types.Flyweight;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.types.Message;
import omi.flyweights.cboe.edgaequities.tcpdepthofbook.asciipitch.v1_15_13.types.TextView;

/**
 * Represents the AuctionSummaryMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * Auction Summary messages are used to disseminate the results of an auction of a Cboe listed security on BZX, and for Periodic Auctions on BYX.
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
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #stockSymbolLong()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_LONG_OFFSET = 0;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 8;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 9;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 4;

    /**
     * Where {@link #sharesLong()} starts, from the message's start.
     */
    public static final int SHARES_LONG_OFFSET = 19;

    private final TextView stockSymbolLongView = new TextView(8, (byte) ' ', false, true);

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
     * Stock symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbolLong() {
        return stockSymbolLongView.wrap(buffer, offset + STOCK_SYMBOL_LONG_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockSymbolLongRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_SYMBOL_LONG_OFFSET);
    }

    /**
     * Auction Type
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction Type
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceShort() {
        return Codec.getTextDecimal(buffer, offset + PRICE_SHORT_OFFSET, 10, 4, false);
    }

    /**
     * Cumulative number of shares executed during the auction. Shares executed in the CMC match.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sharesLong() {
        return Codec.getDigits(buffer, offset + SHARES_LONG_OFFSET, 10);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockSymbolLong=").append(stockSymbolLong());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", priceShort=");
        Codec.appendText(builder, buffer, offset + PRICE_SHORT_OFFSET, 10);
        builder.append(", sharesLong=");
        Codec.appendText(builder, buffer, offset + SHARES_LONG_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
