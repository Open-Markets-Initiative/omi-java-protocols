package omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application;

import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.Codec;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.Message;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.TextView;

/**
 * Represents the BboQuotationMessage message from the Qbbo protocol.
 *
 * <p>
 * BBO products will broadcast a real-time update every time that the exchange's best bid and offer quote is updated during the trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BboQuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bbo Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 2;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 8;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 16;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 21;

    /**
     * Where {@link #bestOfferPrice()} starts, from the message's start.
     */
    public static final int BEST_OFFER_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #bestOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestOfferSize()} starts, from the message's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 29;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BboQuotationMessage() {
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
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Timestamp
     *
     * @return the value
     */
    public long timeStamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIME_STAMP_OFFSET);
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
     * Indicates the primary listing market for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #securityClassRaw()}
     */
    public SecurityClass securityClass() {
        return SecurityClass.get(securityClassRaw());
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value as it was sent
     */
    public char securityClassRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CLASS_OFFSET) & 0xFF);
    }

    /**
     * Denotes the best bid price, or the highest price for market buy order(s) in the execution system.
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public long bestBidPrice() {
        return Codec.getIntBE(buffer, offset + BEST_BID_PRICE_OFFSET) & 0xFFFFFFFFL;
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
        return Codec.getIntBE(buffer, offset + BEST_OFFER_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the execution system at the best offer price.
     *
     * @return the value
     */
    public long bestOfferSize() {
        return Codec.getIntBE(buffer, offset + BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timeStamp=").append(timeStamp());
        builder.append(", stock=").append(stock());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", bestBidPrice=").append(bestBidPrice());
        builder.append(", bestBidSize=").append(bestBidSize());
        builder.append(", bestOfferPrice=").append(bestOfferPrice());
        builder.append(", bestOfferSize=").append(bestOfferSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
