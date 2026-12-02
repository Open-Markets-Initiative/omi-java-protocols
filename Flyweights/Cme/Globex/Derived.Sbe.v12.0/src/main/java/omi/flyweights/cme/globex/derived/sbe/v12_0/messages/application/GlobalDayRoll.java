package omi.flyweights.cme.globex.derived.sbe.v12_0.messages.application;

import omi.flyweights.cme.globex.derived.sbe.v12_0.enums.SecurityTradingEvent;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Codec;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Flyweight;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Message;

/**
 * Represents the GlobalDayRoll message from the Derived protocol.
 *
 * <p>
 * GlobalDayRoll
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GlobalDayRoll extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Global Day Roll";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #securityTradingEvent()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_EVENT_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GlobalDayRoll() {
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
     * Publication event time, sent in number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Signals the start of the next Global day or a Global day roll
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingEventRaw()}
     */
    public SecurityTradingEvent securityTradingEvent() {
        return SecurityTradingEvent.get(securityTradingEventRaw());
    }

    /**
     * Signals the start of the next Global day or a Global day roll
     *
     * @return the value as it was sent
     */
    public short securityTradingEventRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_EVENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        SecurityTradingEvent securityTradingEvent = securityTradingEvent();
        if (securityTradingEvent == null) {
            builder.append(", securityTradingEvent=").append(securityTradingEventRaw());
        }
        else {
            builder.append(", securityTradingEvent=").append(securityTradingEvent.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
