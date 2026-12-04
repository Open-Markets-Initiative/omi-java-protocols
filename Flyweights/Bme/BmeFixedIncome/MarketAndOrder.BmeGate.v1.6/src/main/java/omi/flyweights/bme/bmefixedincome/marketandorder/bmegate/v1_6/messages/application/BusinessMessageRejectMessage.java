package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.BusinessRejectReason;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the BusinessMessageRejectMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * It may be sent by the server to inform about the rejection of a supported message that is syntactically correct in an unsupported situation
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BusinessMessageRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Business Message Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 4;

    /**
     * Where {@link #refMsgType()} starts, from the message's start.
     */
    public static final int REF_MSG_TYPE_OFFSET = 12;

    /**
     * Where {@link #businessRejectReason()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REASON_OFFSET = 13;

    /**
     * Where {@link #textC()} starts, from the message's start.
     */
    public static final int TEXT_C_OFFSET = 14;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 79;

    private final TextView textCView = new TextView(65, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BusinessMessageRejectMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Type of message responded to
     *
     * @return the value
     */
    public short refMsgType() {
        return (short) (buffer.getByte(offset + REF_MSG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Reason for rejection
     *
     * @return the value, or null when the protocol declares none for {@link #businessRejectReasonRaw()}
     */
    public BusinessRejectReason businessRejectReason() {
        return BusinessRejectReason.get(businessRejectReasonRaw());
    }

    /**
     * Reason for rejection
     *
     * @return the value as it was sent
     */
    public short businessRejectReasonRaw() {
        return (short) (buffer.getByte(offset + BUSINESS_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Explanation of rejection. When BusinessRejectReason = 31, the first two characters of this string will contain the specific sponsored access reject code as specified in "Sponsored Access User Manual"
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView textC() {
        return textCView.wrap(buffer, offset + TEXT_C_OFFSET);
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", refMsgType=").append(refMsgType());
        BusinessRejectReason businessRejectReason = businessRejectReason();
        if (businessRejectReason == null) {
            builder.append(", businessRejectReason=").append(businessRejectReasonRaw());
        }
        else {
            builder.append(", businessRejectReason=").append(businessRejectReason.name());
        }
        builder.append(", textC=").append(textC());
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
