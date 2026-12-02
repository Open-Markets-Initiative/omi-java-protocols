package omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application;

import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Codec;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Flyweight;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Message;

/**
 * Represents the UnavailableMessage message from the OpenBook protocol.
 *
 * <p>
 * This message will be sent over the Retransmission multicast channels to inform the clients of unavailability of a range of messages for which they have requested a retransmission.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnavailableMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Unavailable Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #beginSeqNum()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnavailableMessage() {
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
     * The beginning sequence number of the requested range of packets to be retransmitted.
     *
     * @return the value
     */
    public int beginSeqNum() {
        return Codec.getIntBE(buffer, offset + BEGIN_SEQ_NUM_OFFSET);
    }

    /**
     * The ending sequence number of the requested range of packets to be retransmitted.
     *
     * @return the value
     */
    public int endSeqNum() {
        return Codec.getIntBE(buffer, offset + END_SEQ_NUM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("beginSeqNum=").append(beginSeqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
