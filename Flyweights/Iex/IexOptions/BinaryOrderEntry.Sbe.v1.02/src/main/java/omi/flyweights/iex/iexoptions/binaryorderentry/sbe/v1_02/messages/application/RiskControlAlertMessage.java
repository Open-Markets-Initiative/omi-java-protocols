package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.NotificationReason;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.RiskControl;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.TextView;

/**
 * Represents the RiskControlAlertMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * RiskControlAlertMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RiskControlAlertMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Risk Control Alert Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #underlyingIdOptional()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 12;

    /**
     * Where {@link #riskControl()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_OFFSET = 16;

    /**
     * Where {@link #timeLimit()} starts, from the message's start.
     */
    public static final int TIME_LIMIT_OFFSET = 17;

    /**
     * Where {@link #percentageLimit()} starts, from the message's start.
     */
    public static final int PERCENTAGE_LIMIT_OFFSET = 25;

    /**
     * Where {@link #countLimit()} starts, from the message's start.
     */
    public static final int COUNT_LIMIT_OFFSET = 29;

    /**
     * Where {@link #notificationReason()} starts, from the message's start.
     */
    public static final int NOTIFICATION_REASON_OFFSET = 33;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RiskControlAlertMessage() {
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * underlyingId
     *
     * @return the value
     */
    public long underlyingIdOptional() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantId() {
        return marketParticipantIdView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * riskControl
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlRaw()}
     */
    public RiskControl riskControl() {
        return RiskControl.get(riskControlRaw());
    }

    /**
     * riskControl
     *
     * @return the value as it was sent
     */
    public byte riskControlRaw() {
        return buffer.getByte(offset + RISK_CONTROL_OFFSET);
    }

    /**
     * timeLimit
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timeLimit() {
        return Codec.getLongLE(buffer, offset + TIME_LIMIT_OFFSET);
    }

    /**
     * percentageLimit
     *
     * @return the value
     */
    public long percentageLimit() {
        return Codec.getIntLE(buffer, offset + PERCENTAGE_LIMIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * countLimit
     *
     * @return the value
     */
    public long countLimit() {
        return Codec.getIntLE(buffer, offset + COUNT_LIMIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * notificationReason
     *
     * @return the value, or null when the protocol declares none for {@link #notificationReasonRaw()}
     */
    public NotificationReason notificationReason() {
        return NotificationReason.get(notificationReasonRaw());
    }

    /**
     * notificationReason
     *
     * @return the value as it was sent
     */
    public byte notificationReasonRaw() {
        return buffer.getByte(offset + NOTIFICATION_REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", underlyingIdOptional=").append(underlyingIdOptional());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        RiskControl riskControl = riskControl();
        if (riskControl == null) {
            builder.append(", riskControl=").append(riskControlRaw());
        }
        else {
            builder.append(", riskControl=").append(riskControl.name());
        }
        builder.append(", timeLimit=").append(Long.toUnsignedString(timeLimit()));
        builder.append(", percentageLimit=").append(percentageLimit());
        builder.append(", countLimit=").append(countLimit());
        NotificationReason notificationReason = notificationReason();
        if (notificationReason == null) {
            builder.append(", notificationReason=").append(notificationReasonRaw());
        }
        else {
            builder.append(", notificationReason=").append(notificationReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
