package omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application;

import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.Bypass;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.CrossType;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.IsConditional;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.IsDark;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.IsMidOnly;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.ListingMarket;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.ProductType;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Codec;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Flyweight;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.TextView;

/**
 * Represents the TradeReportMessage message from the QuantumFeedLevel2Recovery protocol.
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
    public static final int BYTE_LENGTH = 79;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 24;

    /**
     * Where {@link #buyBrokerNumber()} starts, from the message's start.
     */
    public static final int BUY_BROKER_NUMBER_OFFSET = 28;

    /**
     * Where {@link #buyOrderId()} starts, from the message's start.
     */
    public static final int BUY_ORDER_ID_OFFSET = 30;

    /**
     * Where {@link #buyDisplayVolume()} starts, from the message's start.
     */
    public static final int BUY_DISPLAY_VOLUME_OFFSET = 38;

    /**
     * Where {@link #sellBrokerNumber()} starts, from the message's start.
     */
    public static final int SELL_BROKER_NUMBER_OFFSET = 42;

    /**
     * Where {@link #sellOrderId()} starts, from the message's start.
     */
    public static final int SELL_ORDER_ID_OFFSET = 44;

    /**
     * Where {@link #sellDisplayVolume()} starts, from the message's start.
     */
    public static final int SELL_DISPLAY_VOLUME_OFFSET = 52;

    /**
     * Where {@link #bypass()} starts, from the message's start.
     */
    public static final int BYPASS_OFFSET = 56;

    /**
     * Where {@link #tradeTimeStamp()} starts, from the message's start.
     */
    public static final int TRADE_TIME_STAMP_OFFSET = 57;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 61;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 62;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 70;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 71;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 72;

    /**
     * Where {@link #isMidOnly()} starts, from the message's start.
     */
    public static final int IS_MID_ONLY_OFFSET = 76;

    /**
     * Where {@link #isDark()} starts, from the message's start.
     */
    public static final int IS_DARK_OFFSET = 77;

    /**
     * Where {@link #isConditional()} starts, from the message's start.
     */
    public static final int IS_CONDITIONAL_OFFSET = 78;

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
     * Unique Identifier Assigned To Each Trade On A Per Stock Basis
     *
     * @return the value
     */
    public long tradeNumber() {
        return Codec.getIntLE(buffer, offset + TRADE_NUMBER_OFFSET) & 0xFFFFFFFFL;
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
     * The Quantity Of Shares For An Order Or Fill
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
     * Public Numeric Identifier Assigned To The Buy Order By The Trading System
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long buyOrderId() {
        return Codec.getLongLE(buffer, offset + BUY_ORDER_ID_OFFSET);
    }

    /**
     * Public Remaining Display Volume For The Buy Order
     *
     * @return the value
     */
    public long buyDisplayVolume() {
        return Codec.getIntLE(buffer, offset + BUY_DISPLAY_VOLUME_OFFSET) & 0xFFFFFFFFL;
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
     * Public Numeric Identifier Assigned To A Sell Order By The Trading System
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sellOrderId() {
        return Codec.getLongLE(buffer, offset + SELL_ORDER_ID_OFFSET);
    }

    /**
     * Public Remaining Volume For The Sell Order
     *
     * @return the value
     */
    public long sellDisplayVolume() {
        return Codec.getIntLE(buffer, offset + SELL_DISPLAY_VOLUME_OFFSET) & 0xFFFFFFFFL;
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
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", volume=").append(volume());
        builder.append(", buyBrokerNumber=").append(buyBrokerNumber());
        builder.append(", buyOrderId=").append(Long.toUnsignedString(buyOrderId()));
        builder.append(", buyDisplayVolume=").append(buyDisplayVolume());
        builder.append(", sellBrokerNumber=").append(sellBrokerNumber());
        builder.append(", sellOrderId=").append(Long.toUnsignedString(sellOrderId()));
        builder.append(", sellDisplayVolume=").append(sellDisplayVolume());
        Bypass bypass = bypass();
        if (bypass == null) {
            builder.append(", bypass=").append(bypassRaw());
        }
        else {
            builder.append(", bypass=").append(bypass.name());
        }
        builder.append(", tradeTimeStamp=").append(tradeTimeStamp());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
