package omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.messages.application;

import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.enums.MarketStatus;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.enums.PricingMethod;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.enums.ShortSellingStatus;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.types.Codec;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.types.Flyweight;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.types.Message;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.types.TextView;

/**
 * Represents the TradingStatusMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Provides information about the status of trading on a per-issue basis. Delivered when there is a change in the tag.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timeMicroseconds()} starts, from the message's start.
     */
    public static final int TIME_MICROSECONDS_OFFSET = 0;

    /**
     * Where {@link #marketStatus()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_OFFSET = 4;

    /**
     * Where {@link #statusFlag()} starts, from the message's start.
     */
    public static final int STATUS_FLAG_OFFSET = 5;

    /**
     * Where {@link #shortSellingStatus()} starts, from the message's start.
     */
    public static final int SHORT_SELLING_STATUS_OFFSET = 7;

    /**
     * Where {@link #pricingMethod()} starts, from the message's start.
     */
    public static final int PRICING_METHOD_OFFSET = 8;

    /**
     * Where {@link #bookCenterPrice()} starts, from the message's start.
     */
    public static final int BOOK_CENTER_PRICE_OFFSET = 9;

    /**
     * The decimal places of {@link #bookCenterPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BOOK_CENTER_PRICE_DECIMALS = 4;

    private final TextView statusFlagView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Time to the nearest microsecond
     *
     * @return the value
     */
    public long timeMicroseconds() {
        return Codec.getIntBE(buffer, offset + TIME_MICROSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates market status
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusRaw()}
     */
    public MarketStatus marketStatus() {
        return MarketStatus.get(marketStatusRaw());
    }

    /**
     * Indicates market status
     *
     * @return the value as it was sent
     */
    public short marketStatusRaw() {
        return (short) (buffer.getByte(offset + MARKET_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Indicates trading status
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView statusFlag() {
        return statusFlagView.wrap(buffer, offset + STATUS_FLAG_OFFSET);
    }

    /**
     * Indicates trading status
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long statusFlagRaw() {
        return (Codec.getShortBE(buffer, offset + STATUS_FLAG_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates application of the Short Selling Regulation
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellingStatusRaw()}
     */
    public ShortSellingStatus shortSellingStatus() {
        return ShortSellingStatus.get(shortSellingStatusRaw());
    }

    /**
     * Indicates application of the Short Selling Regulation
     *
     * @return the value as it was sent
     */
    public short shortSellingStatusRaw() {
        return (short) (buffer.getByte(offset + SHORT_SELLING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Indicates method of pricing or status of quote display after the tag is delivered
     *
     * @return the value, or null when the protocol declares none for {@link #pricingMethodRaw()}
     */
    public PricingMethod pricingMethod() {
        return PricingMethod.get(pricingMethodRaw());
    }

    /**
     * Indicates method of pricing or status of quote display after the tag is delivered
     *
     * @return the value as it was sent
     */
    public short pricingMethodRaw() {
        return (short) (buffer.getByte(offset + PRICING_METHOD_OFFSET) & 0xFF);
    }

    /**
     * Set to the book center price while the Itayose method is in place or while a quote is displayed
     *
     * @return the raw integer, the value times ten to the power of BOOK_CENTER_PRICE_DECIMALS
     */
    public long bookCenterPrice() {
        return Codec.getLongBE(buffer, offset + BOOK_CENTER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeMicroseconds=").append(timeMicroseconds());
        MarketStatus marketStatus = marketStatus();
        if (marketStatus == null) {
            builder.append(", marketStatus=").append(marketStatusRaw());
        }
        else {
            builder.append(", marketStatus=").append(marketStatus.name());
        }
        builder.append(", statusFlag=").append(statusFlag());
        ShortSellingStatus shortSellingStatus = shortSellingStatus();
        if (shortSellingStatus == null) {
            builder.append(", shortSellingStatus=").append(shortSellingStatusRaw());
        }
        else {
            builder.append(", shortSellingStatus=").append(shortSellingStatus.name());
        }
        PricingMethod pricingMethod = pricingMethod();
        if (pricingMethod == null) {
            builder.append(", pricingMethod=").append(pricingMethodRaw());
        }
        else {
            builder.append(", pricingMethod=").append(pricingMethod.name());
        }
        builder.append(", bookCenterPrice=").append(Long.toUnsignedString(bookCenterPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
