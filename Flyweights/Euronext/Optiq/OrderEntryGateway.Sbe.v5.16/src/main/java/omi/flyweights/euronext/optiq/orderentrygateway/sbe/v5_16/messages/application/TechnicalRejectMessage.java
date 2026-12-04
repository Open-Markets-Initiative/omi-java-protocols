package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Message;

/**
 * Represents the TechnicalRejectMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * TechnicalRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TechnicalRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Technical Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #rejectedClientMessageSequenceNumber()} starts, from the message's start.
     */
    public static final int REJECTED_CLIENT_MESSAGE_SEQUENCE_NUMBER_OFFSET = 8;

    /**
     * Where {@link #rejectedMessage()} starts, from the message's start.
     */
    public static final int REJECTED_MESSAGE_OFFSET = 12;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 13;

    /**
     * Where {@link #rejectedMessageId()} starts, from the message's start.
     */
    public static final int REJECTED_MESSAGE_ID_OFFSET = 15;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TechnicalRejectMessage() {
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
     * oEGOUTToMember
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * rejectedClientMessageSequenceNumber
     *
     * @return the value
     */
    public long rejectedClientMessageSequenceNumber() {
        return Codec.getIntLE(buffer, offset + REJECTED_CLIENT_MESSAGE_SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * rejectedMessage
     *
     * @return the value
     */
    public short rejectedMessage() {
        return (short) (buffer.getByte(offset + REJECTED_MESSAGE_OFFSET) & 0xFF);
    }

    /**
     * errorCode
     *
     * @return the value
     */
    public int errorCode() {
        return Codec.getShortLE(buffer, offset + ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * rejectedMessageID
     *
     * @return the value
     */
    public int rejectedMessageId() {
        return Codec.getShortLE(buffer, offset + REJECTED_MESSAGE_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("oegOutToMemberOptional=").append(Long.toUnsignedString(oegOutToMemberOptional()));
        builder.append(", rejectedClientMessageSequenceNumber=").append(rejectedClientMessageSequenceNumber());
        builder.append(", rejectedMessage=").append(rejectedMessage());
        builder.append(", errorCode=").append(errorCode());
        builder.append(", rejectedMessageId=").append(rejectedMessageId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
