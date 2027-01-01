package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.messages.application;

import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.ListingMarket;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.ProductType;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Codec;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Flyweight;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Message;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.TextView;

/**
 * Represents the TradeCancellationMessage message from the Level1 protocol.
 *
 * <p>
 * Cancellation of a trade, reducing total volume, value and transactions by the amount of the cancellation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancellationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancellation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 97;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 12;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 5;

    /**
     * Where {@link #buyerId()} starts, from the message's start.
     */
    public static final int BUYER_ID_OFFSET = 32;

    /**
     * Where {@link #sellerId()} starts, from the message's start.
     */
    public static final int SELLER_ID_OFFSET = 35;

    /**
     * Where {@link #tradeTimeStamp()} starts, from the message's start.
     */
    public static final int TRADE_TIME_STAMP_OFFSET = 38;

    /**
     * Where {@link #originalTradeId()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_ID_OFFSET = 44;

    /**
     * Where {@link #lastSale()} starts, from the message's start.
     */
    public static final int LAST_SALE_OFFSET = 53;

    /**
     * The decimal places of {@link #lastSale()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_SALE_DECIMALS = 5;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 64;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 87;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 88;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 89;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancellationMessage() {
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
     * Stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Volume of shares traded.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long volume() {
        return Codec.getDigits(buffer, offset + VOLUME_OFFSET, 9);
    }

    /**
     * Price at which the transaction took place.
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long tradePrice() {
        return Codec.getTextDecimal(buffer, offset + TRADE_PRICE_OFFSET, 11, 5, false);
    }

    /**
     * Identifies the buying broker.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyerId() {
        return Codec.getDigits(buffer, offset + BUYER_ID_OFFSET, 3);
    }

    /**
     * Identifies the selling broker.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellerId() {
        return Codec.getDigits(buffer, offset + SELLER_ID_OFFSET, 3);
    }

    /**
     * Time of trade.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradeTimeStamp() {
        return Codec.getClock(buffer, offset + TRADE_TIME_STAMP_OFFSET, 6, "hhiiss");
    }

    /**
     * Trade number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originalTradeId() {
        return Codec.getDigits(buffer, offset + ORIGINAL_TRADE_ID_OFFSET, 9);
    }

    /**
     * Last sale price of the symbol.
     *
     * @return the raw integer, the value times ten to the power of LAST_SALE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lastSale() {
        return Codec.getTextDecimal(buffer, offset + LAST_SALE_OFFSET, 11, 5, false);
    }

    /**
     * The time at which the business action occurred.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingSystemTimeStamp() {
        return Codec.getClock(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23, "yyyyooddhhiissfffffffff");
    }

    /**
     * The market on which a security is listed.
     *
     * @return the value, or null when the protocol declares none for {@link #listingMarketRaw()}
     */
    public ListingMarket listingMarket() {
        return ListingMarket.get(listingMarketRaw());
    }

    /**
     * The market on which a security is listed.
     *
     * @return the value as it was sent
     */
    public char listingMarketRaw() {
        return (char) (buffer.getByte(offset + LISTING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * The product type for a symbol.
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * The product type for a symbol.
     *
     * @return the value as it was sent
     */
    public char productTypeRaw() {
        return (char) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Effective date of the trade, filled in only when it differs from the current date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradeDate() {
        return Codec.getClock(buffer, offset + TRADE_DATE_OFFSET, 8, "yyyyoodd");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 9);
        builder.append(", tradePrice=");
        Codec.appendText(builder, buffer, offset + TRADE_PRICE_OFFSET, 11);
        builder.append(", buyerId=");
        Codec.appendText(builder, buffer, offset + BUYER_ID_OFFSET, 3);
        builder.append(", sellerId=");
        Codec.appendText(builder, buffer, offset + SELLER_ID_OFFSET, 3);
        builder.append(", tradeTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADE_TIME_STAMP_OFFSET, 6);
        builder.append(", originalTradeId=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_TRADE_ID_OFFSET, 9);
        builder.append(", lastSale=");
        Codec.appendText(builder, buffer, offset + LAST_SALE_OFFSET, 11);
        builder.append(", tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        ListingMarket listingMarket = listingMarket();
        if (listingMarket == null) {
            builder.append(", listingMarket=").append(listingMarketRaw());
        }
        else {
            builder.append(", listingMarket=").append(listingMarket.name());
        }
        ProductType productType = productType();
        if (productType == null) {
            builder.append(", productType=").append(productTypeRaw());
        }
        else {
            builder.append(", productType=").append(productType.name());
        }
        builder.append(", tradeDate=");
        Codec.appendText(builder, buffer, offset + TRADE_DATE_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
