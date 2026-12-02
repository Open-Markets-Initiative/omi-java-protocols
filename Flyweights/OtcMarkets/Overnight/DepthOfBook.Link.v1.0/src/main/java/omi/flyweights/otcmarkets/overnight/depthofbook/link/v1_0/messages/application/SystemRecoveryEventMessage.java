package omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.enums.RecoveryType;
import omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.types.Message;

/**
 * Represents the SystemRecoveryEventMessage message from the DepthOfBook protocol.
 *
 * <p>
 * In case of a catastrophic issue at the exchange, the system sends a System Recovery Event. The first event (type 'S') instructs clients to prepare and reset caches; clients must clean all cached state. A second event (type 'B') indicates recovery begins, after which the system performs a spin for all symbols and open orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemRecoveryEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Recovery Event Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #deprecated()} starts, from the message's start.
     */
    public static final int DEPRECATED_OFFSET = 0;

    /**
     * Where {@link #recoveryType()} starts, from the message's start.
     */
    public static final int RECOVERY_TYPE_OFFSET = 4;

    /**
     * Where {@link #nextSequenceNumber()} starts, from the message's start.
     */
    public static final int NEXT_SEQUENCE_NUMBER_OFFSET = 5;

    /**
     * Where {@link #recoveryStartTime()} starts, from the message's start.
     */
    public static final int RECOVERY_START_TIME_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemRecoveryEventMessage() {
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
     * Deprecated.
     *
     * @return the value
     */
    public long deprecated() {
        return Codec.getIntBE(buffer, offset + DEPRECATED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Recovery event type.
     *
     * @return the value, or null when the protocol declares none for {@link #recoveryTypeRaw()}
     */
    public RecoveryType recoveryType() {
        return RecoveryType.get(recoveryTypeRaw());
    }

    /**
     * Recovery event type.
     *
     * @return the value as it was sent
     */
    public short recoveryTypeRaw() {
        return (short) (buffer.getByte(offset + RECOVERY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Sequence Number that you should use when recovery starts. If set to 0, sequence number will not reset. Only set when Recovery Type is 'S'.
     *
     * @return the value
     */
    public long nextSequenceNumber() {
        return Codec.getIntBE(buffer, offset + NEXT_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Expected time recovery spin will start.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long recoveryStartTime() {
        return Codec.getLongBE(buffer, offset + RECOVERY_START_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("deprecated=").append(deprecated());
        RecoveryType recoveryType = recoveryType();
        if (recoveryType == null) {
            builder.append(", recoveryType=").append(recoveryTypeRaw());
        }
        else {
            builder.append(", recoveryType=").append(recoveryType.name());
        }
        builder.append(", nextSequenceNumber=").append(nextSequenceNumber());
        builder.append(", recoveryStartTime=").append(Long.toUnsignedString(recoveryStartTime()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
