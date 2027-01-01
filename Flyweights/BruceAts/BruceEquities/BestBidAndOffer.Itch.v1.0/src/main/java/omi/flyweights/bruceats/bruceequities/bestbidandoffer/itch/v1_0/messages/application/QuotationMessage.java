package omi.flyweights.bruceats.bruceequities.bestbidandoffer.itch.v1_0.messages.application;

import omi.flyweights.bruceats.bruceequities.bestbidandoffer.itch.v1_0.types.Codec;
import omi.flyweights.bruceats.bruceequities.bestbidandoffer.itch.v1_0.types.Flyweight;
import omi.flyweights.bruceats.bruceequities.bestbidandoffer.itch.v1_0.types.Message;
import omi.flyweights.bruceats.bruceequities.bestbidandoffer.itch.v1_0.types.TextView;

/**
 * Represents the QuotationMessage message from the BestBidAndOffer protocol.
 *
 * <p>
 * BBBO will broadcast a real-time update every time that the system's best bid and offer quote is updated during the trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 10;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 26;

    /**
     * Where {@link #bestOfferPrice()} starts, from the message's start.
     */
    public static final int BEST_OFFER_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #bestOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestOfferSize()} starts, from the message's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 38;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuotationMessage() {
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
     * Alway 0
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * The system time when the outbound message was generated
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the execution system.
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
     * The current best bid price for the buy orders posted in the Bruce ATS
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public long bestBidPrice() {
        return Codec.getLongBE(buffer, offset + BEST_BID_PRICE_OFFSET);
    }

    /**
     * Aggregated number of shares available for buy orders posted on the Bruce ATS Best Bid Price
     *
     * @return the value
     */
    public long bestBidSize() {
        return Codec.getIntBE(buffer, offset + BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The current best offer price for the sell orders posted in the Bruce ATS
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_PRICE_DECIMALS
     */
    public long bestOfferPrice() {
        return Codec.getLongBE(buffer, offset + BEST_OFFER_PRICE_OFFSET);
    }

    /**
     * Aggregated number of shares available for sell orders posted on the Bruce ATS Best Offer Price
     *
     * @return the value
     */
    public long bestOfferSize() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        builder.append(", bestBidPrice=").append(Long.toUnsignedString(bestBidPrice()));
        builder.append(", bestBidSize=").append(bestBidSize());
        builder.append(", bestOfferPrice=").append(Long.toUnsignedString(bestOfferPrice()));
        builder.append(", bestOfferSize=").append(bestOfferSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
