package omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.enums.BestBidExchanges;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.enums.BestOfferExchanges;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.TextView;

/**
 * Represents the ConsolidatedQuotationMessage message from the BasicPlus protocol.
 *
 * <p>
 * Consolidated BBO will broadcast a real-time update every time the Consolidated BBO across Nasdaq owned and operated exchanges is updated throughout the trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedQuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 8;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 24;

    /**
     * Where {@link #bestOfferPrice()} starts, from the message's start.
     */
    public static final int BEST_OFFER_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #bestOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #bestOfferSize()} starts, from the message's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 36;

    /**
     * Where {@link #bestBidExchanges()} starts, from the message's start.
     */
    public static final int BEST_BID_EXCHANGES_OFFSET = 40;

    /**
     * Where {@link #bestOfferExchanges()} starts, from the message's start.
     */
    public static final int BEST_OFFER_EXCHANGES_OFFSET = 41;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedQuotationMessage() {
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
     * Timestamp represented in nanoseconds since Epoch 1/1/1970, 00:00:00 UTC.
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
     * Denotes the best bid price, or the highest price for market buy order(s) in the execution system.
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public long bestBidPrice() {
        return Codec.getLongBE(buffer, offset + BEST_BID_PRICE_OFFSET);
    }

    /**
     * Denotes the aggregated number of shares available for display within the execution system at the best bid price.
     *
     * @return the value
     */
    public long bestBidSize() {
        return Codec.getIntBE(buffer, offset + BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the Nasdaq exchange's best offer price, or the lowest price for market sell order(s) in the execution system.
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_PRICE_DECIMALS
     */
    public long bestOfferPrice() {
        return Codec.getLongBE(buffer, offset + BEST_OFFER_PRICE_OFFSET);
    }

    /**
     * Denotes the aggregated number of shares available for display within the execution system at the best offer price.
     *
     * @return the value
     */
    public long bestOfferSize() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Exchange(s) the best bid information is relative to (Appendix E).
     *
     * @return the value, or null when the protocol declares none for {@link #bestBidExchangesRaw()}
     */
    public BestBidExchanges bestBidExchanges() {
        return BestBidExchanges.get(bestBidExchangesRaw());
    }

    /**
     * The Exchange(s) the best bid information is relative to (Appendix E).
     *
     * @return the value as it was sent
     */
    public short bestBidExchangesRaw() {
        return (short) (buffer.getByte(offset + BEST_BID_EXCHANGES_OFFSET) & 0xFF);
    }

    /**
     * The Exchange(s) the best offer information is relative to (Appendix E).
     *
     * @return the value, or null when the protocol declares none for {@link #bestOfferExchangesRaw()}
     */
    public BestOfferExchanges bestOfferExchanges() {
        return BestOfferExchanges.get(bestOfferExchangesRaw());
    }

    /**
     * The Exchange(s) the best offer information is relative to (Appendix E).
     *
     * @return the value as it was sent
     */
    public short bestOfferExchangesRaw() {
        return (short) (buffer.getByte(offset + BEST_OFFER_EXCHANGES_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        builder.append(", bestBidPrice=").append(Long.toUnsignedString(bestBidPrice()));
        builder.append(", bestBidSize=").append(bestBidSize());
        builder.append(", bestOfferPrice=").append(Long.toUnsignedString(bestOfferPrice()));
        builder.append(", bestOfferSize=").append(bestOfferSize());
        BestBidExchanges bestBidExchanges = bestBidExchanges();
        if (bestBidExchanges == null) {
            builder.append(", bestBidExchanges=").append(bestBidExchangesRaw());
        }
        else {
            builder.append(", bestBidExchanges=").append(bestBidExchanges.name());
        }
        BestOfferExchanges bestOfferExchanges = bestOfferExchanges();
        if (bestOfferExchanges == null) {
            builder.append(", bestOfferExchanges=").append(bestOfferExchangesRaw());
        }
        else {
            builder.append(", bestOfferExchanges=").append(bestOfferExchanges.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
