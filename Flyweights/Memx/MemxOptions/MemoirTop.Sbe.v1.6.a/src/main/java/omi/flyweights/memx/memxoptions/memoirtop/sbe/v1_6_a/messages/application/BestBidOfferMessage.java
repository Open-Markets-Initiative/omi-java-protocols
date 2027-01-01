package omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application;

import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Codec;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Message;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.TextView;

/**
 * Represents the BestBidOfferMessage message from the MemoirTop protocol.
 *
 * <p>
 * BestBidOfferMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #totalBidSize()} starts, from the message's start.
     */
    public static final int TOTAL_BID_SIZE_OFFSET = 16;

    /**
     * Where {@link #custBidSize()} starts, from the message's start.
     */
    public static final int CUST_BID_SIZE_OFFSET = 20;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #totalOfferSize()} starts, from the message's start.
     */
    public static final int TOTAL_OFFER_SIZE_OFFSET = 32;

    /**
     * Where {@link #custOfferSize()} starts, from the message's start.
     */
    public static final int CUST_OFFER_SIZE_OFFSET = 36;

    /**
     * Where {@link #offerPrice()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #offerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_DECIMALS = 8;

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidOfferMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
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
     * TotalBidSize
     *
     * @return the value
     */
    public long totalBidSize() {
        return Codec.getIntBE(buffer, offset + TOTAL_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CustBidSize
     *
     * @return the value
     */
    public long custBidSize() {
        return Codec.getIntBE(buffer, offset + CUST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * BidPrice
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * TotalOfferSize
     *
     * @return the value
     */
    public long totalOfferSize() {
        return Codec.getIntBE(buffer, offset + TOTAL_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CustOfferSize
     *
     * @return the value
     */
    public long custOfferSize() {
        return Codec.getIntBE(buffer, offset + CUST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OfferPrice
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_DECIMALS
     */
    public long offerPrice() {
        return Codec.getLongBE(buffer, offset + OFFER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        builder.append(", totalBidSize=").append(totalBidSize());
        builder.append(", custBidSize=").append(custBidSize());
        builder.append(", bidPrice=").append(Long.toUnsignedString(bidPrice()));
        builder.append(", totalOfferSize=").append(totalOfferSize());
        builder.append(", custOfferSize=").append(custOfferSize());
        builder.append(", offerPrice=").append(Long.toUnsignedString(offerPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
