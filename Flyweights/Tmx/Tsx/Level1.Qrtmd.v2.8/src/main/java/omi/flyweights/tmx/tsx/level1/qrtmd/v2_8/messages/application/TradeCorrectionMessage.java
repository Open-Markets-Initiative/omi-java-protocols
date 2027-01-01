package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.messages.application;

import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.Bypass;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.CrossType;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.IsConditional;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.IsDark;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.IsMidOnly;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.ListingMarket;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.Moc;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.OpeningTrade;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.ProductType;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.SettlementTerms;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Codec;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Flyweight;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Message;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.TextView;

/**
 * Represents the TradeCorrectionMessage message from the Level1 protocol.
 *
 * <p>
 * Correction of a trade already disseminated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 114;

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
     * Where {@link #lastSale()} starts, from the message's start.
     */
    public static final int LAST_SALE_OFFSET = 44;

    /**
     * The decimal places of {@link #lastSale()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_SALE_DECIMALS = 5;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 55;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 64;

    /**
     * Where {@link #moc()} starts, from the message's start.
     */
    public static final int MOC_OFFSET = 65;

    /**
     * Where {@link #bypass()} starts, from the message's start.
     */
    public static final int BYPASS_OFFSET = 66;

    /**
     * Where {@link #openingTrade()} starts, from the message's start.
     */
    public static final int OPENING_TRADE_OFFSET = 67;

    /**
     * Where {@link #settlementTerms()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TERMS_OFFSET = 68;

    /**
     * Where {@link #originalTradeId()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_ID_OFFSET = 69;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 78;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 101;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 102;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 103;

    /**
     * Where {@link #isMidOnly()} starts, from the message's start.
     */
    public static final int IS_MID_ONLY_OFFSET = 111;

    /**
     * Where {@link #isDark()} starts, from the message's start.
     */
    public static final int IS_DARK_OFFSET = 112;

    /**
     * Where {@link #isConditional()} starts, from the message's start.
     */
    public static final int IS_CONDITIONAL_OFFSET = 113;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionMessage() {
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
     * Last sale price of the symbol.
     *
     * @return the raw integer, the value times ten to the power of LAST_SALE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lastSale() {
        return Codec.getTextDecimal(buffer, offset + LAST_SALE_OFFSET, 11, 5, false);
    }

    /**
     * Unique identifier per stock assigned to each trade.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeId() {
        return Codec.getDigits(buffer, offset + TRADE_ID_OFFSET, 9);
    }

    /**
     * Identifies the type of an intentional cross.
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Identifies the type of an intentional cross.
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Marks a Market On Close trade.
     *
     * @return the value, or null when the protocol declares none for {@link #mocRaw()}
     */
    public Moc moc() {
        return Moc.get(mocRaw());
    }

    /**
     * Marks a Market On Close trade.
     *
     * @return the value as it was sent
     */
    public char mocRaw() {
        return (char) (buffer.getByte(offset + MOC_OFFSET) & 0xFF);
    }

    /**
     * An indicator for bypass crosses, which can be printed outside of the Protected NBBO and are not subject to cross interference.
     *
     * @return the value, or null when the protocol declares none for {@link #bypassRaw()}
     */
    public Bypass bypass() {
        return Bypass.get(bypassRaw());
    }

    /**
     * An indicator for bypass crosses, which can be printed outside of the Protected NBBO and are not subject to cross interference.
     *
     * @return the value as it was sent
     */
    public char bypassRaw() {
        return (char) (buffer.getByte(offset + BYPASS_OFFSET) & 0xFF);
    }

    /**
     * An indicator as to whether the trade occurred at the opening or was the first board lot trade of the day.
     *
     * @return the value, or null when the protocol declares none for {@link #openingTradeRaw()}
     */
    public OpeningTrade openingTrade() {
        return OpeningTrade.get(openingTradeRaw());
    }

    /**
     * An indicator as to whether the trade occurred at the opening or was the first board lot trade of the day.
     *
     * @return the value as it was sent
     */
    public char openingTradeRaw() {
        return (char) (buffer.getByte(offset + OPENING_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Settlement terms associated with the order.
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTermsRaw()}
     */
    public SettlementTerms settlementTerms() {
        return SettlementTerms.get(settlementTermsRaw());
    }

    /**
     * Settlement terms associated with the order.
     *
     * @return the value as it was sent
     */
    public char settlementTermsRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TERMS_OFFSET) & 0xFF);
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

    /**
     * Indicates a dark Contra Midpoint Only Plus to Contra Midpoint Only Plus execution.
     *
     * @return the value, or null when the protocol declares none for {@link #isMidOnlyRaw()}
     */
    public IsMidOnly isMidOnly() {
        return IsMidOnly.get(isMidOnlyRaw());
    }

    /**
     * Indicates a dark Contra Midpoint Only Plus to Contra Midpoint Only Plus execution.
     *
     * @return the value as it was sent
     */
    public char isMidOnlyRaw() {
        return (char) (buffer.getByte(offset + IS_MID_ONLY_OFFSET) & 0xFF);
    }

    /**
     * Indicates the passive side of the trade is dark.
     *
     * @return the value, or null when the protocol declares none for {@link #isDarkRaw()}
     */
    public IsDark isDark() {
        return IsDark.get(isDarkRaw());
    }

    /**
     * Indicates the passive side of the trade is dark.
     *
     * @return the value as it was sent
     */
    public char isDarkRaw() {
        return (char) (buffer.getByte(offset + IS_DARK_OFFSET) & 0xFF);
    }

    /**
     * Indicates a firm-up conditional to firm-up conditional execution.
     *
     * @return the value, or null when the protocol declares none for {@link #isConditionalRaw()}
     */
    public IsConditional isConditional() {
        return IsConditional.get(isConditionalRaw());
    }

    /**
     * Indicates a firm-up conditional to firm-up conditional execution.
     *
     * @return the value as it was sent
     */
    public char isConditionalRaw() {
        return (char) (buffer.getByte(offset + IS_CONDITIONAL_OFFSET) & 0xFF);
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
        builder.append(", lastSale=");
        Codec.appendText(builder, buffer, offset + LAST_SALE_OFFSET, 11);
        builder.append(", tradeId=");
        Codec.appendText(builder, buffer, offset + TRADE_ID_OFFSET, 9);
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        Moc moc = moc();
        if (moc == null) {
            builder.append(", moc=").append(mocRaw());
        }
        else {
            builder.append(", moc=").append(moc.name());
        }
        Bypass bypass = bypass();
        if (bypass == null) {
            builder.append(", bypass=").append(bypassRaw());
        }
        else {
            builder.append(", bypass=").append(bypass.name());
        }
        OpeningTrade openingTrade = openingTrade();
        if (openingTrade == null) {
            builder.append(", openingTrade=").append(openingTradeRaw());
        }
        else {
            builder.append(", openingTrade=").append(openingTrade.name());
        }
        SettlementTerms settlementTerms = settlementTerms();
        if (settlementTerms == null) {
            builder.append(", settlementTerms=").append(settlementTermsRaw());
        }
        else {
            builder.append(", settlementTerms=").append(settlementTerms.name());
        }
        builder.append(", originalTradeId=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_TRADE_ID_OFFSET, 9);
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
        IsMidOnly isMidOnly = isMidOnly();
        if (isMidOnly == null) {
            builder.append(", isMidOnly=").append(isMidOnlyRaw());
        }
        else {
            builder.append(", isMidOnly=").append(isMidOnly.name());
        }
        IsDark isDark = isDark();
        if (isDark == null) {
            builder.append(", isDark=").append(isDarkRaw());
        }
        else {
            builder.append(", isDark=").append(isDark.name());
        }
        IsConditional isConditional = isConditional();
        if (isConditional == null) {
            builder.append(", isConditional=").append(isConditionalRaw());
        }
        else {
            builder.append(", isConditional=").append(isConditional.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
