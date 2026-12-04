package omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.messages.application;

import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.Codec;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.Message;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.TextView;

/**
 * Represents the TradeCancelledMessage message from the QuantumFeedLevel1Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancelled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #buyBrokerNumber()} starts, from the message's start.
     */
    public static final int BUY_BROKER_NUMBER_OFFSET = 24;

    /**
     * Where {@link #sellBrokerNumber()} starts, from the message's start.
     */
    public static final int SELL_BROKER_NUMBER_OFFSET = 26;

    /**
     * Where {@link #tradeTimeStamp()} starts, from the message's start.
     */
    public static final int TRADE_TIME_STAMP_OFFSET = 28;

    /**
     * Where {@link #lastSale()} starts, from the message's start.
     */
    public static final int LAST_SALE_OFFSET = 32;

    /**
     * The decimal places of {@link #lastSale()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_SALE_DECIMALS = 6;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 40;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 44;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelledMessage() {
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
     * The Quantity Of Shares For An Order Or Trade
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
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
     * An Exchange Assigned Public Number Uniquely Identifying A Partici Pating Organization Associated With A Buy Order
     *
     * @return the value
     */
    public int buyBrokerNumber() {
        return Codec.getShortLE(buffer, offset + BUY_BROKER_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * An Exchange Assigned Number Uniquely Identifying A Participating Organ Ization Associated With A Sell Order
     *
     * @return the value
     */
    public int sellBrokerNumber() {
        return Codec.getShortLE(buffer, offset + SELL_BROKER_NUMBER_OFFSET) & 0xFFFF;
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
     * Last Sale Price Of A Stock
     *
     * @return the raw integer, the value times ten to the power of LAST_SALE_DECIMALS
     */
    public long lastSale() {
        return Codec.getLongLE(buffer, offset + LAST_SALE_OFFSET);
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
        builder.append(", volume=").append(volume());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", buyBrokerNumber=").append(buyBrokerNumber());
        builder.append(", sellBrokerNumber=").append(sellBrokerNumber());
        builder.append(", tradeTimeStamp=").append(tradeTimeStamp());
        builder.append(", lastSale=").append(Long.toUnsignedString(lastSale()));
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
