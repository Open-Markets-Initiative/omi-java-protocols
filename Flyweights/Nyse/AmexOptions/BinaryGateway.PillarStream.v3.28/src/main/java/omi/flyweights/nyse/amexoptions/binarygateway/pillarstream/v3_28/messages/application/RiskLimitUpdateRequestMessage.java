package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.BreachActionRequest;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.IocAttribution;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.PriceScale;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.RiskControlActivation;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.RiskControlType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.RiskUserType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.TextView;

/**
 * Represents the RiskLimitUpdateRequestMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Request to create, update, activate, or deactivate Pillar risk control limits for entitled risk entities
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

    private final TextView marketMakerView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView mpSubIdView = new TextView(4, (byte) '\u0000', false, true);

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
     * Client order identifier unique per Username and MPID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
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
     * Indicates whether the risk control is enabled or disabled
     *
     * @return the value, or null when the protocol declares none for {@link #riskControlActivationRaw()}
     */
    public RiskControlActivation riskControlActivation() {
        return RiskControlActivation.get(riskControlActivationRaw());
    }

    /**
     * Indicates whether the risk control is enabled or disabled
     *
     * @return the value as it was sent
     */
    public short riskControlActivationRaw() {
        return (short) (buffer.getByte(offset + RISK_CONTROL_ACTIVATION_OFFSET) & 0xFF);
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
     * Action to take when a risk limit breach occurs
     *
     * @return the value, or null when the protocol declares none for {@link #breachActionRequestRaw()}
     */
    public BreachActionRequest breachActionRequest() {
        return BreachActionRequest.get(breachActionRequestRaw());
    }

    /**
     * Action to take when a risk limit breach occurs
     *
     * @return the value as it was sent
     */
    public short breachActionRequestRaw() {
        return (short) (buffer.getByte(offset + BREACH_ACTION_REQUEST_OFFSET) & 0xFF);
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
     * Quantity or price range identifier for the risk limit
     *
     * @return the value
     */
    public short riskRangeId() {
        return (short) (buffer.getByte(offset + RISK_RANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Minimum value threshold for applying the risk control
     *
     * @return the value
     */
    public long riskMinimumValue() {
        return Codec.getLongLE(buffer, offset + RISK_MINIMUM_VALUE_OFFSET);
    }

    /**
     * Decimal scale applied to USD-based limits
     *
     * @return the value, or null when the protocol declares none for {@link #priceScaleRaw()}
     */
    public PriceScale priceScale() {
        return PriceScale.get(priceScaleRaw());
    }

    /**
     * Decimal scale applied to USD-based limits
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
        builder.append(", marketMaker=").append(marketMaker());
        builder.append(", mpSubId=").append(mpSubId());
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
