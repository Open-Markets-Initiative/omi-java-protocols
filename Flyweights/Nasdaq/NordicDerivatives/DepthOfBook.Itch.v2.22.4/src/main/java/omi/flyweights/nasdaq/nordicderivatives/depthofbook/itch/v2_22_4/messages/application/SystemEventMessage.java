package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums.EventCode;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Message;

/**
 * Represents the SystemEventMessage message from the DepthOfBook protocol.
 *
 * <p>
 * The system event message type is used to signal a market or data feed handler event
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
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 4;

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
     * Timestamp - Nanoseconds. Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The system supports the following event codes on a daily basis: O = Start of Messages. Outside of time stamp messages, the start of day message is the first message sent in any trading day. C = End of Messages. This is always the last message sent in any trading day
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * The system supports the following event codes on a daily basis: O = Start of Messages. Outside of time stamp messages, the start of day message is the first message sent in any trading day. C = End of Messages. This is always the last message sent in any trading day
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
