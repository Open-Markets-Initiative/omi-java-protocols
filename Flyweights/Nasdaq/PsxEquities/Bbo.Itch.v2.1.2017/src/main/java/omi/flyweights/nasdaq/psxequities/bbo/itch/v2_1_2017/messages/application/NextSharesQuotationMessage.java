package omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2017.messages.application;

import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2017.enums.SecurityClass;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2017.types.Codec;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2017.types.Flyweight;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2017.types.Message;
import omi.flyweights.nasdaq.psxequities.bbo.itch.v2_1_2017.types.TextView;

/**
 * Represents the NextSharesQuotationMessage message from the Bbo protocol.
 *
 * <p>
 * This version of the Quotation message format will be used for Exchange Traded Managed Funds (NextShares). For this asset class, Nasdaq will support both Proxy Price and Net Asset Value (NAV) premium/discount amount for the best bid and offer. Not currently supported for the PSX market (grayed out in the specification).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NextSharesQuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Next Shares Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #nextSharesSymbol()} starts, from the message's start.
     */
    public static final int NEXT_SHARES_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 16;

    /**
     * Where {@link #nasdaqBestBidProxyPrice()} starts, from the message's start.
     */
    public static final int NASDAQ_BEST_BID_PROXY_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #nasdaqBestBidProxyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NASDAQ_BEST_BID_PROXY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nasdaqBestBidSize()} starts, from the message's start.
     */
    public static final int NASDAQ_BEST_BID_SIZE_OFFSET = 21;

    /**
     * Where {@link #nasdaqBestBidNavPremiumDiscountAmount()} starts, from the message's start.
     */
    public static final int NASDAQ_BEST_BID_NAV_PREMIUM_DISCOUNT_AMOUNT_OFFSET = 25;

    /**
     * The decimal places of {@link #nasdaqBestBidNavPremiumDiscountAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int NASDAQ_BEST_BID_NAV_PREMIUM_DISCOUNT_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #nasdaqBestOfferProxyPrice()} starts, from the message's start.
     */
    public static final int NASDAQ_BEST_OFFER_PROXY_PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #nasdaqBestOfferProxyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NASDAQ_BEST_OFFER_PROXY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #nasdaqBestOfferSize()} starts, from the message's start.
     */
    public static final int NASDAQ_BEST_OFFER_SIZE_OFFSET = 33;

    /**
     * Where {@link #nasdaqBestOfferNavPremiumDiscountAmount()} starts, from the message's start.
     */
    public static final int NASDAQ_BEST_OFFER_NAV_PREMIUM_DISCOUNT_AMOUNT_OFFSET = 37;

    /**
     * The decimal places of {@link #nasdaqBestOfferNavPremiumDiscountAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int NASDAQ_BEST_OFFER_NAV_PREMIUM_DISCOUNT_AMOUNT_DECIMALS = 4;

    private final TextView nextSharesSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NextSharesQuotationMessage() {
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
     * Time stamp
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the NextShares symbol in the Nasdaq execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nextSharesSymbol() {
        return nextSharesSymbolView.wrap(buffer, offset + NEXT_SHARES_SYMBOL_OFFSET);
    }

    /**
     * Denotes the NextShares symbol in the Nasdaq execution system.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long nextSharesSymbolRaw() {
        return Codec.getLongBE(buffer, offset + NEXT_SHARES_SYMBOL_OFFSET);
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
     * Denotes the Nasdaq best bid price for NextShares in proxy price format.
     *
     * @return the raw integer, the value times ten to the power of NASDAQ_BEST_BID_PROXY_PRICE_DECIMALS
     */
    public long nasdaqBestBidProxyPrice() {
        return Codec.getIntBE(buffer, offset + NASDAQ_BEST_BID_PROXY_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq market center system at the Nasdaq best bid price.
     *
     * @return the value
     */
    public long nasdaqBestBidSize() {
        return Codec.getIntBE(buffer, offset + NASDAQ_BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes premium or discount amount to the NAV reflected in the Nasdaq best bid. Please note: This is a signed (+/-) field.
     *
     * @return the raw integer, the value times ten to the power of NASDAQ_BEST_BID_NAV_PREMIUM_DISCOUNT_AMOUNT_DECIMALS
     */
    public int nasdaqBestBidNavPremiumDiscountAmount() {
        return Codec.getIntBE(buffer, offset + NASDAQ_BEST_BID_NAV_PREMIUM_DISCOUNT_AMOUNT_OFFSET);
    }

    /**
     * Denotes the Nasdaq best offer for the NextShares in proxy price format.
     *
     * @return the raw integer, the value times ten to the power of NASDAQ_BEST_OFFER_PROXY_PRICE_DECIMALS
     */
    public long nasdaqBestOfferProxyPrice() {
        return Codec.getIntBE(buffer, offset + NASDAQ_BEST_OFFER_PROXY_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq market center system at the Nasdaq best offer price.
     *
     * @return the value
     */
    public long nasdaqBestOfferSize() {
        return Codec.getIntBE(buffer, offset + NASDAQ_BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the premium or discount amount to the NAV reflected in the Nasdaq best offer. Please note: this is a signed (+/-) field.
     *
     * @return the raw integer, the value times ten to the power of NASDAQ_BEST_OFFER_NAV_PREMIUM_DISCOUNT_AMOUNT_DECIMALS
     */
    public int nasdaqBestOfferNavPremiumDiscountAmount() {
        return Codec.getIntBE(buffer, offset + NASDAQ_BEST_OFFER_NAV_PREMIUM_DISCOUNT_AMOUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", nextSharesSymbol=").append(nextSharesSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        builder.append(", nasdaqBestBidProxyPrice=").append(nasdaqBestBidProxyPrice());
        builder.append(", nasdaqBestBidSize=").append(nasdaqBestBidSize());
        builder.append(", nasdaqBestBidNavPremiumDiscountAmount=").append(nasdaqBestBidNavPremiumDiscountAmount());
        builder.append(", nasdaqBestOfferProxyPrice=").append(nasdaqBestOfferProxyPrice());
        builder.append(", nasdaqBestOfferSize=").append(nasdaqBestOfferSize());
        builder.append(", nasdaqBestOfferNavPremiumDiscountAmount=").append(nasdaqBestOfferNavPremiumDiscountAmount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
