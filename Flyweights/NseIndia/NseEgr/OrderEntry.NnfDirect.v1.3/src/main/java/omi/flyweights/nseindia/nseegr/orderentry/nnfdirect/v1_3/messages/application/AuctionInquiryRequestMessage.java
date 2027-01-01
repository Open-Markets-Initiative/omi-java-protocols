package omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Message;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.TextView;

/**
 * Represents the AuctionInquiryRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as AUCTION_INQUIRY_IN
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionInquiryRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Inquiry Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 10;

    /**
     * Where {@link #auctionNo()} starts, from the message's start.
     */
    public static final int AUCTION_NO_OFFSET = 12;

    /**
     * Where {@link #pageIndicator()} starts, from the message's start.
     */
    public static final int PAGE_INDICATOR_OFFSET = 14;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionInquiryRequestMessage() {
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
     * Symbol of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of the security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return (Codec.getShortBE(buffer, offset + SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * This field should contain the auction number
     *
     * @return the value
     */
    public short auctionNo() {
        return Codec.getShortBE(buffer, offset + AUCTION_NO_OFFSET);
    }

    /**
     * This field is to help the user browse through various pages of information
     *
     * @return the character
     */
    public char pageIndicator() {
        return (char) (buffer.getByte(offset + PAGE_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", auctionNo=").append(auctionNo());
        builder.append(", pageIndicator=").append(pageIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
