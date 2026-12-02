package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.enums.ExchangeId;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.SystemEvent;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;

/**
 * Represents the MarketStateMessage message from the Example protocol.
 *
 * <p>
 * MarketStateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #systemEvent()} starts, from the message's start.
     */
    public static final int SYSTEM_EVENT_OFFSET = 4;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStateMessage() {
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
     * exchangeId
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * exchangeId
     *
     * @return the value as it was sent
     */
    public long exchangeIdRaw() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * systemEvent
     *
     * @return the value, or null when the protocol declares none for {@link #systemEventRaw()}
     */
    public SystemEvent systemEvent() {
        return SystemEvent.get(systemEventRaw());
    }

    /**
     * systemEvent
     *
     * @return the value as it was sent
     */
    public char systemEventRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_EVENT_OFFSET) & 0xFF);
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append("exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append("exchangeId=").append(exchangeId.name());
        }
        SystemEvent systemEvent = systemEvent();
        if (systemEvent == null) {
            builder.append(", systemEvent=").append(systemEventRaw());
        }
        else {
            builder.append(", systemEvent=").append(systemEvent.name());
        }
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
