package omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.RefApplId;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Message;

/**
 * Represents the RetransmitRequest message from the Edci protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmitRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmit Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 2;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 6;

    /**
     * Where {@link #applBegSeqNum()} starts, from the message's start.
     */
    public static final int APPL_BEG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #applEndSeqNum()} starts, from the message's start.
     */
    public static final int APPL_END_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #partyIdGroup()} starts, from the message's start.
     */
    public static final int PARTY_ID_GROUP_OFFSET = 26;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 30;

    /**
     * Where {@link #refApplId()} starts, from the message's start.
     */
    public static final int REF_APPL_ID_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmitRequest() {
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
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appl Beg Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applBegSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_BEG_SEQ_NUM_OFFSET);
    }

    /**
     * Appl End Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applEndSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_END_SEQ_NUM_OFFSET);
    }

    /**
     * Party Id Group
     *
     * @return the value
     */
    public long partyIdGroup() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_GROUP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Ref Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #refApplIdRaw()}
     */
    public RefApplId refApplId() {
        return RefApplId.get(refApplIdRaw());
    }

    /**
     * Ref Appl Id
     *
     * @return the value as it was sent
     */
    public short refApplIdRaw() {
        return (short) (buffer.getByte(offset + REF_APPL_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", applBegSeqNum=").append(Long.toUnsignedString(applBegSeqNum()));
        builder.append(", applEndSeqNum=").append(Long.toUnsignedString(applEndSeqNum()));
        builder.append(", partyIdGroup=").append(partyIdGroup());
        builder.append(", partitionId=").append(partitionId());
        RefApplId refApplId = refApplId();
        if (refApplId == null) {
            builder.append(", refApplId=").append(refApplIdRaw());
        }
        else {
            builder.append(", refApplId=").append(refApplId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
