package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application;

import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums.BookCondition;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums.TradingState;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Codec;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Flyweight;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Message;

/**
 * Represents the OrderbookTradingActionMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent as a result of an Orderbook state or condition change
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookTradingActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Trading Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #tradingState()} starts, from the message's start.
     */
    public static final int TRADING_STATE_OFFSET = 8;

    /**
     * Where {@link #bookCondition()} starts, from the message's start.
     */
    public static final int BOOK_CONDITION_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookTradingActionMessage() {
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
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current trading state for Orderbook
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStateRaw()}
     */
    public TradingState tradingState() {
        return TradingState.get(tradingStateRaw());
    }

    /**
     * Current trading state for Orderbook
     *
     * @return the value as it was sent
     */
    public char tradingStateRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATE_OFFSET) & 0xFF);
    }

    /**
     * Shows the SIX Swiss Exchange book condition
     *
     * @return the value, or null when the protocol declares none for {@link #bookConditionRaw()}
     */
    public BookCondition bookCondition() {
        return BookCondition.get(bookConditionRaw());
    }

    /**
     * Shows the SIX Swiss Exchange book condition
     *
     * @return the value as it was sent
     */
    public char bookConditionRaw() {
        return (char) (buffer.getByte(offset + BOOK_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderbook=").append(orderbook());
        TradingState tradingState = tradingState();
        if (tradingState == null) {
            builder.append(", tradingState=").append(tradingStateRaw());
        }
        else {
            builder.append(", tradingState=").append(tradingState.name());
        }
        BookCondition bookCondition = bookCondition();
        if (bookCondition == null) {
            builder.append(", bookCondition=").append(bookConditionRaw());
        }
        else {
            builder.append(", bookCondition=").append(bookCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
