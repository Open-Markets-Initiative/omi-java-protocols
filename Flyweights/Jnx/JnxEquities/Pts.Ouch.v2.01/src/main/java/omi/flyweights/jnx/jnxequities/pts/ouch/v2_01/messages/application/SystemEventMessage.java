package omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.messages.application;

import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.SystemEvent;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Message;

/**
 * Represents the SystemEventMessage message from the Pts protocol.
 *
 * <p>
 * A System Event Message signals a Japannext PTS system-wide event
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
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #systemEvent()} starts, from the message's start.
     */
    public static final int SYSTEM_EVENT_OFFSET = 8;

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
     * Number of nanoseconds past midnight of the current calendar date
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * System event code
     *
     * @return the value, or null when the protocol declares none for {@link #systemEventRaw()}
     */
    public SystemEvent systemEvent() {
        return SystemEvent.get(systemEventRaw());
    }

    /**
     * System event code
     *
     * @return the value as it was sent
     */
    public char systemEventRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_EVENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        SystemEvent systemEvent = systemEvent();
        if (systemEvent == null) {
            builder.append(", systemEvent=").append(systemEventRaw());
        }
        else {
            builder.append(", systemEvent=").append(systemEvent.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
