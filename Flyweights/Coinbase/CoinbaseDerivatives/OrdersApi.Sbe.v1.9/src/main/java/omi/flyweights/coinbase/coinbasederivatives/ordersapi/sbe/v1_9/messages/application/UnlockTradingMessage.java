package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums.CurrentSessionOnly;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Message;

/**
 * Represents the UnlockTradingMessage message from the OrdersApi protocol.
 *
 * <p>
 * UnlockTradingMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnlockTradingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Unlock Trading Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 0;

    /**
     * Where {@link #currentSessionOnly()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_ONLY_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnlockTradingMessage() {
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
     * currentSessionOnly
     *
     * @return the value, or null when the protocol declares none for {@link #currentSessionOnlyRaw()}
     */
    public CurrentSessionOnly currentSessionOnly() {
        return CurrentSessionOnly.get(currentSessionOnlyRaw());
    }

    /**
     * currentSessionOnly
     *
     * @return the value as it was sent
     */
    public byte currentSessionOnlyRaw() {
        return buffer.getByte(offset + CURRENT_SESSION_ONLY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("correlationId=").append(correlationId());
        CurrentSessionOnly currentSessionOnly = currentSessionOnly();
        if (currentSessionOnly == null) {
            builder.append(", currentSessionOnly=").append(currentSessionOnlyRaw());
        }
        else {
            builder.append(", currentSessionOnly=").append(currentSessionOnly.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
