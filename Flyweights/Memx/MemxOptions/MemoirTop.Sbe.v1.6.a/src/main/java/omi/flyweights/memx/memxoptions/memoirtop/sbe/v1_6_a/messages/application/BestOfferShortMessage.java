package omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.messages.application;

import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Codec;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.Message;
import omi.flyweights.memx.memxoptions.memoirtop.sbe.v1_6_a.types.TextView;

/**
 * Represents the BestOfferShortMessage message from the MemoirTop protocol.
 *
 * <p>
 * BestOfferShortMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestOfferShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Offer Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #totalOfferSizeShort()} starts, from the message's start.
     */
    public static final int TOTAL_OFFER_SIZE_SHORT_OFFSET = 16;

    /**
     * Where {@link #custOfferSizeShort()} starts, from the message's start.
     */
    public static final int CUST_OFFER_SIZE_SHORT_OFFSET = 18;

    /**
     * Where {@link #offerPriceShort()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_SHORT_OFFSET = 20;

    /**
     * The decimal places of {@link #offerPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_SHORT_DECIMALS = 2;

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestOfferShortMessage() {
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
     * TotalOfferSize
     *
     * @return the value
     */
    public int totalOfferSizeShort() {
        return Codec.getShortBE(buffer, offset + TOTAL_OFFER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * CustOfferSize
     *
     * @return the value
     */
    public int custOfferSizeShort() {
        return Codec.getShortBE(buffer, offset + CUST_OFFER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * OfferPrice
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_SHORT_DECIMALS
     */
    public int offerPriceShort() {
        return Codec.getShortBE(buffer, offset + OFFER_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        builder.append(", totalOfferSizeShort=").append(totalOfferSizeShort());
        builder.append(", custOfferSizeShort=").append(custOfferSizeShort());
        builder.append(", offerPriceShort=").append(offerPriceShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
