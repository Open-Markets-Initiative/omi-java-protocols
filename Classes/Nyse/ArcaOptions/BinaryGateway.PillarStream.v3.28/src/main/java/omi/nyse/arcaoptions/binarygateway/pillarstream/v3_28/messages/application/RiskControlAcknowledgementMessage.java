package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.BlockedByBreachIndicatorField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.BlockedByKillSwitchIndicatorField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.BreachActionResponseField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ClOrdIdField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ClearingNumberField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.CountCalculationField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.CountLimitField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.IocAttributionField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.MarketMakerField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.MpSubIdField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.MpidField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.PercentageLimitField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.PriceScaleField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ReinstatementRequiredByOtherField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.ReinstatementRequiredBySelfField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.RiskAckTypeField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.RiskActionTypeField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.RiskControlActivationField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.RiskControlTypeField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.RiskMinimumValueField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.RiskRangeIdField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.RiskUserCrdField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.RiskUserTypeField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.SymbolIdField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.TimeLimitField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.UsdCalculation1Field;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.UsdCalculation2Field;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.UsdCalculation3Field;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.UsdCalculation4Field;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.fields.UsdLimitField;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.Field;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.types.PrintOptions;

/**
 * Represents the RiskControlAcknowledgementMessage message from the BinaryGateway protocol.
 *
 * <p>Risk Control Acknowledgement Message</p>
 */
public final class RiskControlAcknowledgementMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 310;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Risk Control Acknowledgement Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 22, 4, 120, 190 };

    /**
     * Identifier of the security; both sides of a cross must match
     */
    private final SymbolIdField symbolId = new SymbolIdField();

    /**
     * Firm identifier; must match original order on cancel/replace
     */
    private final MpidField mpid = new MpidField();

    /**
     * Market maker identifier required for market maker capacity
     */
    private final MarketMakerField marketMaker = new MarketMakerField();

    /**
     * Customer-defined trading desk or entity identifier
     */
    private final MpSubIdField mpSubId = new MpSubIdField();

    /**
     * Risk entity clearing number associated with the MPID
     */
    private final ClearingNumberField clearingNumber = new ClearingNumberField();

    /**
     * Client order identifier unique per Username and MPID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * RiskAckType enum
     */
    private final RiskAckTypeField riskAckType = new RiskAckTypeField();

    /**
     * CRD of the firm that owns the risk control
     */
    private final RiskUserCrdField riskUserCrd = new RiskUserCrdField();

    /**
     * Type of firm that owns the risk control
     */
    private final RiskUserTypeField riskUserType = new RiskUserTypeField();

    /**
     * Specifies the type of risk control being configured
     */
    private final RiskControlTypeField riskControlType = new RiskControlTypeField();

    /**
     * Indicates whether the risk control is enabled or disabled
     */
    private final RiskControlActivationField riskControlActivation = new RiskControlActivationField();

    /**
     * Specifies the risk action to perform
     */
    private final RiskActionTypeField riskActionType = new RiskActionTypeField();

    /**
     * Dollar-based limit value for applicable risk control types
     */
    private final UsdLimitField usdLimit = new UsdLimitField();

    /**
     * Rolling time window in microseconds for activity-based risk controls
     */
    private final TimeLimitField timeLimit = new TimeLimitField();

    /**
     * Percentage-based limit for applicable risk control types
     */
    private final PercentageLimitField percentageLimit = new PercentageLimitField();

    /**
     * Count-based limit for applicable risk control types
     */
    private final CountLimitField countLimit = new CountLimitField();

    /**
     * Breach handling action applied.
     */
    private final BreachActionResponseField breachActionResponse = new BreachActionResponseField();

    /**
     * Controls inclusion or exclusion of IOC and GTX orders in activity-based calculations and cancellations
     */
    private final IocAttributionField iocAttribution = new IocAttributionField();

    /**
     * USD calculation – Open ALL orders.
     */
    private final UsdCalculation1Field usdCalculation1 = new UsdCalculation1Field();

    /**
     * USD calculation – Open auction orders.
     */
    private final UsdCalculation2Field usdCalculation2 = new UsdCalculation2Field();

    /**
     * USD calculation – Executed ALL orders.
     */
    private final UsdCalculation3Field usdCalculation3 = new UsdCalculation3Field();

    /**
     * USD calculation – Executed auction orders.
     */
    private final UsdCalculation4Field usdCalculation4 = new UsdCalculation4Field();

    /**
     * Current calculated count value.
     */
    private final CountCalculationField countCalculation = new CountCalculationField();

    /**
     * Indicates breach-based blocking status.
     */
    private final BlockedByBreachIndicatorField blockedByBreachIndicator = new BlockedByBreachIndicatorField();

    /**
     * Indicates kill-switch blocking status.
     */
    private final BlockedByKillSwitchIndicatorField blockedByKillSwitchIndicator = new BlockedByKillSwitchIndicatorField();

    /**
     * Indicates whether self reinstatement approval is required.
     */
    private final ReinstatementRequiredBySelfField reinstatementRequiredBySelf = new ReinstatementRequiredBySelfField();

    /**
     * Indicates whether other Risk User approval is required.
     */
    private final ReinstatementRequiredByOtherField reinstatementRequiredByOther = new ReinstatementRequiredByOtherField();

    /**
     * Quantity or price range identifier for the risk limit
     */
    private final RiskRangeIdField riskRangeId = new RiskRangeIdField();

    /**
     * Minimum value threshold for applying the risk control
     */
    private final RiskMinimumValueField riskMinimumValue = new RiskMinimumValueField();

    /**
     * Decimal scale applied to USD-based limits
     */
    private final PriceScaleField priceScale = new PriceScaleField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolId, mpid, marketMaker, mpSubId, clearingNumber, clOrdId, riskAckType, riskUserCrd, riskUserType, riskControlType, riskControlActivation, riskActionType, usdLimit, timeLimit, percentageLimit, countLimit, breachActionResponse, iocAttribution, usdCalculation1, usdCalculation2, usdCalculation3, usdCalculation4, countCalculation, blockedByBreachIndicator, blockedByKillSwitchIndicator, reinstatementRequiredBySelf, reinstatementRequiredByOther, riskRangeId, riskMinimumValue, priceScale);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the SymbolId field
     */
    public SymbolIdField symbolId() {
        return symbolId;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Market maker identifier required for market maker capacity
     *
     * @return the MarketMaker field
     */
    public MarketMakerField marketMaker() {
        return marketMaker;
    }

    /**
     * Customer-defined trading desk or entity identifier
     *
     * @return the MpSubId field
     */
    public MpSubIdField mpSubId() {
        return mpSubId;
    }

    /**
     * Risk entity clearing number associated with the MPID
     *
     * @return the ClearingNumber field
     */
    public ClearingNumberField clearingNumber() {
        return clearingNumber;
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * RiskAckType enum
     *
     * @return the RiskAckType field
     */
    public RiskAckTypeField riskAckType() {
        return riskAckType;
    }

    /**
     * CRD of the firm that owns the risk control
     *
     * @return the RiskUserCrd field
     */
    public RiskUserCrdField riskUserCrd() {
        return riskUserCrd;
    }

    /**
     * Type of firm that owns the risk control
     *
     * @return the RiskUserType field
     */
    public RiskUserTypeField riskUserType() {
        return riskUserType;
    }

    /**
     * Specifies the type of risk control being configured
     *
     * @return the RiskControlType field
     */
    public RiskControlTypeField riskControlType() {
        return riskControlType;
    }

    /**
     * Indicates whether the risk control is enabled or disabled
     *
     * @return the RiskControlActivation field
     */
    public RiskControlActivationField riskControlActivation() {
        return riskControlActivation;
    }

    /**
     * Specifies the risk action to perform
     *
     * @return the RiskActionType field
     */
    public RiskActionTypeField riskActionType() {
        return riskActionType;
    }

    /**
     * Dollar-based limit value for applicable risk control types
     *
     * @return the UsdLimit field
     */
    public UsdLimitField usdLimit() {
        return usdLimit;
    }

    /**
     * Rolling time window in microseconds for activity-based risk controls
     *
     * @return the TimeLimit field
     */
    public TimeLimitField timeLimit() {
        return timeLimit;
    }

    /**
     * Percentage-based limit for applicable risk control types
     *
     * @return the PercentageLimit field
     */
    public PercentageLimitField percentageLimit() {
        return percentageLimit;
    }

    /**
     * Count-based limit for applicable risk control types
     *
     * @return the CountLimit field
     */
    public CountLimitField countLimit() {
        return countLimit;
    }

    /**
     * Breach handling action applied.
     *
     * @return the BreachActionResponse field
     */
    public BreachActionResponseField breachActionResponse() {
        return breachActionResponse;
    }

    /**
     * Controls inclusion or exclusion of IOC and GTX orders in activity-based calculations and cancellations
     *
     * @return the IocAttribution field
     */
    public IocAttributionField iocAttribution() {
        return iocAttribution;
    }

    /**
     * USD calculation – Open ALL orders.
     *
     * @return the UsdCalculation1 field
     */
    public UsdCalculation1Field usdCalculation1() {
        return usdCalculation1;
    }

    /**
     * USD calculation – Open auction orders.
     *
     * @return the UsdCalculation2 field
     */
    public UsdCalculation2Field usdCalculation2() {
        return usdCalculation2;
    }

    /**
     * USD calculation – Executed ALL orders.
     *
     * @return the UsdCalculation3 field
     */
    public UsdCalculation3Field usdCalculation3() {
        return usdCalculation3;
    }

    /**
     * USD calculation – Executed auction orders.
     *
     * @return the UsdCalculation4 field
     */
    public UsdCalculation4Field usdCalculation4() {
        return usdCalculation4;
    }

    /**
     * Current calculated count value.
     *
     * @return the CountCalculation field
     */
    public CountCalculationField countCalculation() {
        return countCalculation;
    }

    /**
     * Indicates breach-based blocking status.
     *
     * @return the BlockedByBreachIndicator field
     */
    public BlockedByBreachIndicatorField blockedByBreachIndicator() {
        return blockedByBreachIndicator;
    }

    /**
     * Indicates kill-switch blocking status.
     *
     * @return the BlockedByKillSwitchIndicator field
     */
    public BlockedByKillSwitchIndicatorField blockedByKillSwitchIndicator() {
        return blockedByKillSwitchIndicator;
    }

    /**
     * Indicates whether self reinstatement approval is required.
     *
     * @return the ReinstatementRequiredBySelf field
     */
    public ReinstatementRequiredBySelfField reinstatementRequiredBySelf() {
        return reinstatementRequiredBySelf;
    }

    /**
     * Indicates whether other Risk User approval is required.
     *
     * @return the ReinstatementRequiredByOther field
     */
    public ReinstatementRequiredByOtherField reinstatementRequiredByOther() {
        return reinstatementRequiredByOther;
    }

    /**
     * Quantity or price range identifier for the risk limit
     *
     * @return the RiskRangeId field
     */
    public RiskRangeIdField riskRangeId() {
        return riskRangeId;
    }

    /**
     * Minimum value threshold for applying the risk control
     *
     * @return the RiskMinimumValue field
     */
    public RiskMinimumValueField riskMinimumValue() {
        return riskMinimumValue;
    }

    /**
     * Decimal scale applied to USD-based limits
     *
     * @return the PriceScale field
     */
    public PriceScaleField priceScale() {
        return priceScale;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!symbolId.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!marketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerField.BYTE_LENGTH;
        if (!mpSubId.parse(data, cursor)) {
            return false;
        }
        cursor += MpSubIdField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!clearingNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingNumberField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!riskAckType.parse(data, cursor)) {
            return false;
        }
        cursor += RiskAckTypeField.BYTE_LENGTH;
        if (!riskUserCrd.parse(data, cursor)) {
            return false;
        }
        cursor += RiskUserCrdField.BYTE_LENGTH;
        if (!riskUserType.parse(data, cursor)) {
            return false;
        }
        cursor += RiskUserTypeField.BYTE_LENGTH;
        if (!riskControlType.parse(data, cursor)) {
            return false;
        }
        cursor += RiskControlTypeField.BYTE_LENGTH;
        if (!riskControlActivation.parse(data, cursor)) {
            return false;
        }
        cursor += RiskControlActivationField.BYTE_LENGTH;
        if (!riskActionType.parse(data, cursor)) {
            return false;
        }
        cursor += RiskActionTypeField.BYTE_LENGTH;
        if (!usdLimit.parse(data, cursor)) {
            return false;
        }
        cursor += UsdLimitField.BYTE_LENGTH;
        if (!timeLimit.parse(data, cursor)) {
            return false;
        }
        cursor += TimeLimitField.BYTE_LENGTH;
        if (!percentageLimit.parse(data, cursor)) {
            return false;
        }
        cursor += PercentageLimitField.BYTE_LENGTH;
        if (!countLimit.parse(data, cursor)) {
            return false;
        }
        cursor += CountLimitField.BYTE_LENGTH;
        if (!breachActionResponse.parse(data, cursor)) {
            return false;
        }
        cursor += BreachActionResponseField.BYTE_LENGTH;
        if (!iocAttribution.parse(data, cursor)) {
            return false;
        }
        cursor += IocAttributionField.BYTE_LENGTH;
        if (!usdCalculation1.parse(data, cursor)) {
            return false;
        }
        cursor += UsdCalculation1Field.BYTE_LENGTH;
        if (!usdCalculation2.parse(data, cursor)) {
            return false;
        }
        cursor += UsdCalculation2Field.BYTE_LENGTH;
        if (!usdCalculation3.parse(data, cursor)) {
            return false;
        }
        cursor += UsdCalculation3Field.BYTE_LENGTH;
        if (!usdCalculation4.parse(data, cursor)) {
            return false;
        }
        cursor += UsdCalculation4Field.BYTE_LENGTH;
        if (!countCalculation.parse(data, cursor)) {
            return false;
        }
        cursor += CountCalculationField.BYTE_LENGTH;
        if (!blockedByBreachIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BlockedByBreachIndicatorField.BYTE_LENGTH;
        if (!blockedByKillSwitchIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BlockedByKillSwitchIndicatorField.BYTE_LENGTH;
        if (!reinstatementRequiredBySelf.parse(data, cursor)) {
            return false;
        }
        cursor += ReinstatementRequiredBySelfField.BYTE_LENGTH;
        if (!reinstatementRequiredByOther.parse(data, cursor)) {
            return false;
        }
        cursor += ReinstatementRequiredByOtherField.BYTE_LENGTH;
        if (!riskRangeId.parse(data, cursor)) {
            return false;
        }
        cursor += RiskRangeIdField.BYTE_LENGTH;
        if (!riskMinimumValue.parse(data, cursor)) {
            return false;
        }
        cursor += RiskMinimumValueField.BYTE_LENGTH;
        if (!priceScale.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = marketMaker.encode(data, cursor);
        cursor = mpSubId.encode(data, cursor);
        if (buffer != null && buffer.length >= 26) {
            System.arraycopy(buffer, 22, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = clearingNumber.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = riskAckType.encode(data, cursor);
        cursor = riskUserCrd.encode(data, cursor);
        cursor = riskUserType.encode(data, cursor);
        cursor = riskControlType.encode(data, cursor);
        cursor = riskControlActivation.encode(data, cursor);
        cursor = riskActionType.encode(data, cursor);
        cursor = usdLimit.encode(data, cursor);
        cursor = timeLimit.encode(data, cursor);
        cursor = percentageLimit.encode(data, cursor);
        cursor = countLimit.encode(data, cursor);
        cursor = breachActionResponse.encode(data, cursor);
        cursor = iocAttribution.encode(data, cursor);
        cursor = usdCalculation1.encode(data, cursor);
        cursor = usdCalculation2.encode(data, cursor);
        cursor = usdCalculation3.encode(data, cursor);
        cursor = usdCalculation4.encode(data, cursor);
        cursor = countCalculation.encode(data, cursor);
        cursor = blockedByBreachIndicator.encode(data, cursor);
        cursor = blockedByKillSwitchIndicator.encode(data, cursor);
        cursor = reinstatementRequiredBySelf.encode(data, cursor);
        cursor = reinstatementRequiredByOther.encode(data, cursor);
        cursor = riskRangeId.encode(data, cursor);
        cursor = riskMinimumValue.encode(data, cursor);
        cursor = priceScale.encode(data, cursor);
        if (buffer != null && buffer.length >= 310) {
            System.arraycopy(buffer, 120, data, cursor, 190); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 190, (byte) 0); // padding
        }
        cursor += 190;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "SymbolId" -> Optional.of(symbolId);
            case "Mpid" -> Optional.of(mpid);
            case "MarketMaker" -> Optional.of(marketMaker);
            case "MpSubId" -> Optional.of(mpSubId);
            case "ClearingNumber" -> Optional.of(clearingNumber);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "RiskAckType" -> Optional.of(riskAckType);
            case "RiskUserCrd" -> Optional.of(riskUserCrd);
            case "RiskUserType" -> Optional.of(riskUserType);
            case "RiskControlType" -> Optional.of(riskControlType);
            case "RiskControlActivation" -> Optional.of(riskControlActivation);
            case "RiskActionType" -> Optional.of(riskActionType);
            case "UsdLimit" -> Optional.of(usdLimit);
            case "TimeLimit" -> Optional.of(timeLimit);
            case "PercentageLimit" -> Optional.of(percentageLimit);
            case "CountLimit" -> Optional.of(countLimit);
            case "BreachActionResponse" -> Optional.of(breachActionResponse);
            case "IocAttribution" -> Optional.of(iocAttribution);
            case "UsdCalculation1" -> Optional.of(usdCalculation1);
            case "UsdCalculation2" -> Optional.of(usdCalculation2);
            case "UsdCalculation3" -> Optional.of(usdCalculation3);
            case "UsdCalculation4" -> Optional.of(usdCalculation4);
            case "CountCalculation" -> Optional.of(countCalculation);
            case "BlockedByBreachIndicator" -> Optional.of(blockedByBreachIndicator);
            case "BlockedByKillSwitchIndicator" -> Optional.of(blockedByKillSwitchIndicator);
            case "ReinstatementRequiredBySelf" -> Optional.of(reinstatementRequiredBySelf);
            case "ReinstatementRequiredByOther" -> Optional.of(reinstatementRequiredByOther);
            case "RiskRangeId" -> Optional.of(riskRangeId);
            case "RiskMinimumValue" -> Optional.of(riskMinimumValue);
            case "PriceScale" -> Optional.of(priceScale);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RiskControlAcknowledgementMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RiskControlAcknowledgementMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
