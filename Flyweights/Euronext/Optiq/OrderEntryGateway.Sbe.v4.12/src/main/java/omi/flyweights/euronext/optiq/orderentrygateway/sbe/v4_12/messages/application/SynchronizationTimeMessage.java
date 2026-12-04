package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_12.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_12.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_12.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_12.types.Message;

/**
 * Represents the SynchronizationTimeMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * SynchronizationTimeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SynchronizationTimeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Synchronization Time Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 4;

    /**
     * Where {@link #resynchronizationId()} starts, from the message's start.
     */
    public static final int RESYNCHRONIZATION_ID_OFFSET = 12;

    /**
     * Where {@link #lastBookInTime()} starts, from the message's start.
     */
    public static final int LAST_BOOK_IN_TIME_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SynchronizationTimeMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * oEGOUTToMember
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * resynchronizationID
     *
     * @return the value
     */
    public int resynchronizationId() {
        return Codec.getShortLE(buffer, offset + RESYNCHRONIZATION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * lastBookInTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastBookInTime() {
        return Codec.getLongLE(buffer, offset + LAST_BOOK_IN_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", oegOutToMemberOptional=").append(Long.toUnsignedString(oegOutToMemberOptional()));
        builder.append(", resynchronizationId=").append(resynchronizationId());
        builder.append(", lastBookInTime=").append(Long.toUnsignedString(lastBookInTime()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
