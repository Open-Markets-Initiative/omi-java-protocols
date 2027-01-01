package omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_22.messages.application;

import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_22.enums.LastTradeCondition;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_22.enums.TradingStatus;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_22.types.Codec;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_22.types.Flyweight;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_22.types.Message;
import omi.flyweights.cboe.cfefutures.multicasttop.pitch.v1_2_22.types.TextView;

/**
 * Represents the MarketSnapshotShortMessage message from the MulticastTop protocol.
 *
 * <p>
 * A Market Snapshot message provides a snapshot of the price and size for the bid and ask, last trade price, total number of contracts traded, and the current trading status of a single symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketSnapshotShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Snapshot Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #unitTimestamp()} starts, from the message's start.
     */
    public static final int UNIT_TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 14;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidQuantityShort()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_SHORT_OFFSET = 16;

    /**
     * Where {@link #askPriceShort()} starts, from the message's start.
     */
    public static final int ASK_PRICE_SHORT_OFFSET = 18;

    /**
     * The decimal places of {@link #askPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askQuantityShort()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_SHORT_OFFSET = 20;

    /**
     * Where {@link #lastTradePriceShort()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_SHORT_OFFSET = 22;

    /**
     * The decimal places of {@link #lastTradePriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #lastTradeSizeShort()} starts, from the message's start.
     */
    public static final int LAST_TRADE_SIZE_SHORT_OFFSET = 24;

    /**
     * Where {@link #lastTradeCondition()} starts, from the message's start.
     */
    public static final int LAST_TRADE_CONDITION_OFFSET = 26;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 27;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 31;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 32;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView reservedView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketSnapshotShortMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Six character, base 62 symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Six character, base 62 symbol.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Unit timestamp expressed as number of whole seconds since the Epoch (Midnight, January 1, 1970 UTC).
     *
     * @return the value
     */
    public long unitTimestamp() {
        return Codec.getIntLE(buffer, offset + UNIT_TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public short bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET);
    }

    /**
     * Number of contracts on the bid side of the inside book (a zero value denotes the Bid Price is invalid).
     *
     * @return the value
     */
    public int bidQuantityShort() {
        return Codec.getShortLE(buffer, offset + BID_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Ask price (may be a zero or negative price for some instruments).
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS
     */
    public short askPriceShort() {
        return Codec.getShortLE(buffer, offset + ASK_PRICE_SHORT_OFFSET);
    }

    /**
     * Number of contracts on the ask side of the inside book (a zero value denotes the Ask Price is invalid).
     *
     * @return the value
     */
    public int askQuantityShort() {
        return Codec.getShortLE(buffer, offset + ASK_QUANTITY_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Price of last execution (this can be zero or negative for some instruments).
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_PRICE_SHORT_DECIMALS
     */
    public short lastTradePriceShort() {
        return Codec.getShortLE(buffer, offset + LAST_TRADE_PRICE_SHORT_OFFSET);
    }

    /**
     * Number of contracts traded on the last trade (if this value is 0 the Last Trade Price is invalid).
     *
     * @return the value
     */
    public int lastTradeSizeShort() {
        return Codec.getShortLE(buffer, offset + LAST_TRADE_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Last Trade Condition Values
     *
     * @return the value, or null when the protocol declares none for {@link #lastTradeConditionRaw()}
     */
    public LastTradeCondition lastTradeCondition() {
        return LastTradeCondition.get(lastTradeConditionRaw());
    }

    /**
     * Last Trade Condition Values
     *
     * @return the value as it was sent
     */
    public char lastTradeConditionRaw() {
        return (char) (buffer.getByte(offset + LAST_TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Total number of contracts traded on the current business day.
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getIntLE(buffer, offset + TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading Status Values
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Trading Status Values
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reserved for use in other markets.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * Reserved for use in other markets.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return Codec.getUnsigned3BE(buffer, offset + RESERVED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", unitTimestamp=").append(unitTimestamp());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidQuantityShort=").append(bidQuantityShort());
        builder.append(", askPriceShort=").append(askPriceShort());
        builder.append(", askQuantityShort=").append(askQuantityShort());
        builder.append(", lastTradePriceShort=").append(lastTradePriceShort());
        builder.append(", lastTradeSizeShort=").append(lastTradeSizeShort());
        LastTradeCondition lastTradeCondition = lastTradeCondition();
        if (lastTradeCondition == null) {
            builder.append(", lastTradeCondition=").append(lastTradeConditionRaw());
        }
        else {
            builder.append(", lastTradeCondition=").append(lastTradeCondition.name());
        }
        builder.append(", totalVolume=").append(totalVolume());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
