package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums.RiskResetResult;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.types.TextView;

/**
 * Represents the ResetRiskAcknowledgementMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Response to a Reset Risk message request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResetRiskAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reset Risk Acknowledgement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #riskStatusId()} starts, from the message's start.
     */
    public static final int RISK_STATUS_ID_OFFSET = 2;

    /**
     * Where {@link #riskResetResult()} starts, from the message's start.
     */
    public static final int RISK_RESET_RESULT_OFFSET = 18;

    /**
     * Where {@link #requestReceivedTime()} starts, from the message's start.
     */
    public static final int REQUEST_RECEIVED_TIME_OFFSET = 19;

    private final TextView riskStatusIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResetRiskAcknowledgementMessage() {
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
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * User defined identifier of a Reset Risk message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskStatusId() {
        return riskStatusIdView.wrap(buffer, offset + RISK_STATUS_ID_OFFSET);
    }

    /**
     * &lt;space&gt; = Ignored; exceeds 1 reset per 100 milliseconds
     *
     * @return the value, or null when the protocol declares none for {@link #riskResetResultRaw()}
     */
    public RiskResetResult riskResetResult() {
        return RiskResetResult.get(riskResetResultRaw());
    }

    /**
     * &lt;space&gt; = Ignored; exceeds 1 reset per 100 milliseconds
     *
     * @return the value as it was sent
     */
    public char riskResetResultRaw() {
        return (char) (buffer.getByte(offset + RISK_RESET_RESULT_OFFSET) & 0xFF);
    }

    /**
     * A hardware timestamp, populated with nanosecond precision, that
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestReceivedTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_RECEIVED_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", riskStatusId=").append(riskStatusId());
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
