package omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Message;

/**
 * Represents the Retransmission message from the iLink3 protocol.
 *
 * <p>
 * The Retransmission message is sent when a Retransmit Request message from the customer is accepted by CME.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Retransmission extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 0;

    /**
     * Where {@link #lastUuid()} starts, from the message's start.
     */
    public static final int LAST_UUID_OFFSET = 8;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 16;

    /**
     * Where {@link #fromSeqNo()} starts, from the message's start.
     */
    public static final int FROM_SEQ_NO_OFFSET = 24;

    /**
     * Where {@link #msgCount()} starts, from the message's start.
     */
    public static final int MSG_COUNT_OFFSET = 28;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 30;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Retransmission() {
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
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * If RetransmitRequest is for a previous UUID then put that here otherwise put default null value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastUuid() {
        return Codec.getLongLE(buffer, offset + LAST_UUID_OFFSET);
    }

    /**
     * Time of request; recommended to use timestamp as number of nanoseconds since epoch (Jan 1, 1970)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * Sequence number of the first business message requested. This should not be greater than the latest sequence number from CME
     *
     * @return the value
     */
    public long fromSeqNo() {
        return Codec.getIntLE(buffer, offset + FROM_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Count of business messages requested
     *
     * @return the value
     */
    public int msgCount() {
        return Codec.getShortLE(buffer, offset + MSG_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value, or null when the protocol declares none for {@link #splitMsgRaw()}
     */
    public SplitMsg splitMsg() {
        return SplitMsg.get(splitMsgRaw());
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value as it was sent
     */
    public short splitMsgRaw() {
        return (short) (buffer.getByte(offset + SPLIT_MSG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", lastUuid=").append(Long.toUnsignedString(lastUuid()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        builder.append(", fromSeqNo=").append(fromSeqNo());
        builder.append(", msgCount=").append(msgCount());
        SplitMsg splitMsg = splitMsg();
        if (splitMsg == null) {
            builder.append(", splitMsg=").append(splitMsgRaw());
        }
        else {
            builder.append(", splitMsg=").append(splitMsg.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
