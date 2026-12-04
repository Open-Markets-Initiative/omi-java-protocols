package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums.TradSesEvent;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;

/**
 * Represents the SystemEventMessage message from the OrderEntry protocol.
 *
 * <p>
 * SystemEventMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 8;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 16;

    /**
     * Where {@link #tradSesEvent()} starts, from the message's start.
     */
    public static final int TRAD_SES_EVENT_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemEventMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * EventId
     *
     * @return the value
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
    }

    /**
     * TradingSessionID
     *
     * @return the value
     */
    public int tradingSessionId() {
        return Codec.getIntLE(buffer, offset + TRADING_SESSION_ID_OFFSET);
    }

    /**
     * TradSesEvent
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesEventRaw()}
     */
    public TradSesEvent tradSesEvent() {
        return TradSesEvent.get(tradSesEventRaw());
    }

    /**
     * TradSesEvent
     *
     * @return the value as it was sent
     */
    public short tradSesEventRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_EVENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", eventId=").append(eventId());
        builder.append(", tradingSessionId=").append(tradingSessionId());
        TradSesEvent tradSesEvent = tradSesEvent();
        if (tradSesEvent == null) {
            builder.append(", tradSesEvent=").append(tradSesEventRaw());
        }
        else {
            builder.append(", tradSesEvent=").append(tradSesEvent.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
