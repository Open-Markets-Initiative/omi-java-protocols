package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application;

import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.enums.EventCode;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Message;

/**
 * Represents the SystemEventMessage message from the TopOfMarket protocol.
 *
 * <p>
 * The system event message type is used to signal a market or data feed handler event. The format is as follows:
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
    public static final int BYTE_LENGTH = 7;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 4;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 5;

    /**
     * Where {@link #subVersion()} starts, from the message's start.
     */
    public static final int SUB_VERSION_OFFSET = 6;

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
     * The sub-second portion of the time, in nanoseconds (0-999999999). The second portion of the time is obtained from the most recent timestamp message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Refer to System Event Codes below
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * Refer to System Event Codes below
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Version of this interface. Currently set to 3.
     *
     * @return the value
     */
    public short version() {
        return (short) (buffer.getByte(offset + VERSION_OFFSET) & 0xFF);
    }

    /**
     * Sub-version of this interface. Currently set to 0.
     *
     * @return the value
     */
    public short subVersion() {
        return (short) (buffer.getByte(offset + SUB_VERSION_OFFSET) & 0xFF);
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
        builder.append(", version=").append(version());
        builder.append(", subVersion=").append(subVersion());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
