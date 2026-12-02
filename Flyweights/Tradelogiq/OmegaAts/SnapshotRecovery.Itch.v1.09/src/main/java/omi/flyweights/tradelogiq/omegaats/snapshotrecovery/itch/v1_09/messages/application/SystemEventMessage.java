package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.messages.application;

import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums.EventCode;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Codec;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.types.Message;

/**
 * Represents the SystemEventMessage message from the SnapshotRecovery protocol.
 *
 * <p>
 * The spin consists of a Start-Of-Messages event, Add Order messages and an End-Of-Messages event, after which the Reallocation Server disconnects.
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
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 3;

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
     * Start-Of-Messages opens the spin and End-Of-Messages closes it
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * Start-Of-Messages opens the spin and End-Of-Messages closes it
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        EventCode eventCode = eventCode();
        if (eventCode == null) {
            builder.append("eventCode=").append(eventCodeRaw());
        }
        else {
            builder.append("eventCode=").append(eventCode.name());
        }
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
