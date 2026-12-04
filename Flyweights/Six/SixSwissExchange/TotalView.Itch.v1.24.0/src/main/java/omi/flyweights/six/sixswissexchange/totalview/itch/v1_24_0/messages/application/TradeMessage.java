package omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.messages.application;

import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums.BookType;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums.TradingSessionId;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Codec;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Flyweight;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Message;

/**
 * Represents the TradeMessage message from the TotalView protocol.
 *
 * <p>
 * Informs about a trade without pre-trade transparency
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #executionTime()} starts, from the message's start.
     */
    public static final int EXECUTION_TIME_OFFSET = 4;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 12;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 16;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 20;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 24;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 32;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * In case of delayed trade publication the nanoseconds since epoch (UTC); 0 in case of immediate trade publication
     *
     * @return nanoseconds since the Unix epoch
     */
    public long executionTime() {
        return Codec.getLongBE(buffer, offset + EXECUTION_TIME_OFFSET);
    }

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of units executed
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price at which the execution occurred
     *
     * @return the value
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The day unique match identifier
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Book Type
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Book Type
     *
     * @return the value as it was sent
     */
    public char bookTypeRaw() {
        return (char) (buffer.getByte(offset + BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trading Session Id
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Trading Session Id
     *
     * @return the value as it was sent
     */
    public char tradingSessionIdRaw() {
        return (char) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", executionTime=").append(executionTime());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", executionPrice=").append(executionPrice());
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
