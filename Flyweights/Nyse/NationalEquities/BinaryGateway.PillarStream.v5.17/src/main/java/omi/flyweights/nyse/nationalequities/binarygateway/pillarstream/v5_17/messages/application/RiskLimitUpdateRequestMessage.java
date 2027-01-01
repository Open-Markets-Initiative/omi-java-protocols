package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.BreachActionRequest;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.IocAttribution;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.PriceScale;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskControlActivation;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskControlType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.RiskUserType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the RiskLimitUpdateRequestMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Risk limit update request used by Risk Admin to configure or update risk controls for a specified risk entity. Field applicability depends on RiskControlType; non-applicable fields should be set to 0 or ignored as documented.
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
    public static final int BYTE_LENGTH = 268;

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
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 31;

    /**
     * Where {@link #riskUserCrd()} starts, from the message's start.
     */
    public static final int RISK_USER_CRD_OFFSET = 39;

    /**
     * Where {@link #riskUserType()} starts, from the message's start.
     */
    public static final int RISK_USER_TYPE_OFFSET = 43;

    /**
     * Where {@link #riskControlType()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_TYPE_OFFSET = 44;

    /**
     * Where {@link #riskControlActivation()} starts, from the message's start.
     */
    public static final int RISK_CONTROL_ACTIVATION_OFFSET = 45;

    /**
     * Where {@link #usdLimit()} starts, from the message's start.
     */
    public static final int USD_LIMIT_OFFSET = 46;

    /**
     * Where {@link #timeLimit()} starts, from the message's start.
     */
    public static final int TIME_LIMIT_OFFSET = 54;

    /**
     * Where {@link #percentageLimit()} starts, from the message's start.
     */
    public static final int PERCENTAGE_LIMIT_OFFSET = 58;

    /**
     * Where {@link #countLimit()} starts, from the message's start.
     */
    public static final int COUNT_LIMIT_OFFSET = 62;

    /**
     * Where {@link #breachActionRequest()} starts, from the message's start.
     */
    public static final int BREACH_ACTION_REQUEST_OFFSET = 66;

    /**
     * Where {@link #iocAttribution()} starts, from the message's start.
     */
    public static final int IOC_ATTRIBUTION_OFFSET = 67;

    /**
     * Where {@link #riskRangeId()} starts, from the message's start.
     */
    public static final int RISK_RANGE_ID_OFFSET = 68;

    /**
     * Where {@link #riskMinimumValue()} starts, from the message's start.
     */
    public static final int RISK_MINIMUM_VALUE_OFFSET = 69;

    /**
     * Where {@link #priceScale()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_OFFSET = 77;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerNulView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView mpsubidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingNumberView = new TextView(5, (byte) '\u0000', false, true);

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
     * Unique ID of the new Order, Cancel/Replace, Cancel, Modify, or Bulk Cancel request as assigned by the firm.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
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
     * Risk Control Activation enum
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlActivationRaw()}
     */
    public RiskControlActivation riskControlActivation() {
        return RiskControlActivation.get(riskControlActivationRaw());
    }

    /**
     * Risk Control Activation enum
     *
     * @return the value as it was sent
     */
    public short riskControlActivationRaw() {
        return (short) (buffer.getByte(offset + RISK_CONTROL_ACTIVATION_OFFSET) & 0xFF);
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
     * Breach Action Request enum
     *
     * @return the value, or null when the protocol declares none for {@link #breachActionRequestRaw()}
     */
    public BreachActionRequest breachActionRequest() {
        return BreachActionRequest.get(breachActionRequestRaw());
    }

    /**
     * Breach Action Request enum
     *
     * @return the value as it was sent
     */
    public short breachActionRequestRaw() {
        return (short) (buffer.getByte(offset + BREACH_ACTION_REQUEST_OFFSET) & 0xFF);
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
     * Quantity or price range to which the risk limit is applied. 0=Not Applicable/Optional per RiskControlType, 1..10=[see below]. Range meanings depend on RiskControlType (e.g., ADV buckets for RiskControlType 22; price buckets for RiskControlType 23).
     *
     * @return the value
     */
    public short riskRangeId() {
        return (short) (buffer.getByte(offset + RISK_RANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Minimum value for which to apply the risk control. For RiskControlType 22 may specify minimum Symbol ADV threshold; for other RiskControlTypes set to 0.
     *
     * @return the value
     */
    public long riskMinimumValue() {
        return Codec.getLongLE(buffer, offset + RISK_MINIMUM_VALUE_OFFSET);
    }

    /**
     * 0=no decimals; interpret as integer. 2=two decimals; interpret with two decimals (e.g., USDLimit=25 with PriceScale=2 represents $0.25). Must be specified for Limit Order Price Protection - Custom Limits and applied to USDLimit; otherwise set to 0.
     *
     * @return the value, or null when the protocol declares none for {@link #priceScaleRaw()}
     */
    public PriceScale priceScale() {
        return PriceScale.get(priceScaleRaw());
    }

    /**
     * 0=no decimals; interpret as integer. 2=two decimals; interpret with two decimals (e.g., USDLimit=25 with PriceScale=2 represents $0.25). Must be specified for Limit Order Price Protection - Custom Limits and applied to USDLimit; otherwise set to 0.
     *
     * @return the value as it was sent
     */
    public short priceScaleRaw() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", marketMakerNul=").append(marketMakerNul());
        builder.append(", mpsubid=").append(mpsubid());
        builder.append(", clearingNumber=").append(clearingNumber());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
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
        RiskControlActivation riskControlActivation = riskControlActivation();
        if (riskControlActivation == null) {
            builder.append(", riskControlActivation=").append(riskControlActivationRaw());
        }
        else {
            builder.append(", riskControlActivation=").append(riskControlActivation.name());
        }
        builder.append(", usdLimit=").append(usdLimit());
        builder.append(", timeLimit=").append(timeLimit());
        builder.append(", percentageLimit=").append(percentageLimit());
        builder.append(", countLimit=").append(countLimit());
        BreachActionRequest breachActionRequest = breachActionRequest();
        if (breachActionRequest == null) {
            builder.append(", breachActionRequest=").append(breachActionRequestRaw());
        }
        else {
            builder.append(", breachActionRequest=").append(breachActionRequest.name());
        }
        IocAttribution iocAttribution = iocAttribution();
        if (iocAttribution == null) {
            builder.append(", iocAttribution=").append(iocAttributionRaw());
        }
        else {
            builder.append(", iocAttribution=").append(iocAttribution.name());
        }
        builder.append(", riskRangeId=").append(riskRangeId());
        builder.append(", riskMinimumValue=").append(riskMinimumValue());
        PriceScale priceScale = priceScale();
        if (priceScale == null) {
            builder.append(", priceScale=").append(priceScaleRaw());
        }
        else {
            builder.append(", priceScale=").append(priceScale.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
