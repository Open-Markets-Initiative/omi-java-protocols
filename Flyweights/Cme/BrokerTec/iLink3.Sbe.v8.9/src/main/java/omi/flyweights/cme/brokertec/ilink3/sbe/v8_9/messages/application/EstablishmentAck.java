package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.FaultToleranceIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;

/**
 * Represents the EstablishmentAck message from the iLink3 protocol.
 *
 * <p>
 * The Establishment Acknowledgment message is sent when an Establish message from a customer is accepted by CME.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishmentAck extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establishment Ack";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 0;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 8;

    /**
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 16;

    /**
     * Where {@link #previousSeqNo()} starts, from the message's start.
     */
    public static final int PREVIOUS_SEQ_NO_OFFSET = 20;

    /**
     * Where {@link #previousUuid()} starts, from the message's start.
     */
    public static final int PREVIOUS_UUID_OFFSET = 24;

    /**
     * Where {@link #keepAliveInterval()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_INTERVAL_OFFSET = 32;

    /**
     * Where {@link #secretKeySecureIdExpiration()} starts, from the message's start.
     */
    public static final int SECRET_KEY_SECURE_ID_EXPIRATION_OFFSET = 34;

    /**
     * Where {@link #faultToleranceIndicator()} starts, from the message's start.
     */
    public static final int FAULT_TOLERANCE_INDICATOR_OFFSET = 36;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 37;

    /**
     * Where {@link #environmentIndicator()} starts, from the message's start.
     */
    public static final int ENVIRONMENT_INDICATOR_OFFSET = 38;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishmentAck() {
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
     * Refers to the SeqNum sent in the previous message before this one from CME
     *
     * @return the value
     */
    public long previousSeqNo() {
        return Codec.getIntLE(buffer, offset + PREVIOUS_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Refers to the UUID sent in the previous message before this one from CME
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long previousUuid() {
        return Codec.getLongLE(buffer, offset + PREVIOUS_UUID_OFFSET);
    }

    /**
     * The longest time in milliseconds the customer or CME could remain silent before sending a keep alive message
     *
     * @return the value
     */
    public int keepAliveInterval() {
        return Codec.getShortLE(buffer, offset + KEEP_ALIVE_INTERVAL_OFFSET) & 0xFFFF;
    }

    /**
     * This indicates in how many days the HMAC secret key will expire
     *
     * @return the value
     */
    public int secretKeySecureIdExpiration() {
        return Codec.getShortLE(buffer, offset + SECRET_KEY_SECURE_ID_EXPIRATION_OFFSET) & 0xFFFF;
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
        builder.append("uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
        builder.append(", nextSeqNo=").append(nextSeqNo());
        builder.append(", previousSeqNo=").append(previousSeqNo());
        builder.append(", previousUuid=").append(Long.toUnsignedString(previousUuid()));
        builder.append(", keepAliveInterval=").append(keepAliveInterval());
        builder.append(", secretKeySecureIdExpiration=").append(secretKeySecureIdExpiration());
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
