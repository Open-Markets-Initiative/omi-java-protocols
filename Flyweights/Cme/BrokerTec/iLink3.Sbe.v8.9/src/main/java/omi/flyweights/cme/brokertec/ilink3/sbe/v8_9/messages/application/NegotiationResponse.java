package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.FaultToleranceIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the NegotiationResponse message from the iLink3 protocol.
 *
 * <p>
 * The Negotiation Response message is sent when a Negotiate message from the customer is accepted by CME.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NegotiationResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Negotiation Response";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 0;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 8;

    /**
     * Where {@link #secretKeySecureIdExpiration()} starts, from the message's start.
     */
    public static final int SECRET_KEY_SECURE_ID_EXPIRATION_OFFSET = 16;

    /**
     * Where {@link #faultToleranceIndicator()} starts, from the message's start.
     */
    public static final int FAULT_TOLERANCE_INDICATOR_OFFSET = 18;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 19;

    /**
     * Where {@link #previousSeqNo()} starts, from the message's start.
     */
    public static final int PREVIOUS_SEQ_NO_OFFSET = 20;

    /**
     * Where {@link #previousUuid()} starts, from the message's start.
     */
    public static final int PREVIOUS_UUID_OFFSET = 24;

    /**
     * Where {@link #environmentIndicator()} starts, from the message's start.
     */
    public static final int ENVIRONMENT_INDICATOR_OFFSET = 32;

    /**
     * Where {@link #credentialsCredentialsLength()} starts, from the message's start.
     */
    public static final int CREDENTIALS_CREDENTIALS_LENGTH_OFFSET = 33;

    /**
     * Where {@link #credentialsData()} starts, from the message's start.
     */
    public static final int CREDENTIALS_DATA_OFFSET = 35;

    private final UnsafeBuffer credentialsDataView = new UnsafeBuffer(new byte[0]);

    private int credentialsDataStart;

    private int credentialsDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NegotiationResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = CREDENTIALS_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = credentialsCredentialsLength();
        if (count < 0) {
            throw new DecodeException("Negotiation Response states a Credentials Data of " + count + " bytes");
        }
        credentialsDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        credentialsDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Provides customers with the information of the type of environment they are connecting to
     *
     * @return the value
     */
    public short environmentIndicator() {
        return (short) (buffer.getByte(offset + ENVIRONMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Length Field
     *
     * @return the value
     */
    public int credentialsCredentialsLength() {
        return Codec.getShortLE(buffer, offset + CREDENTIALS_CREDENTIALS_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Variable Length Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer credentialsData() {
        credentialsDataView.wrap(buffer, offset + CREDENTIALS_DATA_OFFSET, credentialsDataEnd - credentialsDataStart);
        return credentialsDataView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", requestTimestamp=").append(requestTimestamp());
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
        builder.append(", previousSeqNo=").append(previousSeqNo());
        builder.append(", previousUuid=").append(Long.toUnsignedString(previousUuid()));
        builder.append(", environmentIndicator=").append(environmentIndicator());
        builder.append(", credentialsCredentialsLength=").append(credentialsCredentialsLength());
        builder.append(", credentialsData=").append('[').append(credentialsData().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
