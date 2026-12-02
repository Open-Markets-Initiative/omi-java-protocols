package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Message;

/**
 * Represents the UnderlyingPriceMessage message from the MarketData protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #underlyingOrderBookId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 8;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 12;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 16;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 20;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 24;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 28;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 32;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 36;

    /**
     * Where {@link #bestBidVolume()} starts, from the message's start.
     */
    public static final int BEST_BID_VOLUME_OFFSET = 44;

    /**
     * Where {@link #bestAskVolume()} starts, from the message's start.
     */
    public static final int BEST_ASK_VOLUME_OFFSET = 52;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingPriceMessage() {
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
     * Order book ID of underlying instrument. NOTE: Only applicable for underlying instruments.
     *
     * @return the value
     */
    public long underlyingOrderBookId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid Price
     *
     * @return the value
     */
    public long bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask Price
     *
     * @return the value
     */
    public long askPrice() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Closing Price
     *
     * @return the value
     */
    public long closingPrice() {
        return Codec.getIntBE(buffer, offset + CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Opening Price
     *
     * @return the value
     */
    public long openingPrice() {
        return Codec.getIntBE(buffer, offset + OPENING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * High Price
     *
     * @return the value
     */
    public long highPrice() {
        return Codec.getIntBE(buffer, offset + HIGH_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Low Price
     *
     * @return the value
     */
    public long lowPrice() {
        return Codec.getIntBE(buffer, offset + LOW_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Price
     *
     * @return the value
     */
    public long lastPrice() {
        return Codec.getIntBE(buffer, offset + LAST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of traded contracts
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long turnover() {
        return Codec.getLongBE(buffer, offset + TURNOVER_OFFSET);
    }

    /**
     * Total volume of orders in the market on best bid
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestBidVolume() {
        return Codec.getLongBE(buffer, offset + BEST_BID_VOLUME_OFFSET);
    }

    /**
     * Total volume of orders in the market on ask bid
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestAskVolume() {
        return Codec.getLongBE(buffer, offset + BEST_ASK_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", underlyingOrderBookId=").append(underlyingOrderBookId());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", turnover=").append(Long.toUnsignedString(turnover()));
        builder.append(", bestBidVolume=").append(Long.toUnsignedString(bestBidVolume()));
        builder.append(", bestAskVolume=").append(Long.toUnsignedString(bestAskVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
