package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.BlockedByBreachIndicator;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.BlockedByKillSwitchIndicator;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.BreachActionResponse;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.IocAttribution;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.ReinstatementRequiredByOther;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.ReinstatementRequiredBySelf;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.RiskActionType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.RiskControlType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.RiskUserType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.ThresholdBreachLevel;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.TextView;

/**
 * Represents the RiskControlAlertMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Risk Control Alert Message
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
     * Where {@link #marketMaker()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_OFFSET = 8;

    /**
     * Where {@link #mpSubId()} starts, from the message's start.
     */
    public static final int MP_SUB_ID_OFFSET = 18;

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

    private final TextView marketMakerView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView mpSubIdView = new TextView(4, (byte) '\u0000', false, true);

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
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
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
     * Market maker identifier required for market maker capacity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMaker() {
        return marketMakerView.wrap(buffer, offset + MARKET_MAKER_OFFSET);
    }

    /**
     * Customer-defined trading desk or entity identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpSubId() {
        return mpSubIdView.wrap(buffer, offset + MP_SUB_ID_OFFSET);
    }

    /**
     * Customer-defined trading desk or entity identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpSubIdRaw() {
        return (Codec.getIntBE(buffer, offset + MP_SUB_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Risk entity clearing number associated with the MPID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingNumber() {
        return clearingNumberView.wrap(buffer, offset + CLEARING_NUMBER_OFFSET);
    }

    /**
     * Risk entity clearing number associated with the MPID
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
     * CRD of the firm that owns the risk control
     *
     * @return the value
     */
    public long riskUserCrd() {
        return Codec.getIntLE(buffer, offset + RISK_USER_CRD_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of firm that owns the risk control
     *
     * @return the value, or null when the protocol declares none for {@link #riskUserTypeRaw()}
     */
    public RiskUserType riskUserType() {
        return RiskUserType.get(riskUserTypeRaw());
    }

    /**
     * Type of firm that owns the risk control
     *
     * @return the value as it was sent
     */
    public char riskUserTypeRaw() {
        return (char) (buffer.getByte(offset + RISK_USER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Specifies the type of risk control being configured
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlTypeRaw()}
     */
    public RiskControlType riskControlType() {
        return RiskControlType.get(riskControlTypeRaw());
    }

    /**
     * Specifies the type of risk control being configured
     *
     * @return the value as it was sent
     */
    public short riskControlTypeRaw() {
        return (short) (buffer.getByte(offset + RISK_CONTROL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Dollar-based limit value for applicable risk control types
     *
     * @return the value
     */
    public long usdLimit() {
        return Codec.getLongLE(buffer, offset + USD_LIMIT_OFFSET);
    }

    /**
     * Rolling time window in microseconds for activity-based risk controls
     *
     * @return the value
     */
    public int timeLimit() {
        return Codec.getIntLE(buffer, offset + TIME_LIMIT_OFFSET);
    }

    /**
     * Percentage-based limit for applicable risk control types
     *
     * @return the value
     */
    public int percentageLimit() {
        return Codec.getIntLE(buffer, offset + PERCENTAGE_LIMIT_OFFSET);
    }

    /**
     * Count-based limit for applicable risk control types
     *
     * @return the value
     */
    public int countLimit() {
        return Codec.getIntLE(buffer, offset + COUNT_LIMIT_OFFSET);
    }

    /**
     * Breach handling action applied.
     *
     * @return the value, or null when the protocol declares none for {@link #breachActionResponseRaw()}
     */
    public BreachActionResponse breachActionResponse() {
        return BreachActionResponse.get(breachActionResponseRaw());
    }

    /**
     * Breach handling action applied.
     *
     * @return the value as it was sent
     */
    public short breachActionResponseRaw() {
        return (short) (buffer.getByte(offset + BREACH_ACTION_RESPONSE_OFFSET) & 0xFF);
    }

    /**
     * Controls inclusion or exclusion of IOC and GTX orders in activity-based calculations and cancellations
     *
     * @return the value, or null when the protocol declares none for {@link #iocAttributionRaw()}
     */
    public IocAttribution iocAttribution() {
        return IocAttribution.get(iocAttributionRaw());
    }

    /**
     * Controls inclusion or exclusion of IOC and GTX orders in activity-based calculations and cancellations
     *
     * @return the value as it was sent
     */
    public short iocAttributionRaw() {
        return (short) (buffer.getByte(offset + IOC_ATTRIBUTION_OFFSET) & 0xFF);
    }

    /**
     * USD calculation – Open ALL orders.
     *
     * @return the value
     */
    public long usdCalculation1() {
        return Codec.getLongLE(buffer, offset + USD_CALCULATION_1_OFFSET);
    }

    /**
     * USD calculation – Open auction orders.
     *
     * @return the value
     */
    public long usdCalculation2() {
        return Codec.getLongLE(buffer, offset + USD_CALCULATION_2_OFFSET);
    }

    /**
     * USD calculation – Executed ALL orders.
     *
     * @return the value
     */
    public long usdCalculation3() {
        return Codec.getLongLE(buffer, offset + USD_CALCULATION_3_OFFSET);
    }

    /**
     * USD calculation – Executed auction orders.
     *
     * @return the value
     */
    public long usdCalculation4() {
        return Codec.getLongLE(buffer, offset + USD_CALCULATION_4_OFFSET);
    }

    /**
     * Current calculated count value.
     *
     * @return the value
     */
    public long countCalculation() {
        return Codec.getIntLE(buffer, offset + COUNT_CALCULATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specifies the risk action to perform
     *
     * @return the value, or null when the protocol declares none for {@link #riskActionTypeRaw()}
     */
    public RiskActionType riskActionType() {
        return RiskActionType.get(riskActionTypeRaw());
    }

    /**
     * Specifies the risk action to perform
     *
     * @return the value as it was sent
     */
    public short riskActionTypeRaw() {
        return (short) (buffer.getByte(offset + RISK_ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Threshold level that was breached.
     *
     * @return the value, or null when the protocol declares none for {@link #thresholdBreachLevelRaw()}
     */
    public ThresholdBreachLevel thresholdBreachLevel() {
        return ThresholdBreachLevel.get(thresholdBreachLevelRaw());
    }

    /**
     * Threshold level that was breached.
     *
     * @return the value as it was sent
     */
    public short thresholdBreachLevelRaw() {
        return (short) (buffer.getByte(offset + THRESHOLD_BREACH_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Indicates breach-based blocking status.
     *
     * @return the value, or null when the protocol declares none for {@link #blockedByBreachIndicatorRaw()}
     */
    public BlockedByBreachIndicator blockedByBreachIndicator() {
        return BlockedByBreachIndicator.get(blockedByBreachIndicatorRaw());
    }

    /**
     * Indicates breach-based blocking status.
     *
     * @return the value as it was sent
     */
    public short blockedByBreachIndicatorRaw() {
        return (short) (buffer.getByte(offset + BLOCKED_BY_BREACH_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates kill-switch blocking status.
     *
     * @return the value, or null when the protocol declares none for {@link #blockedByKillSwitchIndicatorRaw()}
     */
    public BlockedByKillSwitchIndicator blockedByKillSwitchIndicator() {
        return BlockedByKillSwitchIndicator.get(blockedByKillSwitchIndicatorRaw());
    }

    /**
     * Indicates kill-switch blocking status.
     *
     * @return the value as it was sent
     */
    public short blockedByKillSwitchIndicatorRaw() {
        return (short) (buffer.getByte(offset + BLOCKED_BY_KILL_SWITCH_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether self reinstatement approval is required.
     *
     * @return the value, or null when the protocol declares none for {@link #reinstatementRequiredBySelfRaw()}
     */
    public ReinstatementRequiredBySelf reinstatementRequiredBySelf() {
        return ReinstatementRequiredBySelf.get(reinstatementRequiredBySelfRaw());
    }

    /**
     * Indicates whether self reinstatement approval is required.
     *
     * @return the value as it was sent
     */
    public short reinstatementRequiredBySelfRaw() {
        return (short) (buffer.getByte(offset + REINSTATEMENT_REQUIRED_BY_SELF_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether other Risk User approval is required.
     *
     * @return the value, or null when the protocol declares none for {@link #reinstatementRequiredByOtherRaw()}
     */
    public ReinstatementRequiredByOther reinstatementRequiredByOther() {
        return ReinstatementRequiredByOther.get(reinstatementRequiredByOtherRaw());
    }

    /**
     * Indicates whether other Risk User approval is required.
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
        builder.append(", marketMaker=").append(marketMaker());
        builder.append(", mpSubId=").append(mpSubId());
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
