package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.messages.application;

import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.enums.RiskResetResult;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Codec;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Flyweight;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Message;
import omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.TextView;

/**
 * Represents the ResetRiskAcknowledgementEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Sent in response to every Reset Risk message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResetRiskAcknowledgementEuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reset Risk Acknowledgement Eu Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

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

    private final TextView riskStatusIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResetRiskAcknowledgementEuEquitiesV() {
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
     * Total number of messages received by the order handler which have not yet been acknowledged by the matching engine
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier for a Reset Risk request, returned on the Reset Risk Acknowledgement
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView riskStatusId() {
        return riskStatusIdView.wrap(buffer, offset + RISK_STATUS_ID_OFFSET);
    }

    /**
     * Result of a Reset Risk request
     *
     * @return the value, or null when the protocol declares none for {@link #riskResetResultRaw()}
     */
    public RiskResetResult riskResetResult() {
        return RiskResetResult.get(riskResetResultRaw());
    }

    /**
     * Result of a Reset Risk request
     *
     * @return the value as it was sent
     */
    public char riskResetResultRaw() {
        return (char) (buffer.getByte(offset + RISK_RESET_RESULT_OFFSET) & 0xFF);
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
