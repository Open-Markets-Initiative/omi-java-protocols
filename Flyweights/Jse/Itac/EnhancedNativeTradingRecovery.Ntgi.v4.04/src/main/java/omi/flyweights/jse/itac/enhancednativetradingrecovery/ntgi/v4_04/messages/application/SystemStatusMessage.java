package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.SystemStatus;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Message;

/**
 * Represents the SystemStatusMessage message from the EnhancedNativeTradingRecovery protocol.
 *
 * <p>
 * Disseminated in the recovery channel to indicate the status of a partition.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SystemStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "System Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Where {@link #systemStatus()} starts, from the message's start.
     */
    public static final int SYSTEM_STATUS_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SystemStatusMessage() {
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
     * Identity of the matching partition the request relates to
     *
     * @return the value
     */
    public short partitionId() {
        return (short) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * Status of the partition
     *
     * @return the value, or null when the protocol declares none for {@link #systemStatusRaw()}
     */
    public SystemStatus systemStatus() {
        return SystemStatus.get(systemStatusRaw());
    }

    /**
     * Status of the partition
     *
     * @return the value as it was sent
     */
    public short systemStatusRaw() {
        return (short) (buffer.getByte(offset + SYSTEM_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        SystemStatus systemStatus = systemStatus();
        if (systemStatus == null) {
            builder.append(", systemStatus=").append(systemStatusRaw());
        }
        else {
            builder.append(", systemStatus=").append(systemStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
