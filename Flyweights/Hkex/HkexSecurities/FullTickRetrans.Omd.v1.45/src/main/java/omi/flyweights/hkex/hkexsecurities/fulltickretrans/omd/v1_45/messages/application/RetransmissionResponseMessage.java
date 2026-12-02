package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_45.messages.application;

import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_45.enums.RetransStatus;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_45.types.Codec;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_45.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_45.types.Message;

/**
 * Represents the RetransmissionResponseMessage message from the FullTickRetrans protocol.
 *
 * <p>
 * Server response to a Retransmission Request indicating whether the range can be resent.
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
     * Multicast Channel ID with which the retransmission relates.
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
     * Beginning of sequence.
     *
     * @return the value
     */
    public long beginSeqNum() {
        return Codec.getIntLE(buffer, offset + BEGIN_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message sequence number of last message in range to be resent.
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
        builder.append(", beginSeqNum=").append(beginSeqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
