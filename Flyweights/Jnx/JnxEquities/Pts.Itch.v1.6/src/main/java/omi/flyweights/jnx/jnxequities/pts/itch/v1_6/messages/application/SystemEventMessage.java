package omi.flyweights.jnx.jnxequities.pts.itch.v1_6.messages.application;

import omi.flyweights.jnx.jnxequities.pts.itch.v1_6.enums.SystemEvent;
import omi.flyweights.jnx.jnxequities.pts.itch.v1_6.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.itch.v1_6.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.itch.v1_6.types.Message;
import omi.flyweights.jnx.jnxequities.pts.itch.v1_6.types.TextView;

/**
 * Represents the SystemEventMessage message from the Pts protocol.
 *
 * <p>
 * System Event Messages signal data feed, system and market events.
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
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 4;

    /**
     * Where {@link #systemEvent()} starts, from the message's start.
     */
    public static final int SYSTEM_EVENT_OFFSET = 8;

    private final TextView groupView = new TextView(4, (byte) ' ', false, true);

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
     * Number of nanoseconds since last Timestamp Seconds Message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Orderbook group identifier; blank if system wide event.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Orderbook group identifier; blank if system wide event.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getIntBE(buffer, offset + GROUP_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Refer to the System Events table below.
     *
     * @return the value, or null when the protocol declares none for {@link #systemEventRaw()}
     */
    public SystemEvent systemEvent() {
        return SystemEvent.get(systemEventRaw());
    }

    /**
     * Refer to the System Events table below.
     *
     * @return the value as it was sent
     */
    public char systemEventRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_EVENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", group=").append(group());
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
