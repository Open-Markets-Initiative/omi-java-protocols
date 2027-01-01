package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;

/**
 * Represents the LogonConfMessage message from the OrdersApi protocol.
 *
 * <p>
 * LogonConfMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonConfMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Conf Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #heartbeatIntervalSeconds()} starts, from the message's start.
     */
    public static final int HEARTBEAT_INTERVAL_SECONDS_OFFSET = 0;

    /**
     * Where {@link #schemaVersion()} starts, from the message's start.
     */
    public static final int SCHEMA_VERSION_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonConfMessage() {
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
     * heartbeatIntervalSeconds
     *
     * @return the value
     */
    public int heartbeatIntervalSeconds() {
        return Codec.getIntLE(buffer, offset + HEARTBEAT_INTERVAL_SECONDS_OFFSET);
    }

    /**
     * schemaVersion
     *
     * @return the value
     */
    public int schemaVersion() {
        return Codec.getShortLE(buffer, offset + SCHEMA_VERSION_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("heartbeatIntervalSeconds=").append(heartbeatIntervalSeconds());
        builder.append(", schemaVersion=").append(schemaVersion());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
