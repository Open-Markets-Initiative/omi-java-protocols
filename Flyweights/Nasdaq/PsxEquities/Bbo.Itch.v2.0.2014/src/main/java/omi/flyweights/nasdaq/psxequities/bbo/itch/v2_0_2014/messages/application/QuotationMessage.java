package omi.flyweights.nasdaq.psxequities.bbo.itch.v2_0_2014.messages.application;

import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_0_2014.enums.SecurityClass;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_0_2014.types.Codec;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_0_2014.types.Flyweight;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_0_2014.types.Message;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_0_2014.types.TextView;

/**
 * Represents the QuotationMessage message from the Bbo protocol.
 *
 * <p>
 * PSX BBO will broadcast a real-time update every time that the exchange's best bid and offer quote is updated during the trading day.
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
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 8;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 16;

    /**
     * Where {@link #psxBestBidPrice()} starts, from the message's start.
     */
    public static final int PSX_BEST_BID_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #psxBestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PSX_BEST_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #psxBestBidSize()} starts, from the message's start.
     */
    public static final int PSX_BEST_BID_SIZE_OFFSET = 21;

    /**
     * Where {@link #psxBestOfferPrice()} starts, from the message's start.
     */
    public static final int PSX_BEST_OFFER_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #psxBestOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PSX_BEST_OFFER_PRICE_DECIMALS = 4;

    /**
     * Where {@link #psxBestOfferSize()} starts, from the message's start.
     */
    public static final int PSX_BEST_OFFER_SIZE_OFFSET = 29;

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
     * NASDAQ OMX internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Time stamp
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
     * Denotes the PSX best bid price, the highest price for market buy order(s) in the PSX system.
     *
     * @return the raw integer, the value times ten to the power of PSX_BEST_BID_PRICE_DECIMALS
     */
    public long psxBestBidPrice() {
        return Codec.getIntBE(buffer, offset + PSX_BEST_BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the PSX market center system at the PSX best bid Price.
     *
     * @return the value
     */
    public long psxBestBidSize() {
        return Codec.getIntBE(buffer, offset + PSX_BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the PSX exchange's best offer price, the lowest price for market sell order(s) in the PSX system.
     *
     * @return the raw integer, the value times ten to the power of PSX_BEST_OFFER_PRICE_DECIMALS
     */
    public long psxBestOfferPrice() {
        return Codec.getIntBE(buffer, offset + PSX_BEST_OFFER_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the PSX market center system at the PSX Best Offer Price.
     *
     * @return the value
     */
    public long psxBestOfferSize() {
        return Codec.getIntBE(buffer, offset + PSX_BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", psxBestBidPrice=").append(psxBestBidPrice());
        builder.append(", psxBestBidSize=").append(psxBestBidSize());
        builder.append(", psxBestOfferPrice=").append(psxBestOfferPrice());
        builder.append(", psxBestOfferSize=").append(psxBestOfferSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
