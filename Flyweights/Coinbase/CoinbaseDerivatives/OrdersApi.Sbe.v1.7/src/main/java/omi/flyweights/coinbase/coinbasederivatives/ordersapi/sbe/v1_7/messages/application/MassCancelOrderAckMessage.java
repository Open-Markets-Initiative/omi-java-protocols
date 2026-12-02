package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.enums.OnlyCurrentSession;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.enums.TradingLockApplied;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Message;

/**
 * Represents the MassCancelOrderAckMessage message from the OrdersApi protocol.
 *
 * <p>
 * MassCancelOrderAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelOrderAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Order Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 16;

    /**
     * Where {@link #canceledCount()} starts, from the message's start.
     */
    public static final int CANCELED_COUNT_OFFSET = 24;

    /**
     * Where {@link #onlyCurrentSession()} starts, from the message's start.
     */
    public static final int ONLY_CURRENT_SESSION_OFFSET = 28;

    /**
     * Where {@link #tradingLockApplied()} starts, from the message's start.
     */
    public static final int TRADING_LOCK_APPLIED_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelOrderAckMessage() {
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
     * Nanoseconds since epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * execId
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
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
     * canceledCount
     *
     * @return the value
     */
    public int canceledCount() {
        return Codec.getIntLE(buffer, offset + CANCELED_COUNT_OFFSET);
    }

    /**
     * onlyCurrentSession
     *
     * @return the value, or null when the protocol declares none for {@link #onlyCurrentSessionRaw()}
     */
    public OnlyCurrentSession onlyCurrentSession() {
        return OnlyCurrentSession.get(onlyCurrentSessionRaw());
    }

    /**
     * onlyCurrentSession
     *
     * @return the value as it was sent
     */
    public byte onlyCurrentSessionRaw() {
        return buffer.getByte(offset + ONLY_CURRENT_SESSION_OFFSET);
    }

    /**
     * tradingLockApplied
     *
     * @return the value, or null when the protocol declares none for {@link #tradingLockAppliedRaw()}
     */
    public TradingLockApplied tradingLockApplied() {
        return TradingLockApplied.get(tradingLockAppliedRaw());
    }

    /**
     * tradingLockApplied
     *
     * @return the value as it was sent
     */
    public byte tradingLockAppliedRaw() {
        return buffer.getByte(offset + TRADING_LOCK_APPLIED_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", canceledCount=").append(canceledCount());
        OnlyCurrentSession onlyCurrentSession = onlyCurrentSession();
        if (onlyCurrentSession == null) {
            builder.append(", onlyCurrentSession=").append(onlyCurrentSessionRaw());
        }
        else {
            builder.append(", onlyCurrentSession=").append(onlyCurrentSession.name());
        }
        TradingLockApplied tradingLockApplied = tradingLockApplied();
        if (tradingLockApplied == null) {
            builder.append(", tradingLockApplied=").append(tradingLockAppliedRaw());
        }
        else {
            builder.append(", tradingLockApplied=").append(tradingLockApplied.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
