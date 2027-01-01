package omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.messages.application;

import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.enums.Bypass;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.enums.CrossType;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Codec;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Flyweight;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.Message;
import omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.types.TextView;

/**
 * Represents the TradeReportMessage message from the QuantumFeedLevel2 protocol.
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
    public static final int BYTE_LENGTH = 67;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 9;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 21;

    /**
     * Where {@link #buyBrokerNumber()} starts, from the message's start.
     */
    public static final int BUY_BROKER_NUMBER_OFFSET = 25;

    /**
     * Where {@link #buyOrderId()} starts, from the message's start.
     */
    public static final int BUY_ORDER_ID_OFFSET = 27;

    /**
     * Where {@link #buyDisplayVolume()} starts, from the message's start.
     */
    public static final int BUY_DISPLAY_VOLUME_OFFSET = 35;

    /**
     * Where {@link #sellBrokerNumber()} starts, from the message's start.
     */
    public static final int SELL_BROKER_NUMBER_OFFSET = 39;

    /**
     * Where {@link #sellOrderId()} starts, from the message's start.
     */
    public static final int SELL_ORDER_ID_OFFSET = 41;

    /**
     * Where {@link #sellDisplayVolume()} starts, from the message's start.
     */
    public static final int SELL_DISPLAY_VOLUME_OFFSET = 49;

    /**
     * Where {@link #bypass()} starts, from the message's start.
     */
    public static final int BYPASS_OFFSET = 53;

    /**
     * Where {@link #tradeTimeStamp()} starts, from the message's start.
     */
    public static final int TRADE_TIME_STAMP_OFFSET = 54;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 58;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 59;

    private final TextView symbolView = new TextView(9, (byte) ' ', false, true);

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
     * A Unique Identifier Per Stock Assigned To Each Trade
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
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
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
        builder.append(", tradingSystemTimeStamp=").append(Long.toUnsignedString(tradingSystemTimeStamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
