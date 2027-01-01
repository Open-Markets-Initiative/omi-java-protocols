package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.enums.RuleType;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.Codec;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.Flyweight;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.Message;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.TextView;

/**
 * Represents the PassiveRiskThresholdNotificationMessage message from the RiskControl protocol.
 *
 * <p>
 * PassiveRiskThresholdNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PassiveRiskThresholdNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Passive Risk Threshold Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #underlierOptional()} starts, from the message's start.
     */
    public static final int UNDERLIER_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #efidOptional()} starts, from the message's start.
     */
    public static final int EFID_OPTIONAL_OFFSET = 6;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 10;

    /**
     * Where {@link #ruleType()} starts, from the message's start.
     */
    public static final int RULE_TYPE_OFFSET = 12;

    /**
     * Where {@link #latestPercentage()} starts, from the message's start.
     */
    public static final int LATEST_PERCENTAGE_OFFSET = 13;

    /**
     * Where {@link #breachIdOptional()} starts, from the message's start.
     */
    public static final int BREACH_ID_OPTIONAL_OFFSET = 14;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 22;

    private final TextView underlierOptionalView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView efidOptionalView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PassiveRiskThresholdNotificationMessage() {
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
     * Underlier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlierOptional() {
        return underlierOptionalView.wrap(buffer, offset + UNDERLIER_OPTIONAL_OFFSET);
    }

    /**
     * Underlier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlierOptionalRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLIER_OPTIONAL_OFFSET);
    }

    /**
     * EFID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView efidOptional() {
        return efidOptionalView.wrap(buffer, offset + EFID_OPTIONAL_OFFSET);
    }

    /**
     * EFID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long efidOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + EFID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * RiskGroupID
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortBE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * RuleType
     *
     * @return the value, or null when the protocol declares none for {@link #ruleTypeRaw()}
     */
    public RuleType ruleType() {
        return RuleType.get(ruleTypeRaw());
    }

    /**
     * RuleType
     *
     * @return the value as it was sent
     */
    public short ruleTypeRaw() {
        return (short) (buffer.getByte(offset + RULE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * LatestPercentage
     *
     * @return the value
     */
    public short latestPercentage() {
        return (short) (buffer.getByte(offset + LATEST_PERCENTAGE_OFFSET) & 0xFF);
    }

    /**
     * BreachID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long breachIdOptional() {
        return Codec.getLongBE(buffer, offset + BREACH_ID_OPTIONAL_OFFSET);
    }

    /**
     * TransactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("underlierOptional=").append(underlierOptional());
        builder.append(", efidOptional=").append(efidOptional());
        builder.append(", riskGroupId=").append(riskGroupId());
        RuleType ruleType = ruleType();
        if (ruleType == null) {
            builder.append(", ruleType=").append(ruleTypeRaw());
        }
        else {
            builder.append(", ruleType=").append(ruleType.name());
        }
        builder.append(", latestPercentage=").append(latestPercentage());
        builder.append(", breachIdOptional=").append(Long.toUnsignedString(breachIdOptional()));
        builder.append(", transactTime=").append(transactTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
