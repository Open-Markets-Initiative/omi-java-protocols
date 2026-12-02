package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_4.types.Message;

/**
 * Represents the EventResendRequestMessage message from the OrdersApi protocol.
 *
 * <p>
 * EventResendRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EventResendRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Event Resend Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 0;

    /**
     * Where {@link #beginExecId()} starts, from the message's start.
     */
    public static final int BEGIN_EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #endExecId()} starts, from the message's start.
     */
    public static final int END_EXEC_ID_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EventResendRequestMessage() {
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
     * beginExecId
     *
     * @return the value
     */
    public long beginExecId() {
        return Codec.getLongLE(buffer, offset + BEGIN_EXEC_ID_OFFSET);
    }

    /**
     * endExecId
     *
     * @return the value
     */
    public long endExecId() {
        return Codec.getLongLE(buffer, offset + END_EXEC_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("correlationId=").append(correlationId());
        builder.append(", beginExecId=").append(beginExecId());
        builder.append(", endExecId=").append(endExecId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
