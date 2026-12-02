package omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.messages.application;

import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.enums.EventCode;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.Codec;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.types.Message;

/**
 * Represents the SystemEventMessage message from the Qbbo protocol.
 *
 * <p>
 * The System Event message is used to signal key market or data feed control events.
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
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 2;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 8;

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
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Timestamp
     *
     * @return the value
     */
    public long timeStamp() {
        return Codec.getUnsignedBE(buffer, offset + TIME_STAMP_OFFSET, 6);
    }

    /**
     * Denotes the type of event for which the message is being generated.
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * Denotes the type of event for which the message is being generated.
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timeStamp=").append(timeStamp());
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
