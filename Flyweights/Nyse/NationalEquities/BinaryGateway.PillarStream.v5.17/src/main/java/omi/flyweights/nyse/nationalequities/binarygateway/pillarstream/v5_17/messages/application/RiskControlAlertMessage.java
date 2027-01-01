package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.BlockedByBreachIndicator;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.BlockedByKillSwitchIndicator;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.BreachActionResponse;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.IocAttribution;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ReinstatementRequiredByOther;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ReinstatementRequiredBySelf;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskActionType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskControlType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskUserType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ThresholdBreachLevel;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the RiskControlAlertMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Provides notification of threshold or breach events, reinstatement events, and kill switch actions for firms using Pillar Risk Controls.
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
    public static final int BYTE_LENGTH = 301;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #marketMakerNul()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_NUL_OFFSET = 8;

    /**
     * Where {@link #mpsubid()} starts, from the message's start.
     */
    public static final int MPSUBID_OFFSET = 18;

    /**
     * Where {@link #clearingNumber()} starts, from the message's start.
     */
    public static final int CLEARING_NUMBER_OFFSET = 26;

    /**
     * Where {@link #riskUserCrd()} starts, from the message's start.
     */
    public static final int RISK_USER_CRD_OFFSET = 31;

    /**
     * Where {@link #riskUserType()} starts, from the message's start.
     */
    public static final int RISK_USER_TYPE_OFFSET = 35;

    /**
     * Where {@link #riskControlType()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_TYPE_OFFSET = 36;

    /**
     * Where {@link #usdLimit()} starts, from the message's start.
     */
    public static final int USD_LIMIT_OFFSET = 37;

    /**
     * Where {@link #timeLimit()} starts, from the message's start.
     */
    public static final int TIME_LIMIT_OFFSET = 45;

    /**
     * Where {@link #percentageLimit()} starts, from the message's start.
     */
    public static final int PERCENTAGE_LIMIT_OFFSET = 49;

    /**
     * Where {@link #countLimit()} starts, from the message's start.
     */
    public static final int COUNT_LIMIT_OFFSET = 53;

    /**
     * Where {@link #breachActionResponse()} starts, from the message's start.
     */
    public static final int BREACH_ACTION_RESPONSE_OFFSET = 57;

    /**
     * Where {@link #iocAttribution()} starts, from the message's start.
     */
    public static final int IOC_ATTRIBUTION_OFFSET = 58;

    /**
     * Where {@link #usdCalculation1()} starts, from the message's start.
     */
    public static final int USD_CALCULATION_1_OFFSET = 59;

    /**
     * Where {@link #usdCalculation2()} starts, from the message's start.
     */
    public static final int USD_CALCULATION_2_OFFSET = 67;

    /**
     * Where {@link #usdCalculation3()} starts, from the message's start.
     */
    public static final int USD_CALCULATION_3_OFFSET = 75;

    /**
     * Where {@link #usdCalculation4()} starts, from the message's start.
     */
    public static final int USD_CALCULATION_4_OFFSET = 83;

    /**
     * Where {@link #countCalculation()} starts, from the message's start.
     */
    public static final int COUNT_CALCULATION_OFFSET = 91;

    /**
     * Where {@link #riskActionType()} starts, from the message's start.
     */
    public static final int RISK_ACTION_TYPE_OFFSET = 95;

    /**
     * Where {@link #thresholdBreachLevel()} starts, from the message's start.
     */
    public static final int THRESHOLD_BREACH_LEVEL_OFFSET = 96;

    /**
     * Where {@link #blockedByBreachIndicator()} starts, from the message's start.
     */
    public static final int BLOCKED_BY_BREACH_INDICATOR_OFFSET = 97;

    /**
     * Where {@link #blockedByKillSwitchIndicator()} starts, from the message's start.
     */
    public static final int BLOCKED_BY_KILL_SWITCH_INDICATOR_OFFSET = 98;

    /**
     * Where {@link #reinstatementRequiredBySelf()} starts, from the message's start.
     */
    public static final int REINSTATEMENT_REQUIRED_BY_SELF_OFFSET = 99;

    /**
     * Where {@link #reinstatementRequiredByOther()} starts, from the message's start.
     */
    public static final int REINSTATEMENT_REQUIRED_BY_OTHER_OFFSET = 100;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerNulView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView mpsubidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingNumberView = new TextView(5, (byte) '\u0000', false, true);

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
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Risk Entity. Options Market Maker identifier – alphanumeric MMID associated with the specified MPID. Populate if applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMakerNul() {
        return marketMakerNulView.wrap(buffer, offset + MARKET_MAKER_NUL_OFFSET);
    }

    /**
     * Risk Entity – SubID associated with the specified MPID. Populate if applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpsubid() {
        return mpsubidView.wrap(buffer, offset + MPSUBID_OFFSET);
    }

    /**
     * Risk Entity – SubID associated with the specified MPID. Populate if applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpsubidRaw() {
        return (Codec.getIntBE(buffer, offset + MPSUBID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Reserved for future use. Risk Entity – Clearing Number associated with the specified MPID. Populate if applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingNumber() {
        return clearingNumberView.wrap(buffer, offset + CLEARING_NUMBER_OFFSET);
    }

    /**
     * Reserved for future use. Risk Entity – Clearing Number associated with the specified MPID. Populate if applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingNumberRaw() {
        return Codec.getUnsigned5BE(buffer, offset + CLEARING_NUMBER_OFFSET);
    }

    /**
     * Risk User – CRD of the firm that owns the risk control represented by this message.
     *
     * @return the value
     */
    public long riskUserCrd() {
        return Codec.getIntLE(buffer, offset + RISK_USER_CRD_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Risk User – type of firm that owns the risk control represented by this message. E = Entering Firm, C = Clearing Firm, O = Options Market Maker Firm.
     *
     * @return the value, or null when the protocol declares none for {@link #riskUserTypeRaw()}
     */
    public RiskUserType riskUserType() {
        return RiskUserType.get(riskUserTypeRaw());
    }

    /**
     * Risk User – type of firm that owns the risk control represented by this message. E = Entering Firm, C = Clearing Firm, O = Options Market Maker Firm.
     *
     * @return the value as it was sent
     */
    public char riskUserTypeRaw() {
        return (char) (buffer.getByte(offset + RISK_USER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Risk Control Type enum
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlTypeRaw()}
     */
    public RiskControlType riskControlType() {
        return RiskControlType.get(riskControlTypeRaw());
    }

    /**
     * Risk Control Type enum
     *
     * @return the value as it was sent
     */
    public short riskControlTypeRaw() {
        return (short) (buffer.getByte(offset + RISK_CONTROL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * US Dollar limit. Must be specified for RiskControlTypes: Single Order Max Notional Value; Gross Credit – Executed/Open/Open+Executed; Limit Order Price Protection – Custom Limits. For other RiskControlTypes set to 0.
     *
     * @return the value
     */
    public long usdLimit() {
        return Codec.getLongLE(buffer, offset + USD_LIMIT_OFFSET);
    }

    /**
     * Microsecond time period. Must be specified for RiskControlTypes: Activity-based Rolling Transaction/Volume/Percentage; Activity-based Global Risk Mitigation Protection; Max Duplicative Orders; Order Rate Threshold – Max Orders across All Symbols. For other RiskControlTypes set to 0.
     *
     * @return the value
     */
    public int timeLimit() {
        return Codec.getIntLE(buffer, offset + TIME_LIMIT_OFFSET);
    }

    /**
     * Percentage (%). Must be specified for RiskControlTypes: Activity-based – Percentage; Limit Order Price Protection – Custom Limits; Single Order Maximum Quantity as Percentage of Symbol ADV. For other RiskControlTypes set to 0.
     *
     * @return the value
     */
    public int percentageLimit() {
        return Codec.getIntLE(buffer, offset + PERCENTAGE_LIMIT_OFFSET);
    }

    /**
     * Count
     *
     * @return the value
     */
    public int countLimit() {
        return Codec.getIntLE(buffer, offset + COUNT_LIMIT_OFFSET);
    }

    /**
     * Action taken when a risk breach occurs.
     *
     * @return the value, or null when the protocol declares none for {@link #breachActionResponseRaw()}
     */
    public BreachActionResponse breachActionResponse() {
        return BreachActionResponse.get(breachActionResponseRaw());
    }

    /**
     * Action taken when a risk breach occurs.
     *
     * @return the value as it was sent
     */
    public short breachActionResponseRaw() {
        return (short) (buffer.getByte(offset + BREACH_ACTION_RESPONSE_OFFSET) & 0xFF);
    }

    /**
     * IOC Attribution enum
     *
     * @return the value, or null when the protocol declares none for {@link #iocAttributionRaw()}
     */
    public IocAttribution iocAttribution() {
        return IocAttribution.get(iocAttributionRaw());
    }

    /**
     * IOC Attribution enum
     *
     * @return the value as it was sent
     */
    public short iocAttributionRaw() {
        return (short) (buffer.getByte(offset + IOC_ATTRIBUTION_OFFSET) & 0xFF);
    }

    /**
     * Gross Credit calculation for open orders.
     *
     * @return the value
     */
    public long usdCalculation1() {
        return Codec.getLongLE(buffer, offset + USD_CALCULATION_1_OFFSET);
    }

    /**
     * Gross Credit calculation for auction orders.
     *
     * @return the value
     */
    public long usdCalculation2() {
        return Codec.getLongLE(buffer, offset + USD_CALCULATION_2_OFFSET);
    }

    /**
     * Gross Credit calculation for executed orders.
     *
     * @return the value
     */
    public long usdCalculation3() {
        return Codec.getLongLE(buffer, offset + USD_CALCULATION_3_OFFSET);
    }

    /**
     * Gross Credit calculation for executed auction orders.
     *
     * @return the value
     */
    public long usdCalculation4() {
        return Codec.getLongLE(buffer, offset + USD_CALCULATION_4_OFFSET);
    }

    /**
     * Current calculated count for applicable risk controls.
     *
     * @return the value
     */
    public long countCalculation() {
        return Codec.getIntLE(buffer, offset + COUNT_CALCULATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Risk action to perform, including query, kill switch actions, reinstatement, and symbol-level entity management.
     *
     * @return the value, or null when the protocol declares none for {@link #riskActionTypeRaw()}
     */
    public RiskActionType riskActionType() {
        return RiskActionType.get(riskActionTypeRaw());
    }

    /**
     * Risk action to perform, including query, kill switch actions, reinstatement, and symbol-level entity management.
     *
     * @return the value as it was sent
     */
    public short riskActionTypeRaw() {
        return (short) (buffer.getByte(offset + RISK_ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Percentage level at which the threshold breach occurred.
     *
     * @return the value, or null when the protocol declares none for {@link #thresholdBreachLevelRaw()}
     */
    public ThresholdBreachLevel thresholdBreachLevel() {
        return ThresholdBreachLevel.get(thresholdBreachLevelRaw());
    }

    /**
     * Percentage level at which the threshold breach occurred.
     *
     * @return the value as it was sent
     */
    public short thresholdBreachLevelRaw() {
        return (short) (buffer.getByte(offset + THRESHOLD_BREACH_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the entity is blocked due to a breach.
     *
     * @return the value, or null when the protocol declares none for {@link #blockedByBreachIndicatorRaw()}
     */
    public BlockedByBreachIndicator blockedByBreachIndicator() {
        return BlockedByBreachIndicator.get(blockedByBreachIndicatorRaw());
    }

    /**
     * Indicates whether the entity is blocked due to a breach.
     *
     * @return the value as it was sent
     */
    public short blockedByBreachIndicatorRaw() {
        return (short) (buffer.getByte(offset + BLOCKED_BY_BREACH_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the entity is blocked by a kill switch.
     *
     * @return the value, or null when the protocol declares none for {@link #blockedByKillSwitchIndicatorRaw()}
     */
    public BlockedByKillSwitchIndicator blockedByKillSwitchIndicator() {
        return BlockedByKillSwitchIndicator.get(blockedByKillSwitchIndicatorRaw());
    }

    /**
     * Indicates whether the entity is blocked by a kill switch.
     *
     * @return the value as it was sent
     */
    public short blockedByKillSwitchIndicatorRaw() {
        return (short) (buffer.getByte(offset + BLOCKED_BY_KILL_SWITCH_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether reinstatement approval is required from the receiving risk user.
     *
     * @return the value, or null when the protocol declares none for {@link #reinstatementRequiredBySelfRaw()}
     */
    public ReinstatementRequiredBySelf reinstatementRequiredBySelf() {
        return ReinstatementRequiredBySelf.get(reinstatementRequiredBySelfRaw());
    }

    /**
     * Indicates whether reinstatement approval is required from the receiving risk user.
     *
     * @return the value as it was sent
     */
    public short reinstatementRequiredBySelfRaw() {
        return (short) (buffer.getByte(offset + REINSTATEMENT_REQUIRED_BY_SELF_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether reinstatement approval is required from other risk users.
     *
     * @return the value, or null when the protocol declares none for {@link #reinstatementRequiredByOtherRaw()}
     */
    public ReinstatementRequiredByOther reinstatementRequiredByOther() {
        return ReinstatementRequiredByOther.get(reinstatementRequiredByOtherRaw());
    }

    /**
     * Indicates whether reinstatement approval is required from other risk users.
     *
     * @return the value as it was sent
     */
    public short reinstatementRequiredByOtherRaw() {
        return (short) (buffer.getByte(offset + REINSTATEMENT_REQUIRED_BY_OTHER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", marketMakerNul=").append(marketMakerNul());
        builder.append(", mpsubid=").append(mpsubid());
        builder.append(", clearingNumber=").append(clearingNumber());
        builder.append(", riskUserCrd=").append(riskUserCrd());
        RiskUserType riskUserType = riskUserType();
        if (riskUserType == null) {
            builder.append(", riskUserType=").append(riskUserTypeRaw());
        }
        else {
            builder.append(", riskUserType=").append(riskUserType.name());
        }
        RiskControlType riskControlType = riskControlType();
        if (riskControlType == null) {
            builder.append(", riskControlType=").append(riskControlTypeRaw());
        }
        else {
            builder.append(", riskControlType=").append(riskControlType.name());
        }
        builder.append(", usdLimit=").append(usdLimit());
        builder.append(", timeLimit=").append(timeLimit());
        builder.append(", percentageLimit=").append(percentageLimit());
        builder.append(", countLimit=").append(countLimit());
        BreachActionResponse breachActionResponse = breachActionResponse();
        if (breachActionResponse == null) {
            builder.append(", breachActionResponse=").append(breachActionResponseRaw());
        }
        else {
            builder.append(", breachActionResponse=").append(breachActionResponse.name());
        }
        IocAttribution iocAttribution = iocAttribution();
        if (iocAttribution == null) {
            builder.append(", iocAttribution=").append(iocAttributionRaw());
        }
        else {
            builder.append(", iocAttribution=").append(iocAttribution.name());
        }
        builder.append(", usdCalculation1=").append(usdCalculation1());
        builder.append(", usdCalculation2=").append(usdCalculation2());
        builder.append(", usdCalculation3=").append(usdCalculation3());
        builder.append(", usdCalculation4=").append(usdCalculation4());
        builder.append(", countCalculation=").append(countCalculation());
        RiskActionType riskActionType = riskActionType();
        if (riskActionType == null) {
            builder.append(", riskActionType=").append(riskActionTypeRaw());
        }
        else {
            builder.append(", riskActionType=").append(riskActionType.name());
        }
        ThresholdBreachLevel thresholdBreachLevel = thresholdBreachLevel();
        if (thresholdBreachLevel == null) {
            builder.append(", thresholdBreachLevel=").append(thresholdBreachLevelRaw());
        }
        else {
            builder.append(", thresholdBreachLevel=").append(thresholdBreachLevel.name());
        }
        BlockedByBreachIndicator blockedByBreachIndicator = blockedByBreachIndicator();
        if (blockedByBreachIndicator == null) {
            builder.append(", blockedByBreachIndicator=").append(blockedByBreachIndicatorRaw());
        }
        else {
            builder.append(", blockedByBreachIndicator=").append(blockedByBreachIndicator.name());
        }
        BlockedByKillSwitchIndicator blockedByKillSwitchIndicator = blockedByKillSwitchIndicator();
        if (blockedByKillSwitchIndicator == null) {
            builder.append(", blockedByKillSwitchIndicator=").append(blockedByKillSwitchIndicatorRaw());
        }
        else {
            builder.append(", blockedByKillSwitchIndicator=").append(blockedByKillSwitchIndicator.name());
        }
        ReinstatementRequiredBySelf reinstatementRequiredBySelf = reinstatementRequiredBySelf();
        if (reinstatementRequiredBySelf == null) {
            builder.append(", reinstatementRequiredBySelf=").append(reinstatementRequiredBySelfRaw());
        }
        else {
            builder.append(", reinstatementRequiredBySelf=").append(reinstatementRequiredBySelf.name());
        }
        ReinstatementRequiredByOther reinstatementRequiredByOther = reinstatementRequiredByOther();
        if (reinstatementRequiredByOther == null) {
            builder.append(", reinstatementRequiredByOther=").append(reinstatementRequiredByOtherRaw());
        }
        else {
            builder.append(", reinstatementRequiredByOther=").append(reinstatementRequiredByOther.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
