package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application;

import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.enums.AuctionType;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Codec;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Flyweight;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Message;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.TextView;

/**
 * Represents the AuctionUpdateMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * Auction Update messages are used to disseminate Cboe price and size information during auctions for Cboe listed securities on BZX, and for Periodic Auctions on BYX.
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
     * Where {@link #stockSymbolLong()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_LONG_OFFSET = 0;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 8;

    /**
     * Where {@link #referencePriceShort()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_SHORT_OFFSET = 9;

    /**
     * The decimal places of {@link #referencePriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_SHORT_DECIMALS = 4;

    /**
     * Where {@link #buyShares()} starts, from the message's start.
     */
    public static final int BUY_SHARES_OFFSET = 19;

    /**
     * Where {@link #sellShares()} starts, from the message's start.
     */
    public static final int SELL_SHARES_OFFSET = 29;

    /**
     * Where {@link #indicativePriceShort()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_SHORT_OFFSET = 39;

    /**
     * The decimal places of {@link #indicativePriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_SHORT_DECIMALS = 4;

    /**
     * Where {@link #auctionOnlyPriceShort()} starts, from the message's start.
     */
    public static final int AUCTION_ONLY_PRICE_SHORT_OFFSET = 49;

    /**
     * The decimal places of {@link #auctionOnlyPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_ONLY_PRICE_SHORT_DECIMALS = 4;

    private final TextView stockSymbolLongView = new TextView(8, (byte) ' ', false, true);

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
     * BBO Collared auction price.
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long referencePriceShort() {
        return Codec.getTextDecimal(buffer, offset + REFERENCE_PRICE_SHORT_OFFSET, 10, 4, false);
    }

    /**
     * Number of shares on buy side at the Reference Price. Shares matched for Cboe Market Close.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyShares() {
        return Codec.getDigits(buffer, offset + BUY_SHARES_OFFSET, 10);
    }

    /**
     * Number of shares on sell side at the Reference Price. Shares matched for Cboe Market Close.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellShares() {
        return Codec.getDigits(buffer, offset + SELL_SHARES_OFFSET, 10);
    }

    /**
     * Price at which the auction book and the continuous book would match.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long indicativePriceShort() {
        return Codec.getTextDecimal(buffer, offset + INDICATIVE_PRICE_SHORT_OFFSET, 10, 4, false);
    }

    /**
     * Price at which the auction book would match using only Eligible Auction Orders.
     *
     * @return the raw integer, the value times ten to the power of AUCTION_ONLY_PRICE_SHORT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long auctionOnlyPriceShort() {
        return Codec.getTextDecimal(buffer, offset + AUCTION_ONLY_PRICE_SHORT_OFFSET, 10, 4, false);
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
        builder.append(", referencePriceShort=");
        Codec.appendText(builder, buffer, offset + REFERENCE_PRICE_SHORT_OFFSET, 10);
        builder.append(", buyShares=");
        Codec.appendText(builder, buffer, offset + BUY_SHARES_OFFSET, 10);
        builder.append(", sellShares=");
        Codec.appendText(builder, buffer, offset + SELL_SHARES_OFFSET, 10);
        builder.append(", indicativePriceShort=");
        Codec.appendText(builder, buffer, offset + INDICATIVE_PRICE_SHORT_OFFSET, 10);
        builder.append(", auctionOnlyPriceShort=");
        Codec.appendText(builder, buffer, offset + AUCTION_ONLY_PRICE_SHORT_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
