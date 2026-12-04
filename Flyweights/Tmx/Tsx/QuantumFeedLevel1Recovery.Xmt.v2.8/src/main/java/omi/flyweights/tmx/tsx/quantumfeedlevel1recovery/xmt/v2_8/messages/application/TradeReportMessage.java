package omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.messages.application;

import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.Bypass;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.CrossType;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.IsConditional;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.IsDark;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.IsMidOnly;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.ListingMarket;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.OpeningTrade;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.ProductType;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums.SettlementTerms;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.Codec;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.Flyweight;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.Message;
import omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.types.TextView;

/**
 * Represents the TradeReportMessage message from the QuantumFeedLevel1Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 20;

    /**
     * Where {@link #buyBrokerNumber()} starts, from the message's start.
     */
    public static final int BUY_BROKER_NUMBER_OFFSET = 24;

    /**
     * Where {@link #sellBrokerNumber()} starts, from the message's start.
     */
    public static final int SELL_BROKER_NUMBER_OFFSET = 26;

    /**
     * Where {@link #bypass()} starts, from the message's start.
     */
    public static final int BYPASS_OFFSET = 28;

    /**
     * Where {@link #tradeTimeStamp()} starts, from the message's start.
     */
    public static final int TRADE_TIME_STAMP_OFFSET = 29;

    /**
     * Where {@link #settlementTerms()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TERMS_OFFSET = 33;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 34;

    /**
     * Where {@link #lastSalePrice()} starts, from the message's start.
     */
    public static final int LAST_SALE_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #lastSalePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_SALE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #openingTrade()} starts, from the message's start.
     */
    public static final int OPENING_TRADE_OFFSET = 43;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 44;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 45;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 46;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 50;

    /**
     * Where {@link #isMidOnly()} starts, from the message's start.
     */
    public static final int IS_MID_ONLY_OFFSET = 54;

    /**
     * Where {@link #isDark()} starts, from the message's start.
     */
    public static final int IS_DARK_OFFSET = 55;

    /**
     * Where {@link #isConditional()} starts, from the message's start.
     */
    public static final int IS_CONDITIONAL_OFFSET = 56;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 57;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportMessage() {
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
     * A Unique Alphanumeric Identifier For A Security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The Price In A Valid Currency
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The Quantity Of Shares For An Order Or Trade
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Partici Pating Organization Associated With A Buy Order
     *
     * @return the value
     */
    public int buyBrokerNumber() {
        return Codec.getShortLE(buffer, offset + BUY_BROKER_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * An Exchange Assigned Number Uniquely Identifying A Partici Pating Organization Associated With A Sell Order
     *
     * @return the value
     */
    public int sellBrokerNumber() {
        return Codec.getShortLE(buffer, offset + SELL_BROKER_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * An Indicator For Bypass Crosses Which Can Be Printed Outside Of The Protected Nbbo And Are Not Subject To Cross Interference
     *
     * @return the value, or null when the protocol declares none for {@link #bypassRaw()}
     */
    public Bypass bypass() {
        return Bypass.get(bypassRaw());
    }

    /**
     * An Indicator For Bypass Crosses Which Can Be Printed Outside Of The Protected Nbbo And Are Not Subject To Cross Interference
     *
     * @return the value as it was sent
     */
    public char bypassRaw() {
        return (char) (buffer.getByte(offset + BYPASS_OFFSET) & 0xFF);
    }

    /**
     * The Time At Which The Trade Occurred Manually Set When A Trade Is Added
     *
     * @return the value
     */
    public long tradeTimeStamp() {
        return Codec.getIntLE(buffer, offset + TRADE_TIME_STAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Settlement Terms Associated With The Order
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTermsRaw()}
     */
    public SettlementTerms settlementTerms() {
        return SettlementTerms.get(settlementTermsRaw());
    }

    /**
     * Settlement Terms Associated With The Order
     *
     * @return the value as it was sent
     */
    public char settlementTermsRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TERMS_OFFSET) & 0xFF);
    }

    /**
     * Type Of Crosses Originating From A Participating Organization Between Managed Accounts That Have The Same Manager
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Type Of Crosses Originating From A Participating Organization Between Managed Accounts That Have The Same Manager
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Last Sale Price Of A Stock
     *
     * @return the raw integer, the value times ten to the power of LAST_SALE_PRICE_DECIMALS
     */
    public long lastSalePrice() {
        return Codec.getLongLE(buffer, offset + LAST_SALE_PRICE_OFFSET);
    }

    /**
     * Indicates Whether The Trade Occurred At The Opening Or Was The First Board Lot Trade Of The Day
     *
     * @return the value, or null when the protocol declares none for {@link #openingTradeRaw()}
     */
    public OpeningTrade openingTrade() {
        return OpeningTrade.get(openingTradeRaw());
    }

    /**
     * Indicates Whether The Trade Occurred At The Opening Or Was The First Board Lot Trade Of The Day
     *
     * @return the value as it was sent
     */
    public char openingTradeRaw() {
        return (char) (buffer.getByte(offset + OPENING_TRADE_OFFSET) & 0xFF);
    }

    /**
     * The Market On Which A Security Is Listed
     *
     * @return the value, or null when the protocol declares none for {@link #listingMarketRaw()}
     */
    public ListingMarket listingMarket() {
        return ListingMarket.get(listingMarketRaw());
    }

    /**
     * The Market On Which A Security Is Listed
     *
     * @return the value as it was sent
     */
    public char listingMarketRaw() {
        return (char) (buffer.getByte(offset + LISTING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * The Product Type For A Symbol
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * The Product Type For A Symbol
     *
     * @return the value as it was sent
     */
    public char productTypeRaw() {
        return (char) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * A Unique Identifier Per Stock Assigned To Each Trade
     *
     * @return the value
     */
    public long tradeNumber() {
        return Codec.getIntLE(buffer, offset + TRADE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Effective Date Of The Trade Will Only Be Filled When The Effective Date Is Different From The Current Date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates A Dark Contra Midpoint Only Plus To Contra Midpoint Only Plus Execution
     *
     * @return the value, or null when the protocol declares none for {@link #isMidOnlyRaw()}
     */
    public IsMidOnly isMidOnly() {
        return IsMidOnly.get(isMidOnlyRaw());
    }

    /**
     * Indicates A Dark Contra Midpoint Only Plus To Contra Midpoint Only Plus Execution
     *
     * @return the value as it was sent
     */
    public char isMidOnlyRaw() {
        return (char) (buffer.getByte(offset + IS_MID_ONLY_OFFSET) & 0xFF);
    }

    /**
     * Indicates The Passive Side Of The Trade Is Dark
     *
     * @return the value, or null when the protocol declares none for {@link #isDarkRaw()}
     */
    public IsDark isDark() {
        return IsDark.get(isDarkRaw());
    }

    /**
     * Indicates The Passive Side Of The Trade Is Dark
     *
     * @return the value as it was sent
     */
    public char isDarkRaw() {
        return (char) (buffer.getByte(offset + IS_DARK_OFFSET) & 0xFF);
    }

    /**
     * Indicates A Firm Up Conditional To Firm Up Conditional Execution
     *
     * @return the value, or null when the protocol declares none for {@link #isConditionalRaw()}
     */
    public IsConditional isConditional() {
        return IsConditional.get(isConditionalRaw());
    }

    /**
     * Indicates A Firm Up Conditional To Firm Up Conditional Execution
     *
     * @return the value as it was sent
     */
    public char isConditionalRaw() {
        return (char) (buffer.getByte(offset + IS_CONDITIONAL_OFFSET) & 0xFF);
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", volume=").append(volume());
        builder.append(", buyBrokerNumber=").append(buyBrokerNumber());
        builder.append(", sellBrokerNumber=").append(sellBrokerNumber());
        Bypass bypass = bypass();
        if (bypass == null) {
            builder.append(", bypass=").append(bypassRaw());
        }
        else {
            builder.append(", bypass=").append(bypass.name());
        }
        builder.append(", tradeTimeStamp=").append(tradeTimeStamp());
        SettlementTerms settlementTerms = settlementTerms();
        if (settlementTerms == null) {
            builder.append(", settlementTerms=").append(settlementTermsRaw());
        }
        else {
            builder.append(", settlementTerms=").append(settlementTerms.name());
        }
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", lastSalePrice=").append(Long.toUnsignedString(lastSalePrice()));
        OpeningTrade openingTrade = openingTrade();
        if (openingTrade == null) {
            builder.append(", openingTrade=").append(openingTradeRaw());
        }
        else {
            builder.append(", openingTrade=").append(openingTrade.name());
        }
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
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", tradeDate=").append(tradeDate());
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
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
