package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application;

import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.EventCode;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Codec;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Flyweight;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.TextView;

/**
 * Represents the SystemEventMessage message from the Gids protocol.
 *
 * <p>
 * Signals a data feed handler event.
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
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 4;

    /**
     * Where {@link #schedule()} starts, from the message's start.
     */
    public static final int SCHEDULE_OFFSET = 5;

    private final TextView scheduleView = new TextView(3, (byte) ' ', false, true);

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
     * Reflects nanosecond portion of timestamp.
     *
     * @return the value
     */
    public int nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET);
    }

    /**
     * Denotes the GIDS system event code.
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * Denotes the GIDS system event code.
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView schedule() {
        return scheduleView.wrap(buffer, offset + SCHEDULE_OFFSET);
    }

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long scheduleRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SCHEDULE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        EventCode eventCode = eventCode();
        if (eventCode == null) {
            builder.append(", eventCode=").append(eventCodeRaw());
        }
        else {
            builder.append(", eventCode=").append(eventCode.name());
        }
        builder.append(", schedule=").append(schedule());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
