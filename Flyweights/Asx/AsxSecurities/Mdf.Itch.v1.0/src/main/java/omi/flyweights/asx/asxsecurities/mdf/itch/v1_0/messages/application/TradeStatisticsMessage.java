package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.TrendIndicator;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;

/**
 * Represents the TradeStatisticsMessage message from the Mdf protocol.
 *
 * <p>
 * Publishes Trade Statistics per Orderbook ID for the current Trading Day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #openPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_PRICE_DECIMALS = 4;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lastAuctionPrice()} starts, from the message's start.
     */
    public static final int LAST_AUCTION_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #lastAuctionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_AUCTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lastQuantity()} starts, from the message's start.
     */
    public static final int LAST_QUANTITY_OFFSET = 48;

    /**
     * Where {@link #turnoverQuantity()} starts, from the message's start.
     */
    public static final int TURNOVER_QUANTITY_OFFSET = 56;

    /**
     * Where {@link #reportedTradesTurnoverQuantity()} starts, from the message's start.
     */
    public static final int REPORTED_TRADES_TURNOVER_QUANTITY_OFFSET = 64;

    /**
     * Where {@link #turnoverValue()} starts, from the message's start.
     */
    public static final int TURNOVER_VALUE_OFFSET = 72;

    /**
     * Where {@link #numberOfTrades()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADES_OFFSET = 80;

    /**
     * Where {@link #trendIndicator()} starts, from the message's start.
     */
    public static final int TREND_INDICATOR_OFFSET = 88;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeStatisticsMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Open price of the Order Book.
     *
     * @return the raw integer, the value times ten to the power of OPEN_PRICE_DECIMALS
     */
    public long openPrice() {
        return Codec.getLongBE(buffer, offset + OPEN_PRICE_OFFSET);
    }

    /**
     * Highest price of the Order Book during the current day.
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public long highPrice() {
        return Codec.getLongBE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Lowest price of the Order Book during the current day.
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public long lowPrice() {
        return Codec.getLongBE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * Last Traded price
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Last Auction price
     *
     * @return the raw integer, the value times ten to the power of LAST_AUCTION_PRICE_DECIMALS
     */
    public long lastAuctionPrice() {
        return Codec.getLongBE(buffer, offset + LAST_AUCTION_PRICE_OFFSET);
    }

    /**
     * Quantity of last trade
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastQuantity() {
        return Codec.getLongBE(buffer, offset + LAST_QUANTITY_OFFSET);
    }

    /**
     * Calculated as sum of Traded Quantity. Includes Reported Trades Quantity.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long turnoverQuantity() {
        return Codec.getLongBE(buffer, offset + TURNOVER_QUANTITY_OFFSET);
    }

    /**
     * Calculated as sum of Reported Trades Quantity.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long reportedTradesTurnoverQuantity() {
        return Codec.getLongBE(buffer, offset + REPORTED_TRADES_TURNOVER_QUANTITY_OFFSET);
    }

    /**
     * Calculated as sum of Traded Price * Traded Quantity.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long turnoverValue() {
        return Codec.getLongBE(buffer, offset + TURNOVER_VALUE_OFFSET);
    }

    /**
     * The total number of trades.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long numberOfTrades() {
        return Codec.getLongBE(buffer, offset + NUMBER_OF_TRADES_OFFSET);
    }

    /**
     * Trend indicator
     *
     * @return the value, or null when the protocol declares none for {@link #trendIndicatorRaw()}
     */
    public TrendIndicator trendIndicator() {
        return TrendIndicator.get(trendIndicatorRaw());
    }

    /**
     * Trend indicator
     *
     * @return the value as it was sent
     */
    public char trendIndicatorRaw() {
        return (char) (buffer.getByte(offset + TREND_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", openPrice=").append(openPrice());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", lastAuctionPrice=").append(lastAuctionPrice());
        builder.append(", lastQuantity=").append(Long.toUnsignedString(lastQuantity()));
        builder.append(", turnoverQuantity=").append(Long.toUnsignedString(turnoverQuantity()));
        builder.append(", reportedTradesTurnoverQuantity=").append(Long.toUnsignedString(reportedTradesTurnoverQuantity()));
        builder.append(", turnoverValue=").append(Long.toUnsignedString(turnoverValue()));
        builder.append(", numberOfTrades=").append(Long.toUnsignedString(numberOfTrades()));
        TrendIndicator trendIndicator = trendIndicator();
        if (trendIndicator == null) {
            builder.append(", trendIndicator=").append(trendIndicatorRaw());
        }
        else {
            builder.append(", trendIndicator=").append(trendIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
