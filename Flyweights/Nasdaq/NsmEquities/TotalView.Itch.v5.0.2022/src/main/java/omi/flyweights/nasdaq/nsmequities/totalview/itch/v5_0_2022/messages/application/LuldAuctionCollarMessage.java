package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2022.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2022.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2022.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2022.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2022.types.TextView;

/**
 * Represents the LuldAuctionCollarMessage message from the TotalView protocol.
 *
 * <p>
 * Indicates the auction collar thresholds within which a paused security can reopen following a LULD trading pause
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LuldAuctionCollarMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Luld Auction Collar Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 10;

    /**
     * Where {@link #auctionCollarReferencePrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #auctionCollarReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #upperAuctionCollarPrice()} starts, from the message's start.
     */
    public static final int UPPER_AUCTION_COLLAR_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #upperAuctionCollarPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_AUCTION_COLLAR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lowerAuctionCollarPrice()} starts, from the message's start.
     */
    public static final int LOWER_AUCTION_COLLAR_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #lowerAuctionCollarPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_AUCTION_COLLAR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #auctionCollarExtension()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_EXTENSION_OFFSET = 30;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LuldAuctionCollarMessage() {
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
     * Locate Code uniquely assigned to the security symbol for the day
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Reference price used to set the auction collars
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS
     */
    public long auctionCollarReferencePrice() {
        return Codec.getIntBE(buffer, offset + AUCTION_COLLAR_REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the price of the upper auction collar threshold
     *
     * @return the raw integer, the value times ten to the power of UPPER_AUCTION_COLLAR_PRICE_DECIMALS
     */
    public long upperAuctionCollarPrice() {
        return Codec.getIntBE(buffer, offset + UPPER_AUCTION_COLLAR_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the price of the lower auction collar threshold
     *
     * @return the raw integer, the value times ten to the power of LOWER_AUCTION_COLLAR_PRICE_DECIMALS
     */
    public long lowerAuctionCollarPrice() {
        return Codec.getIntBE(buffer, offset + LOWER_AUCTION_COLLAR_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the number of extensions to the Reopening Auction
     *
     * @return the value
     */
    public long auctionCollarExtension() {
        return Codec.getIntBE(buffer, offset + AUCTION_COLLAR_EXTENSION_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        builder.append(", auctionCollarReferencePrice=").append(auctionCollarReferencePrice());
        builder.append(", upperAuctionCollarPrice=").append(upperAuctionCollarPrice());
        builder.append(", lowerAuctionCollarPrice=").append(lowerAuctionCollarPrice());
        builder.append(", auctionCollarExtension=").append(auctionCollarExtension());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
