package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.messages.application;

import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.enums.RecoveryStatus;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.types.Codec;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.types.Flyweight;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.types.Message;

/**
 * Represents the RecoveryResponseMessage message from the Level2IncrementalRecovery protocol.
 *
 * <p>
 * Used by the server to respond to a snapshot request on the recovery channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RecoveryResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Recovery Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 4;

    /**
     * Where {@link #recoveryStatus()} starts, from the message's start.
     */
    public static final int RECOVERY_STATUS_OFFSET = 8;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RecoveryResponseMessage() {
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
     * Only valid if Recovery Type = 2 (Trades). If specified, the trades reported with an equal or higher sequence number will be sent.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of messages to follow, not including any Replay and Recovery Complete messages. This will be zero if Status is not 'A'.
     *
     * @return the value
     */
    public long count() {
        return Codec.getIntLE(buffer, offset + COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Status of the recovery request.
     *
     * @return the value, or null when the protocol declares none for {@link #recoveryStatusRaw()}
     */
    public RecoveryStatus recoveryStatus() {
        return RecoveryStatus.get(recoveryStatusRaw());
    }

    /**
     * Status of the recovery request.
     *
     * @return the value as it was sent
     */
    public char recoveryStatusRaw() {
        return (char) (buffer.getByte(offset + RECOVERY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The value set in this will be echoed back in the corresponding Recovery Response and Recovery Complete. The system will not validate uniqueness of the set value.
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", count=").append(count());
        RecoveryStatus recoveryStatus = recoveryStatus();
        if (recoveryStatus == null) {
            builder.append(", recoveryStatus=").append(recoveryStatusRaw());
        }
        else {
            builder.append(", recoveryStatus=").append(recoveryStatus.name());
        }
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
