package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.MissedMessageStatus;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Message;

/**
 * Represents the MissedMessageRequestAckMessage message from the EnhancedNativeTradingRecovery protocol.
 *
 * <p>
 * Used by the server to accept or reject a request for missed messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MissedMessageRequestAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Missed Message Request Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #missedMessageStatus()} starts, from the message's start.
     */
    public static final int MISSED_MESSAGE_STATUS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MissedMessageRequestAckMessage() {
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
     * Outcome of the missed message request
     *
     * @return the value, or null when the protocol declares none for {@link #missedMessageStatusRaw()}
     */
    public MissedMessageStatus missedMessageStatus() {
        return MissedMessageStatus.get(missedMessageStatusRaw());
    }

    /**
     * Outcome of the missed message request
     *
     * @return the value as it was sent
     */
    public short missedMessageStatusRaw() {
        return (short) (buffer.getByte(offset + MISSED_MESSAGE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MissedMessageStatus missedMessageStatus = missedMessageStatus();
        if (missedMessageStatus == null) {
            builder.append("missedMessageStatus=").append(missedMessageStatusRaw());
        }
        else {
            builder.append("missedMessageStatus=").append(missedMessageStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
