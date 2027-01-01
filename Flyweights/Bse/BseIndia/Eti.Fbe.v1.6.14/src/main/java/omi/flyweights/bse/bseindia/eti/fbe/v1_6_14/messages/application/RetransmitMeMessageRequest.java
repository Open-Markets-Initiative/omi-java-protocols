package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.RefApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the RetransmitMeMessageRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmitMeMessageRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmit Me Message Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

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
     * Where {@link #subscriptionScope()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_SCOPE_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #refApplId()} starts, from the message's start.
     */
    public static final int REF_APPL_ID_OFFSET = 24;

    /**
     * Where {@link #applBegMsgId()} starts, from the message's start.
     */
    public static final int APPL_BEG_MSG_ID_OFFSET = 25;

    /**
     * Where {@link #applEndMsgId()} starts, from the message's start.
     */
    public static final int APPL_END_MSG_ID_OFFSET = 41;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final UnsafeBuffer applBegMsgIdView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer applEndMsgIdView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmitMeMessageRequest() {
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

    /**
     * Appl Beg Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer applBegMsgId() {
        applBegMsgIdView.wrap(buffer, offset + APPL_BEG_MSG_ID_OFFSET, 16);
        return applBegMsgIdView;
    }

    /**
     * Appl End Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer applEndMsgId() {
        applEndMsgIdView.wrap(buffer, offset + APPL_END_MSG_ID_OFFSET, 16);
        return applEndMsgIdView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", subscriptionScope=").append(subscriptionScope());
        builder.append(", partitionId=").append(partitionId());
        RefApplId refApplId = refApplId();
        if (refApplId == null) {
            builder.append(", refApplId=").append(refApplIdRaw());
        }
        else {
            builder.append(", refApplId=").append(refApplId.name());
        }
        builder.append(", applBegMsgId=");
        Codec.appendHex(builder, buffer, offset + APPL_BEG_MSG_ID_OFFSET, 16);
        builder.append(", applEndMsgId=");
        Codec.appendHex(builder, buffer, offset + APPL_END_MSG_ID_OFFSET, 16);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
