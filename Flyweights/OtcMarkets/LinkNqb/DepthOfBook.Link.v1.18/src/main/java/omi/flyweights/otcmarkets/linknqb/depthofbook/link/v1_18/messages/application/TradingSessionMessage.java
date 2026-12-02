package omi.flyweights.otcmarkets.linknqb.depthofbook.link.v1_18.messages.application;

import omi.flyweights.otcmarkets.linknqb.depthofbook.link.v1_18.enums.TradingSession;
import omi.flyweights.otcmarkets.linknqb.depthofbook.link.v1_18.types.Codec;
import omi.flyweights.otcmarkets.linknqb.depthofbook.link.v1_18.types.Flyweight;
import omi.flyweights.otcmarkets.linknqb.depthofbook.link.v1_18.types.Message;

/**
 * Represents the TradingSessionMessage message from the DepthOfBook protocol.
 *
 * <p>
 * This message appears on all channels and is sent out at the start of each NQB IDQS trading session: Order Acceptance at 6 AM, Pre-Market Open at 8 AM, Market Open at 9:30 AM, After Hours at 4 PM, Market Close at 5 PM. The message can also be sent mid-day if a technical outage caused a temporary closure of the market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #sessionTime()} starts, from the message's start.
     */
    public static final int SESSION_TIME_OFFSET = 0;

    /**
     * Where {@link #tradingSession()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionMessage() {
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
     * "Time" in the PDF, renamed to disambiguate from the 4-byte midnight "Time" field used in other messages. Milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sessionTime() {
        return Codec.getLongBE(buffer, offset + SESSION_TIME_OFFSET);
    }

    /**
     * Trading session indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionRaw()}
     */
    public TradingSession tradingSession() {
        return TradingSession.get(tradingSessionRaw());
    }

    /**
     * Trading session indicator.
     *
     * @return the value as it was sent
     */
    public short tradingSessionRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionTime=").append(Long.toUnsignedString(sessionTime()));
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
