package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.RefApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

/**
 * Represents the RetransmitRequest message from the Eti protocol.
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
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #applBegSeqNum()} starts, from the message's start.
     */
    public static final int APPL_BEG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #applEndSeqNum()} starts, from the message's start.
     */
    public static final int APPL_END_SEQ_NUM_OFFSET = 26;

    /**
     * Where {@link #subscriptionScope()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_SCOPE_OFFSET = 34;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 38;

    /**
     * Where {@link #refApplId()} starts, from the message's start.
     */
    public static final int REF_APPL_ID_OFFSET = 40;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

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
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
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
     * Subscription Scope
     *
     * @return the value
     */
    public long subscriptionScope() {
        return Codec.getIntLE(buffer, offset + SUBSCRIPTION_SCOPE_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", applBegSeqNum=").append(Long.toUnsignedString(applBegSeqNum()));
        builder.append(", applEndSeqNum=").append(Long.toUnsignedString(applEndSeqNum()));
        builder.append(", subscriptionScope=").append(subscriptionScope());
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
