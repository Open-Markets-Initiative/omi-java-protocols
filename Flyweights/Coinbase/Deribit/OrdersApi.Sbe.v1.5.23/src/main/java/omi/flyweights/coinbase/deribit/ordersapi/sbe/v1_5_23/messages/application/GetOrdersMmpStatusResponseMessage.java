package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;

/**
 * Represents the GetOrdersMmpStatusResponseMessage message from the OrdersApi protocol.
 *
 * <p>
 * GetOrdersMmpStatusResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GetOrdersMmpStatusResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Get Orders Mmp Status Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 8;

    /**
     * Where {@link #currencyPairId()} starts, from the message's start.
     */
    public static final int CURRENCY_PAIR_ID_OFFSET = 16;

    /**
     * Where {@link #frozenUntilTime()} starts, from the message's start.
     */
    public static final int FROZEN_UNTIL_TIME_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GetOrdersMmpStatusResponseMessage() {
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
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * currencyPairId
     *
     * @return the value
     */
    public long currencyPairId() {
        return Codec.getLongLE(buffer, offset + CURRENCY_PAIR_ID_OFFSET);
    }

    /**
     * frozenUntilTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long frozenUntilTime() {
        return Codec.getLongLE(buffer, offset + FROZEN_UNTIL_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", currencyPairId=").append(currencyPairId());
        builder.append(", frozenUntilTime=").append(frozenUntilTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
