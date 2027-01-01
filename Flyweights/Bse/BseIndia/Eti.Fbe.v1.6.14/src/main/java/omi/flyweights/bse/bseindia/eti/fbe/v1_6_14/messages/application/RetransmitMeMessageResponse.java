package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the RetransmitMeMessageResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmitMeMessageResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmit Me Message Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #applTotalMessageCount()} starts, from the message's start.
     */
    public static final int APPL_TOTAL_MESSAGE_COUNT_OFFSET = 26;

    /**
     * Where {@link #applEndMsgId()} starts, from the message's start.
     */
    public static final int APPL_END_MSG_ID_OFFSET = 28;

    /**
     * Where {@link #refApplLastMsgId()} starts, from the message's start.
     */
    public static final int REF_APPL_LAST_MSG_ID_OFFSET = 44;

    private final UnsafeBuffer applEndMsgIdView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer refApplLastMsgIdView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmitMeMessageResponse() {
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
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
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
     * Appl Total Message Count
     *
     * @return the value
     */
    public int applTotalMessageCount() {
        return Codec.getShortLE(buffer, offset + APPL_TOTAL_MESSAGE_COUNT_OFFSET) & 0xFFFF;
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

    /**
     * Ref Appl Last Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer refApplLastMsgId() {
        refApplLastMsgIdView.wrap(buffer, offset + REF_APPL_LAST_MSG_ID_OFFSET, 16);
        return refApplLastMsgIdView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", applTotalMessageCount=").append(applTotalMessageCount());
        builder.append(", applEndMsgId=");
        Codec.appendHex(builder, buffer, offset + APPL_END_MSG_ID_OFFSET, 16);
        builder.append(", refApplLastMsgId=");
        Codec.appendHex(builder, buffer, offset + REF_APPL_LAST_MSG_ID_OFFSET, 16);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
