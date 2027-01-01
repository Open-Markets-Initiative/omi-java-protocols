package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.BlockedByBreachIndicator;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.IocAttribution;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.RiskAckType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.RiskActionOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.RiskControl;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.RiskControlStatus;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ThrottleIndicator;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the RiskControlAcknowledgmentMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * RiskControlAcknowledgmentMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RiskControlAcknowledgmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Risk Control Acknowledgment Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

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
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #customGroupIdOptional()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OPTIONAL_OFFSET = 24;

    /**
     * Where {@link #riskAckType()} starts, from the message's start.
     */
    public static final int RISK_ACK_TYPE_OFFSET = 26;

    /**
     * Where {@link #riskControlStatus()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_STATUS_OFFSET = 27;

    /**
     * Where {@link #riskControl()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_OFFSET = 28;

    /**
     * Where {@link #riskActionOptional()} starts, from the message's start.
     */
    public static final int RISK_ACTION_OPTIONAL_OFFSET = 29;

    /**
     * Where {@link #timeLimit()} starts, from the message's start.
     */
    public static final int TIME_LIMIT_OFFSET = 30;

    /**
     * Where {@link #percentageLimit()} starts, from the message's start.
     */
    public static final int PERCENTAGE_LIMIT_OFFSET = 38;

    /**
     * Where {@link #countLimit()} starts, from the message's start.
     */
    public static final int COUNT_LIMIT_OFFSET = 42;

    /**
     * Where {@link #iocAttribution()} starts, from the message's start.
     */
    public static final int IOC_ATTRIBUTION_OFFSET = 46;

    /**
     * Where {@link #blockedByBreachIndicator()} starts, from the message's start.
     */
    public static final int BLOCKED_BY_BREACH_INDICATOR_OFFSET = 47;

    /**
     * Where {@link #custCapacityWeight()} starts, from the message's start.
     */
    public static final int CUST_CAPACITY_WEIGHT_OFFSET = 48;

    /**
     * Where {@link #throttleIndicator()} starts, from the message's start.
     */
    public static final int THROTTLE_INDICATOR_OFFSET = 49;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RiskControlAcknowledgmentMessage() {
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
     * clOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * customGroupId
     *
     * @return the value
     */
    public int customGroupIdOptional() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * riskAckType
     *
     * @return the value, or null when the protocol declares none for {@link #riskAckTypeRaw()}
     */
    public RiskAckType riskAckType() {
        return RiskAckType.get(riskAckTypeRaw());
    }

    /**
     * riskAckType
     *
     * @return the value as it was sent
     */
    public byte riskAckTypeRaw() {
        return buffer.getByte(offset + RISK_ACK_TYPE_OFFSET);
    }

    /**
     * riskControlStatus
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlStatusRaw()}
     */
    public RiskControlStatus riskControlStatus() {
        return RiskControlStatus.get(riskControlStatusRaw());
    }

    /**
     * riskControlStatus
     *
     * @return the value as it was sent
     */
    public byte riskControlStatusRaw() {
        return buffer.getByte(offset + RISK_CONTROL_STATUS_OFFSET);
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
     * @return the value, or null when the protocol declares none for {@link #riskActionOptionalRaw()}
     */
    public RiskActionOptional riskActionOptional() {
        return RiskActionOptional.get(riskActionOptionalRaw());
    }

    /**
     * riskAction
     *
     * @return the value as it was sent
     */
    public byte riskActionOptionalRaw() {
        return buffer.getByte(offset + RISK_ACTION_OPTIONAL_OFFSET);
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
     * blockedByBreachIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #blockedByBreachIndicatorRaw()}
     */
    public BlockedByBreachIndicator blockedByBreachIndicator() {
        return BlockedByBreachIndicator.get(blockedByBreachIndicatorRaw());
    }

    /**
     * blockedByBreachIndicator
     *
     * @return the value as it was sent
     */
    public byte blockedByBreachIndicatorRaw() {
        return buffer.getByte(offset + BLOCKED_BY_BREACH_INDICATOR_OFFSET);
    }

    /**
     * custCapacityWeight
     *
     * @return the value
     */
    public short custCapacityWeight() {
        return (short) (buffer.getByte(offset + CUST_CAPACITY_WEIGHT_OFFSET) & 0xFF);
    }

    /**
     * throttleIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #throttleIndicatorRaw()}
     */
    public ThrottleIndicator throttleIndicator() {
        return ThrottleIndicator.get(throttleIndicatorRaw());
    }

    /**
     * throttleIndicator
     *
     * @return the value as it was sent
     */
    public byte throttleIndicatorRaw() {
        return buffer.getByte(offset + THROTTLE_INDICATOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", underlyingIdOptional=").append(underlyingIdOptional());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", customGroupIdOptional=").append(customGroupIdOptional());
        RiskAckType riskAckType = riskAckType();
        if (riskAckType == null) {
            builder.append(", riskAckType=").append(riskAckTypeRaw());
        }
        else {
            builder.append(", riskAckType=").append(riskAckType.name());
        }
        RiskControlStatus riskControlStatus = riskControlStatus();
        if (riskControlStatus == null) {
            builder.append(", riskControlStatus=").append(riskControlStatusRaw());
        }
        else {
            builder.append(", riskControlStatus=").append(riskControlStatus.name());
        }
        RiskControl riskControl = riskControl();
        if (riskControl == null) {
            builder.append(", riskControl=").append(riskControlRaw());
        }
        else {
            builder.append(", riskControl=").append(riskControl.name());
        }
        RiskActionOptional riskActionOptional = riskActionOptional();
        if (riskActionOptional == null) {
            builder.append(", riskActionOptional=").append(riskActionOptionalRaw());
        }
        else {
            builder.append(", riskActionOptional=").append(riskActionOptional.name());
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
        BlockedByBreachIndicator blockedByBreachIndicator = blockedByBreachIndicator();
        if (blockedByBreachIndicator == null) {
            builder.append(", blockedByBreachIndicator=").append(blockedByBreachIndicatorRaw());
        }
        else {
            builder.append(", blockedByBreachIndicator=").append(blockedByBreachIndicator.name());
        }
        builder.append(", custCapacityWeight=").append(custCapacityWeight());
        ThrottleIndicator throttleIndicator = throttleIndicator();
        if (throttleIndicator == null) {
            builder.append(", throttleIndicator=").append(throttleIndicatorRaw());
        }
        else {
            builder.append(", throttleIndicator=").append(throttleIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
