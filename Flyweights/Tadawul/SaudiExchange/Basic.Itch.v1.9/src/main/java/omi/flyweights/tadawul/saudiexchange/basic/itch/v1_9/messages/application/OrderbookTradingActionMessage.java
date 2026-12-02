package omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application;

import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.enums.TradingActionReason;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.enums.TradingState;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Codec;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Message;

/**
 * Represents the OrderbookTradingActionMessage message from the Basic protocol.
 *
 * <p>
 * Suspension/unsuspension of an Orderbook.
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
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #tradingState()} starts, from the message's start.
     */
    public static final int TRADING_STATE_OFFSET = 8;

    /**
     * Where {@link #tradingActionReason()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_REASON_OFFSET = 9;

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
     * Nanoseconds since last Time Stamp seconds message (see section 5.1).
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used to identify if the event applies to a single orderbook within the Group. Set to 0 if the event does not apply at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current trading state for orderbook.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStateRaw()}
     */
    public TradingState tradingState() {
        return TradingState.get(tradingStateRaw());
    }

    /**
     * Current trading state for orderbook.
     *
     * @return the value as it was sent
     */
    public char tradingStateRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATE_OFFSET) & 0xFF);
    }

    /**
     * Trading Action Reasons
     *
     * @return the value, or null when the protocol declares none for {@link #tradingActionReasonRaw()}
     */
    public TradingActionReason tradingActionReason() {
        return TradingActionReason.get(tradingActionReasonRaw());
    }

    /**
     * Trading Action Reasons
     *
     * @return the value as it was sent
     */
    public char tradingActionReasonRaw() {
        return (char) (buffer.getByte(offset + TRADING_ACTION_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbook=").append(orderbook());
        TradingState tradingState = tradingState();
        if (tradingState == null) {
            builder.append(", tradingState=").append(tradingStateRaw());
        }
        else {
            builder.append(", tradingState=").append(tradingState.name());
        }
        TradingActionReason tradingActionReason = tradingActionReason();
        if (tradingActionReason == null) {
            builder.append(", tradingActionReason=").append(tradingActionReasonRaw());
        }
        else {
            builder.append(", tradingActionReason=").append(tradingActionReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
