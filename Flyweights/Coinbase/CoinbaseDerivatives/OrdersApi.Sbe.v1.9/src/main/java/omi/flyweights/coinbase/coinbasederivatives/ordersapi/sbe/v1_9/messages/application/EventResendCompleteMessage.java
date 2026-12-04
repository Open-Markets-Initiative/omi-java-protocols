package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Message;

/**
 * Represents the EventResendCompleteMessage message from the OrdersApi protocol.
 *
 * <p>
 * EventResendCompleteMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EventResendCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Event Resend Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 0;

    /**
     * Where {@link #resentEventCount()} starts, from the message's start.
     */
    public static final int RESENT_EVENT_COUNT_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EventResendCompleteMessage() {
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
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * resentEventCount
     *
     * @return the value
     */
    public int resentEventCount() {
        return Codec.getIntLE(buffer, offset + RESENT_EVENT_COUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("correlationId=").append(correlationId());
        builder.append(", resentEventCount=").append(resentEventCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
