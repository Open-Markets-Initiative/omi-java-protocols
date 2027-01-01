package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.messages.application;

import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums.TradingSession;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.types.Message;

/**
 * Represents the TradingSessionStatusMessage message from the MemoirLastSaleSequenced protocol.
 *
 * <p>
 * The trading system has entered a new trading session
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #tradingSession()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionStatusMessage() {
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
     * The timestamp when the event occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * The trading session which was entered
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionRaw()}
     */
    public TradingSession tradingSession() {
        return TradingSession.get(tradingSessionRaw());
    }

    /**
     * The trading session which was entered
     *
     * @return the value as it was sent
     */
    public char tradingSessionRaw() {
        return (char) (buffer.getByte(offset + TRADING_SESSION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        TradingSession tradingSession = tradingSession();
        if (tradingSession == null) {
            builder.append(", tradingSession=").append(tradingSessionRaw());
        }
        else {
            builder.append(", tradingSession=").append(tradingSession.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
