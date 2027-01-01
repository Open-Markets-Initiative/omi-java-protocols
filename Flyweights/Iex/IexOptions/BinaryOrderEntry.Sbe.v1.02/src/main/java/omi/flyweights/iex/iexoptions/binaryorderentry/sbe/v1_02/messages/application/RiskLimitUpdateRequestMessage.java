package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.IocAttribution;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.RiskControlOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.RiskControlStatusOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.TextView;

/**
 * Represents the RiskLimitUpdateRequestMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * RiskLimitUpdateRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RiskLimitUpdateRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Risk Limit Update Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #underlyingIdOptional()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #riskControlOptional()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #riskControlStatusOptional()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_STATUS_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #timeLimit()} starts, from the message's start.
     */
    public static final int TIME_LIMIT_OFFSET = 18;

    /**
     * Where {@link #percentageLimit()} starts, from the message's start.
     */
    public static final int PERCENTAGE_LIMIT_OFFSET = 26;

    /**
     * Where {@link #countLimit()} starts, from the message's start.
     */
    public static final int COUNT_LIMIT_OFFSET = 30;

    /**
     * Where {@link #iocAttribution()} starts, from the message's start.
     */
    public static final int IOC_ATTRIBUTION_OFFSET = 34;

    /**
     * Where {@link #custCapacityWeightOptional()} starts, from the message's start.
     */
    public static final int CUST_CAPACITY_WEIGHT_OPTIONAL_OFFSET = 35;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RiskLimitUpdateRequestMessage() {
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
     * @return the value, or null when the protocol declares none for {@link #riskControlOptionalRaw()}
     */
    public RiskControlOptional riskControlOptional() {
        return RiskControlOptional.get(riskControlOptionalRaw());
    }

    /**
     * riskControl
     *
     * @return the value as it was sent
     */
    public byte riskControlOptionalRaw() {
        return buffer.getByte(offset + RISK_CONTROL_OPTIONAL_OFFSET);
    }

    /**
     * riskControlStatus
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlStatusOptionalRaw()}
     */
    public RiskControlStatusOptional riskControlStatusOptional() {
        return RiskControlStatusOptional.get(riskControlStatusOptionalRaw());
    }

    /**
     * riskControlStatus
     *
     * @return the value as it was sent
     */
    public byte riskControlStatusOptionalRaw() {
        return buffer.getByte(offset + RISK_CONTROL_STATUS_OPTIONAL_OFFSET);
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
     * iocAttribution
     *
     * @return the value, or null when the protocol declares none for {@link #iocAttributionRaw()}
     */
    public IocAttribution iocAttribution() {
        return IocAttribution.get(iocAttributionRaw());
    }

    /**
     * iocAttribution
     *
     * @return the value as it was sent
     */
    public byte iocAttributionRaw() {
        return buffer.getByte(offset + IOC_ATTRIBUTION_OFFSET);
    }

    /**
     * custCapacityWeight
     *
     * @return the value
     */
    public short custCapacityWeightOptional() {
        return (short) (buffer.getByte(offset + CUST_CAPACITY_WEIGHT_OPTIONAL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("underlyingIdOptional=").append(underlyingIdOptional());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        RiskControlOptional riskControlOptional = riskControlOptional();
        if (riskControlOptional == null) {
            builder.append(", riskControlOptional=").append(riskControlOptionalRaw());
        }
        else {
            builder.append(", riskControlOptional=").append(riskControlOptional.name());
        }
        RiskControlStatusOptional riskControlStatusOptional = riskControlStatusOptional();
        if (riskControlStatusOptional == null) {
            builder.append(", riskControlStatusOptional=").append(riskControlStatusOptionalRaw());
        }
        else {
            builder.append(", riskControlStatusOptional=").append(riskControlStatusOptional.name());
        }
        builder.append(", timeLimit=").append(Long.toUnsignedString(timeLimit()));
        builder.append(", percentageLimit=").append(percentageLimit());
        builder.append(", countLimit=").append(countLimit());
        IocAttribution iocAttribution = iocAttribution();
        if (iocAttribution == null) {
            builder.append(", iocAttribution=").append(iocAttributionRaw());
        }
        else {
            builder.append(", iocAttribution=").append(iocAttribution.name());
        }
        builder.append(", custCapacityWeightOptional=").append(custCapacityWeightOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
