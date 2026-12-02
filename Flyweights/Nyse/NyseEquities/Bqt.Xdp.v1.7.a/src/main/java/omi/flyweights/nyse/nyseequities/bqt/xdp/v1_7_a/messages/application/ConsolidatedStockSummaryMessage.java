package omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.messages.application;

import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.MarketIdOfHighPrice;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.MarketIdOfLowPrice;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.MarketIdOfOpenPrice;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums.MarketIdOfTheClose;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.types.Codec;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.types.Flyweight;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.types.Message;

/**
 * Represents the ConsolidatedStockSummaryMessage message from the Bqt protocol.
 *
 * <p>
 * The stock summary message is sent every 1 minute regardless of whether there is a change to a particular value or not. In the event that there is no volume on the stock, the stock summary message will not be disseminated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedStockSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Stock Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 8;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 12;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 16;

    /**
     * Where {@link #open()} starts, from the message's start.
     */
    public static final int OPEN_OFFSET = 20;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 24;

    /**
     * Where {@link #marketIdOfHighPrice()} starts, from the message's start.
     */
    public static final int MARKET_ID_OF_HIGH_PRICE_OFFSET = 28;

    /**
     * Where {@link #marketIdOfLowPrice()} starts, from the message's start.
     */
    public static final int MARKET_ID_OF_LOW_PRICE_OFFSET = 30;

    /**
     * Where {@link #marketIdOfOpenPrice()} starts, from the message's start.
     */
    public static final int MARKET_ID_OF_OPEN_PRICE_OFFSET = 32;

    /**
     * Where {@link #numClosePrices()} starts, from the message's start.
     */
    public static final int NUM_CLOSE_PRICES_OFFSET = 34;

    /**
     * Where {@link #marketIdOfTheClose()} starts, from the message's start.
     */
    public static final int MARKET_ID_OF_THE_CLOSE_OFFSET = 35;

    /**
     * Where {@link #close()} starts, from the message's start.
     */
    public static final int CLOSE_OFFSET = 37;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedStockSummaryMessage() {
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
     * The time when this msg was generated in the order book, in seconds since Jan 1, 1970 00:00:00 UTC.
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The nanosecond offset from the SourceTime
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The High price of the stock for the day. Use the Price scale from the symbol mapping index.
     *
     * @return the value
     */
    public long highPrice() {
        return Codec.getIntLE(buffer, offset + HIGH_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Low price of the stock for the day. Use the Price scale from the symbol mapping index.
     *
     * @return the value
     */
    public long lowPrice() {
        return Codec.getIntLE(buffer, offset + LOW_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Opening price of the stock for the day. Use the Price scale from the symbol mapping index.
     *
     * @return the value
     */
    public long open() {
        return Codec.getIntLE(buffer, offset + OPEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The cumulative volume for the stock throughout the day.
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getIntLE(buffer, offset + TOTAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdOfHighPriceRaw()}
     */
    public MarketIdOfHighPrice marketIdOfHighPrice() {
        return MarketIdOfHighPrice.get(marketIdOfHighPriceRaw());
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value as it was sent
     */
    public int marketIdOfHighPriceRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OF_HIGH_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdOfLowPriceRaw()}
     */
    public MarketIdOfLowPrice marketIdOfLowPrice() {
        return MarketIdOfLowPrice.get(marketIdOfLowPriceRaw());
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value as it was sent
     */
    public int marketIdOfLowPriceRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OF_LOW_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdOfOpenPriceRaw()}
     */
    public MarketIdOfOpenPrice marketIdOfOpenPrice() {
        return MarketIdOfOpenPrice.get(marketIdOfOpenPriceRaw());
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value as it was sent
     */
    public int marketIdOfOpenPriceRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OF_OPEN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The number of Market ID/Closing Price pairs. Values can be 0-3
     *
     * @return the value
     */
    public short numClosePrices() {
        return (short) (buffer.getByte(offset + NUM_CLOSE_PRICES_OFFSET) & 0xFF);
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdOfTheCloseRaw()}
     */
    public MarketIdOfTheClose marketIdOfTheClose() {
        return MarketIdOfTheClose.get(marketIdOfTheCloseRaw());
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value as it was sent
     */
    public int marketIdOfTheCloseRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OF_THE_CLOSE_OFFSET) & 0xFFFF;
    }

    /**
     * The Closing price of the stock for the day.
     *
     * @return the value
     */
    public long close() {
        return Codec.getIntLE(buffer, offset + CLOSE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", open=").append(open());
        builder.append(", totalVolume=").append(totalVolume());
        MarketIdOfHighPrice marketIdOfHighPrice = marketIdOfHighPrice();
        if (marketIdOfHighPrice == null) {
            builder.append(", marketIdOfHighPrice=").append(marketIdOfHighPriceRaw());
        }
        else {
            builder.append(", marketIdOfHighPrice=").append(marketIdOfHighPrice.name());
        }
        MarketIdOfLowPrice marketIdOfLowPrice = marketIdOfLowPrice();
        if (marketIdOfLowPrice == null) {
            builder.append(", marketIdOfLowPrice=").append(marketIdOfLowPriceRaw());
        }
        else {
            builder.append(", marketIdOfLowPrice=").append(marketIdOfLowPrice.name());
        }
        MarketIdOfOpenPrice marketIdOfOpenPrice = marketIdOfOpenPrice();
        if (marketIdOfOpenPrice == null) {
            builder.append(", marketIdOfOpenPrice=").append(marketIdOfOpenPriceRaw());
        }
        else {
            builder.append(", marketIdOfOpenPrice=").append(marketIdOfOpenPrice.name());
        }
        builder.append(", numClosePrices=").append(numClosePrices());
        MarketIdOfTheClose marketIdOfTheClose = marketIdOfTheClose();
        if (marketIdOfTheClose == null) {
            builder.append(", marketIdOfTheClose=").append(marketIdOfTheCloseRaw());
        }
        else {
            builder.append(", marketIdOfTheClose=").append(marketIdOfTheClose.name());
        }
        builder.append(", close=").append(close());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
