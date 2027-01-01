package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.RiskAction;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.RiskControl;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the RiskActionRequestMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * RiskActionRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RiskActionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Risk Action Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #underlyingIdOptional()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #marketParticipantIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #riskControl()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_OFFSET = 16;

    /**
     * Where {@link #riskAction()} starts, from the message's start.
     */
    public static final int RISK_ACTION_OFFSET = 17;

    /**
     * Where {@link #customGroupIdOptional()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OPTIONAL_OFFSET = 18;

    private final TextView marketParticipantIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RiskActionRequestMessage() {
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
    public TextView marketParticipantIdOptional() {
        return marketParticipantIdOptionalView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * clOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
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
     * riskAction
     *
     * @return the value, or null when the protocol declares none for {@link #riskActionRaw()}
     */
    public RiskAction riskAction() {
        return RiskAction.get(riskActionRaw());
    }

    /**
     * riskAction
     *
     * @return the value as it was sent
     */
    public byte riskActionRaw() {
        return buffer.getByte(offset + RISK_ACTION_OFFSET);
    }

    /**
     * customGroupId
     *
     * @return the value
     */
    public int customGroupIdOptional() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OPTIONAL_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("underlyingIdOptional=").append(underlyingIdOptional());
        builder.append(", marketParticipantIdOptional=").append(marketParticipantIdOptional());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        RiskControl riskControl = riskControl();
        if (riskControl == null) {
            builder.append(", riskControl=").append(riskControlRaw());
        }
        else {
            builder.append(", riskControl=").append(riskControl.name());
        }
        RiskAction riskAction = riskAction();
        if (riskAction == null) {
            builder.append(", riskAction=").append(riskActionRaw());
        }
        else {
            builder.append(", riskAction=").append(riskAction.name());
        }
        builder.append(", customGroupIdOptional=").append(customGroupIdOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
