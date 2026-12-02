package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.enums.RiskResetResult;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the ResetRiskAcknowledgement message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Response to a Reset Risk request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResetRiskAcknowledgement extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reset Risk Acknowledgement";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #riskStatusId()} starts, from the message's start.
     */
    public static final int RISK_STATUS_ID_OFFSET = 0;

    /**
     * Where {@link #riskResetResult()} starts, from the message's start.
     */
    public static final int RISK_RESET_RESULT_OFFSET = 16;

    /**
     * Where {@link #requestReceivedTime()} starts, from the message's start.
     */
    public static final int REQUEST_RECEIVED_TIME_OFFSET = 17;

    private final TextView riskStatusIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResetRiskAcknowledgement() {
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
     * Unique identifier for this Reset Risk request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskStatusId() {
        return riskStatusIdView.wrap(buffer, offset + RISK_STATUS_ID_OFFSET);
    }

    /**
     * Result of risk rest
     *
     * @return the value, or null when the protocol declares none for {@link #riskResetResultRaw()}
     */
    public RiskResetResult riskResetResult() {
        return RiskResetResult.get(riskResetResultRaw());
    }

    /**
     * Result of risk rest
     *
     * @return the value as it was sent
     */
    public char riskResetResultRaw() {
        return (char) (buffer.getByte(offset + RISK_RESET_RESULT_OFFSET) & 0xFF);
    }

    /**
     * The earliest timestamp, populated with nanosecond precision, recorded by CFE of the corresponding inbound message being acknowledged
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestReceivedTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_RECEIVED_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("riskStatusId=").append(riskStatusId());
        RiskResetResult riskResetResult = riskResetResult();
        if (riskResetResult == null) {
            builder.append(", riskResetResult=").append(riskResetResultRaw());
        }
        else {
            builder.append(", riskResetResult=").append(riskResetResult.name());
        }
        builder.append(", requestReceivedTime=").append(requestReceivedTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
