package omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.enums.RetransStatus;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Message;

/**
 * Represents the RetransmissionResponseMessage message from the Level2Retransmission protocol.
 *
 * <p>
 * Response to a Retransmission Request, carrying the status of the request and the sequence range being resent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 0;

    /**
     * Where {@link #retransStatus()} starts, from the message's start.
     */
    public static final int RETRANS_STATUS_OFFSET = 2;

    /**
     * Where {@link #fillerString()} starts, from the message's start.
     */
    public static final int FILLER_STRING_OFFSET = 3;

    /**
     * Where {@link #beginSeqNum()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionResponseMessage() {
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
     * Multicast Channel ID to which the retransmission relates.
     *
     * @return the value
     */
    public int channelId() {
        return Codec.getShortLE(buffer, offset + CHANNEL_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Status of the Retransmission response.
     *
     * @return the value, or null when the protocol declares none for {@link #retransStatusRaw()}
     */
    public RetransStatus retransStatus() {
        return RetransStatus.get(retransStatusRaw());
    }

    /**
     * Status of the Retransmission response.
     *
     * @return the value as it was sent
     */
    public short retransStatusRaw() {
        return (short) (buffer.getByte(offset + RETRANS_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Filler.
     *
     * @return the character
     */
    public char fillerString() {
        return (char) (buffer.getByte(offset + FILLER_STRING_OFFSET) & 0xFF);
    }

    /**
     * Beginning of sequence.
     *
     * @return the value
     */
    public long beginSeqNum() {
        return Codec.getIntLE(buffer, offset + BEGIN_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message sequence number of the last message in the range to be resent.
     *
     * @return the value
     */
    public long endSeqNum() {
        return Codec.getIntLE(buffer, offset + END_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelId=").append(channelId());
        RetransStatus retransStatus = retransStatus();
        if (retransStatus == null) {
            builder.append(", retransStatus=").append(retransStatusRaw());
        }
        else {
            builder.append(", retransStatus=").append(retransStatus.name());
        }
        builder.append(", fillerString=").append(fillerString());
        builder.append(", beginSeqNum=").append(beginSeqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
