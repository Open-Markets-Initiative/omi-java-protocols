package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Message;

/**
 * Represents the DeleteOrderMessage message from the Mdf protocol.
 *
 * <p>
 * Upon receipt of this message, client should remove the order from its local book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 12;

    /**
     * Where {@link #sequenceWithinMillis()} starts, from the message's start.
     */
    public static final int SEQUENCE_WITHIN_MILLIS_OFFSET = 20;

    /**
     * Where {@link #requestTradingEngineReceivedTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TRADING_ENGINE_RECEIVED_TIMESTAMP_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeleteOrderMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Unique per market
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    /**
     * Can be used in conjunction with TransactDateTime field for sequence of deals within same milliseconds time.
     *
     * @return the value
     */
    public int sequenceWithinMillis() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_WITHIN_MILLIS_OFFSET);
    }

    /**
     * time the trading engine received the request that triggers this message
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTradingEngineReceivedTimestamp() {
        return Codec.getLongBE(buffer, offset + REQUEST_TRADING_ENGINE_RECEIVED_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", orderId=").append(orderId());
        builder.append(", messageDateTime=").append(messageDateTime());
        builder.append(", sequenceWithinMillis=").append(sequenceWithinMillis());
        builder.append(", requestTradingEngineReceivedTimestamp=").append(requestTradingEngineReceivedTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
