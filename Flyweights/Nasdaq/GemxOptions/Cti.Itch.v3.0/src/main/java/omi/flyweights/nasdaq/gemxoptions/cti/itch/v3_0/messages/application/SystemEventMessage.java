package omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.enums.EventCode;
import omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.cti.itch.v3_0.types.Message;

/**
 * Represents the SystemEventMessage message from the Cti protocol.
 *
 * <p>
 * The system event message is used to signal a ring wide event.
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
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 8;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 9;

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
     * Seconds portion of timestamp: whole seconds after midnight US Eastern Time (0 to 86400)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CTI version, decoded as Mn (major, minor): currently set to 30
     *
     * @return the value
     */
    public short version() {
        return (short) (buffer.getByte(offset + VERSION_OFFSET) & 0xFF);
    }

    /**
     * Refer to System Event Codes
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * Refer to System Event Codes
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", version=").append(version());
        EventCode eventCode = eventCode();
        if (eventCode == null) {
            builder.append(", eventCode=").append(eventCodeRaw());
        }
        else {
            builder.append(", eventCode=").append(eventCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
