package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.FaultToleranceIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the EstablishmentReject message from the iLink3 protocol.
 *
 * <p>
 * The Establishment Reject message is sent when an Establish message from the customer is rejected by CME.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishmentReject extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establishment Reject";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 48;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 56;

    /**
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 64;

    /**
     * Where {@link #errorCodes()} starts, from the message's start.
     */
    public static final int ERROR_CODES_OFFSET = 68;

    /**
     * Where {@link #faultToleranceIndicator()} starts, from the message's start.
     */
    public static final int FAULT_TOLERANCE_INDICATOR_OFFSET = 70;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 71;

    /**
     * Where {@link #environmentIndicator()} starts, from the message's start.
     */
    public static final int ENVIRONMENT_INDICATOR_OFFSET = 72;

    private final TextView reasonView = new TextView(48, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishmentReject() {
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
     * Reject reason details
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reason() {
        return reasonView.wrap(buffer, offset + REASON_OFFSET);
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
     * Time of request; recommended to use timestamp as number of nanoseconds since epoch (Jan 1, 1970)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * Next expected message sequence number
     *
     * @return the value
     */
    public long nextSeqNo() {
        return Codec.getIntLE(buffer, offset + NEXT_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Error code for reject reason
     *
     * @return the value
     */
    public int errorCodes() {
        return Codec.getShortLE(buffer, offset + ERROR_CODES_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates whether the connection is primary or backup
     *
     * @return the value, or null when the protocol declares none for {@link #faultToleranceIndicatorRaw()}
     */
    public FaultToleranceIndicator faultToleranceIndicator() {
        return FaultToleranceIndicator.get(faultToleranceIndicatorRaw());
    }

    /**
     * Indicates whether the connection is primary or backup
     *
     * @return the value as it was sent
     */
    public short faultToleranceIndicatorRaw() {
        return (short) (buffer.getByte(offset + FAULT_TOLERANCE_INDICATOR_OFFSET) & 0xFF);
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

    /**
     * Provides customers with the information of the type of environment they are connecting to
     *
     * @return the value
     */
    public short environmentIndicator() {
        return (short) (buffer.getByte(offset + ENVIRONMENT_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reason=").append(reason());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        builder.append(", nextSeqNo=").append(nextSeqNo());
        builder.append(", errorCodes=").append(errorCodes());
        FaultToleranceIndicator faultToleranceIndicator = faultToleranceIndicator();
        if (faultToleranceIndicator == null) {
            builder.append(", faultToleranceIndicator=").append(faultToleranceIndicatorRaw());
        }
        else {
            builder.append(", faultToleranceIndicator=").append(faultToleranceIndicator.name());
        }
        SplitMsg splitMsg = splitMsg();
        if (splitMsg == null) {
            builder.append(", splitMsg=").append(splitMsgRaw());
        }
        else {
            builder.append(", splitMsg=").append(splitMsg.name());
        }
        builder.append(", environmentIndicator=").append(environmentIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
