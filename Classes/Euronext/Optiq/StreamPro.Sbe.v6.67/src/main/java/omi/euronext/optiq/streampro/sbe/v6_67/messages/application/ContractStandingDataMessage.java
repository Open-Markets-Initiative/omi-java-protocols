package omi.euronext.optiq.streampro.sbe.v6_67.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.AmountDecimalsField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.CollarExpansionFactorField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ContractEventDateField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ContractNameField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ContractTradingTypeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ContractTypeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.CountryOfExchangeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.DerivativesMarketModelField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.EdspTickSizeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ExchangeCodeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ExerStyleField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.InstUnitExpField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.LotMultiplierField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.MainDepositaryField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.MdSeqNumField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.MicField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.MifidiiLiquidFlagField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.MmProtectionsField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.MotherStockIsinField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.OptiqSegmentField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.OrderTypeRulesField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.PartitionIdField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.PriceDecimalsOptionalField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.PricingAlgorithmField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ProductCodeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.QuantityDecimalsField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.RatioDecimalsOptionalField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ReferencePriceOriginInContinuousField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ReferencePriceOriginInOpeningCallField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ReferencePriceOriginInTradingInterruptionField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.ReferenceSpreadTableIdField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.SettlementMethodField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.SettlementTickSizeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.StrikePriceDecimalsRatioField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.SymbolIndexField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.TradingCurrencyField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.TradingPolicyField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.TradingUnitField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.UnderlyingExpiryField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.UnderlyingIsinCodeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.UnderlyingMicField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.UnderlyingSubtypeField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.UnderlyingSymbolIndexField;
import omi.euronext.optiq.streampro.sbe.v6_67.fields.UnderlyingTypeField;
import omi.euronext.optiq.streampro.sbe.v6_67.structs.ContractStandingDataMessageContractEmMPropertiesGroups;
import omi.euronext.optiq.streampro.sbe.v6_67.types.Field;
import omi.euronext.optiq.streampro.sbe.v6_67.types.Message;
import omi.euronext.optiq.streampro.sbe.v6_67.types.PrintOptions;

/**
 * Represents the ContractStandingDataMessage message from the StreamPro protocol.
 *
 * <p>ContractStandingDataMessage</p>
 */
public final class ContractStandingDataMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 193;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Contract Standing Data Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumField mdSeqNum = new MdSeqNumField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * optiqSegment
     */
    private final OptiqSegmentField optiqSegment = new OptiqSegmentField();

    /**
     * partitionID
     */
    private final PartitionIdField partitionId = new PartitionIdField();

    /**
     * contractEventDate
     */
    private final ContractEventDateField contractEventDate = new ContractEventDateField();

    /**
     * exchangeCode
     */
    private final ExchangeCodeField exchangeCode = new ExchangeCodeField();

    /**
     * exerStyle
     */
    private final ExerStyleField exerStyle = new ExerStyleField();

    /**
     * contractName
     */
    private final ContractNameField contractName = new ContractNameField();

    /**
     * contractType
     */
    private final ContractTypeField contractType = new ContractTypeField();

    /**
     * underlyingType
     */
    private final UnderlyingTypeField underlyingType = new UnderlyingTypeField();

    /**
     * priceDecimals
     */
    private final PriceDecimalsOptionalField priceDecimalsOptional = new PriceDecimalsOptionalField();

    /**
     * quantityDecimals
     */
    private final QuantityDecimalsField quantityDecimals = new QuantityDecimalsField();

    /**
     * amountDecimals
     */
    private final AmountDecimalsField amountDecimals = new AmountDecimalsField();

    /**
     * ratioDecimals
     */
    private final RatioDecimalsOptionalField ratioDecimalsOptional = new RatioDecimalsOptionalField();

    /**
     * mainDepositary
     */
    private final MainDepositaryField mainDepositary = new MainDepositaryField();

    /**
     * mIC
     */
    private final MicField mic = new MicField();

    /**
     * countryOfExchange
     */
    private final CountryOfExchangeField countryOfExchange = new CountryOfExchangeField();

    /**
     * productCode
     */
    private final ProductCodeField productCode = new ProductCodeField();

    /**
     * underlyingMIC
     */
    private final UnderlyingMicField underlyingMic = new UnderlyingMicField();

    /**
     * underlyingISINCode
     */
    private final UnderlyingIsinCodeField underlyingIsinCode = new UnderlyingIsinCodeField();

    /**
     * underlyingExpiry
     */
    private final UnderlyingExpiryField underlyingExpiry = new UnderlyingExpiryField();

    /**
     * OrderTypeRules_set bit set
     */
    private final OrderTypeRulesField orderTypeRules = new OrderTypeRulesField();

    /**
     * settlementMethod
     */
    private final SettlementMethodField settlementMethod = new SettlementMethodField();

    /**
     * tradingCurrency
     */
    private final TradingCurrencyField tradingCurrency = new TradingCurrencyField();

    /**
     * strikePriceDecimalsRatio
     */
    private final StrikePriceDecimalsRatioField strikePriceDecimalsRatio = new StrikePriceDecimalsRatioField();

    /**
     * MMProtections_set bit set
     */
    private final MmProtectionsField mmProtections = new MmProtectionsField();

    /**
     * contractTradingType
     */
    private final ContractTradingTypeField contractTradingType = new ContractTradingTypeField();

    /**
     * instUnitExp
     */
    private final InstUnitExpField instUnitExp = new InstUnitExpField();

    /**
     * underlyingSubtype
     */
    private final UnderlyingSubtypeField underlyingSubtype = new UnderlyingSubtypeField();

    /**
     * motherStockISIN
     */
    private final MotherStockIsinField motherStockIsin = new MotherStockIsinField();

    /**
     * settlementTickSize
     */
    private final SettlementTickSizeField settlementTickSize = new SettlementTickSizeField();

    /**
     * eDSPTickSize
     */
    private final EdspTickSizeField edspTickSize = new EdspTickSizeField();

    /**
     * underlyingSymbolIndex
     */
    private final UnderlyingSymbolIndexField underlyingSymbolIndex = new UnderlyingSymbolIndexField();

    /**
     * tradingPolicy
     */
    private final TradingPolicyField tradingPolicy = new TradingPolicyField();

    /**
     * referenceSpreadTableID
     */
    private final ReferenceSpreadTableIdField referenceSpreadTableId = new ReferenceSpreadTableIdField();

    /**
     * derivativesMarketModel
     */
    private final DerivativesMarketModelField derivativesMarketModel = new DerivativesMarketModelField();

    /**
     * tradingUnit
     */
    private final TradingUnitField tradingUnit = new TradingUnitField();

    /**
     * referencePriceOriginInOpeningCall
     */
    private final ReferencePriceOriginInOpeningCallField referencePriceOriginInOpeningCall = new ReferencePriceOriginInOpeningCallField();

    /**
     * referencePriceOriginInContinuous
     */
    private final ReferencePriceOriginInContinuousField referencePriceOriginInContinuous = new ReferencePriceOriginInContinuousField();

    /**
     * referencePriceOriginInTradingInterruption
     */
    private final ReferencePriceOriginInTradingInterruptionField referencePriceOriginInTradingInterruption = new ReferencePriceOriginInTradingInterruptionField();

    /**
     * collarExpansionFactor
     */
    private final CollarExpansionFactorField collarExpansionFactor = new CollarExpansionFactorField();

    /**
     * mIFIDIILiquidFlag
     */
    private final MifidiiLiquidFlagField mifidiiLiquidFlag = new MifidiiLiquidFlagField();

    /**
     * pricingAlgorithm
     */
    private final PricingAlgorithmField pricingAlgorithm = new PricingAlgorithmField();

    /**
     * lotMultiplier
     */
    private final LotMultiplierField lotMultiplier = new LotMultiplierField();

    /**
     * ContractEMMProperties Block
     */
    private final ContractStandingDataMessageContractEmMPropertiesGroups contractStandingDataMessageContractEmMPropertiesGroups = new ContractStandingDataMessageContractEmMPropertiesGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNum, rebroadcastIndicator, symbolIndex, optiqSegment, partitionId, contractEventDate, exchangeCode, exerStyle, contractName, contractType, underlyingType, priceDecimalsOptional, quantityDecimals, amountDecimals, ratioDecimalsOptional, mainDepositary, mic, countryOfExchange, productCode, underlyingMic, underlyingIsinCode, underlyingExpiry, orderTypeRules, settlementMethod, tradingCurrency, strikePriceDecimalsRatio, mmProtections, contractTradingType, instUnitExp, underlyingSubtype, motherStockIsin, settlementTickSize, edspTickSize, underlyingSymbolIndex, tradingPolicy, referenceSpreadTableId, derivativesMarketModel, tradingUnit, referencePriceOriginInOpeningCall, referencePriceOriginInContinuous, referencePriceOriginInTradingInterruption, collarExpansionFactor, mifidiiLiquidFlag, pricingAlgorithm, lotMultiplier);

    private byte[] buffer;

    private boolean decoded;

    /**
     * mDSeqNum
     *
     * @return the MdSeqNum field
     */
    public MdSeqNumField mdSeqNum() {
        return mdSeqNum;
    }

    /**
     * rebroadcastIndicator
     *
     * @return the RebroadcastIndicator field
     */
    public RebroadcastIndicatorField rebroadcastIndicator() {
        return rebroadcastIndicator;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * optiqSegment
     *
     * @return the OptiqSegment field
     */
    public OptiqSegmentField optiqSegment() {
        return optiqSegment;
    }

    /**
     * partitionID
     *
     * @return the PartitionId field
     */
    public PartitionIdField partitionId() {
        return partitionId;
    }

    /**
     * contractEventDate
     *
     * @return the ContractEventDate field
     */
    public ContractEventDateField contractEventDate() {
        return contractEventDate;
    }

    /**
     * exchangeCode
     *
     * @return the ExchangeCode field
     */
    public ExchangeCodeField exchangeCode() {
        return exchangeCode;
    }

    /**
     * exerStyle
     *
     * @return the ExerStyle field
     */
    public ExerStyleField exerStyle() {
        return exerStyle;
    }

    /**
     * contractName
     *
     * @return the ContractName field
     */
    public ContractNameField contractName() {
        return contractName;
    }

    /**
     * contractType
     *
     * @return the ContractType field
     */
    public ContractTypeField contractType() {
        return contractType;
    }

    /**
     * underlyingType
     *
     * @return the UnderlyingType field
     */
    public UnderlyingTypeField underlyingType() {
        return underlyingType;
    }

    /**
     * priceDecimals
     *
     * @return the PriceDecimalsOptional field
     */
    public PriceDecimalsOptionalField priceDecimalsOptional() {
        return priceDecimalsOptional;
    }

    /**
     * quantityDecimals
     *
     * @return the QuantityDecimals field
     */
    public QuantityDecimalsField quantityDecimals() {
        return quantityDecimals;
    }

    /**
     * amountDecimals
     *
     * @return the AmountDecimals field
     */
    public AmountDecimalsField amountDecimals() {
        return amountDecimals;
    }

    /**
     * ratioDecimals
     *
     * @return the RatioDecimalsOptional field
     */
    public RatioDecimalsOptionalField ratioDecimalsOptional() {
        return ratioDecimalsOptional;
    }

    /**
     * mainDepositary
     *
     * @return the MainDepositary field
     */
    public MainDepositaryField mainDepositary() {
        return mainDepositary;
    }

    /**
     * mIC
     *
     * @return the Mic field
     */
    public MicField mic() {
        return mic;
    }

    /**
     * countryOfExchange
     *
     * @return the CountryOfExchange field
     */
    public CountryOfExchangeField countryOfExchange() {
        return countryOfExchange;
    }

    /**
     * productCode
     *
     * @return the ProductCode field
     */
    public ProductCodeField productCode() {
        return productCode;
    }

    /**
     * underlyingMIC
     *
     * @return the UnderlyingMic field
     */
    public UnderlyingMicField underlyingMic() {
        return underlyingMic;
    }

    /**
     * underlyingISINCode
     *
     * @return the UnderlyingIsinCode field
     */
    public UnderlyingIsinCodeField underlyingIsinCode() {
        return underlyingIsinCode;
    }

    /**
     * underlyingExpiry
     *
     * @return the UnderlyingExpiry field
     */
    public UnderlyingExpiryField underlyingExpiry() {
        return underlyingExpiry;
    }

    /**
     * OrderTypeRules_set bit set
     *
     * @return the OrderTypeRules field
     */
    public OrderTypeRulesField orderTypeRules() {
        return orderTypeRules;
    }

    /**
     * settlementMethod
     *
     * @return the SettlementMethod field
     */
    public SettlementMethodField settlementMethod() {
        return settlementMethod;
    }

    /**
     * tradingCurrency
     *
     * @return the TradingCurrency field
     */
    public TradingCurrencyField tradingCurrency() {
        return tradingCurrency;
    }

    /**
     * strikePriceDecimalsRatio
     *
     * @return the StrikePriceDecimalsRatio field
     */
    public StrikePriceDecimalsRatioField strikePriceDecimalsRatio() {
        return strikePriceDecimalsRatio;
    }

    /**
     * MMProtections_set bit set
     *
     * @return the MmProtections field
     */
    public MmProtectionsField mmProtections() {
        return mmProtections;
    }

    /**
     * contractTradingType
     *
     * @return the ContractTradingType field
     */
    public ContractTradingTypeField contractTradingType() {
        return contractTradingType;
    }

    /**
     * instUnitExp
     *
     * @return the InstUnitExp field
     */
    public InstUnitExpField instUnitExp() {
        return instUnitExp;
    }

    /**
     * underlyingSubtype
     *
     * @return the UnderlyingSubtype field
     */
    public UnderlyingSubtypeField underlyingSubtype() {
        return underlyingSubtype;
    }

    /**
     * motherStockISIN
     *
     * @return the MotherStockIsin field
     */
    public MotherStockIsinField motherStockIsin() {
        return motherStockIsin;
    }

    /**
     * settlementTickSize
     *
     * @return the SettlementTickSize field
     */
    public SettlementTickSizeField settlementTickSize() {
        return settlementTickSize;
    }

    /**
     * eDSPTickSize
     *
     * @return the EdspTickSize field
     */
    public EdspTickSizeField edspTickSize() {
        return edspTickSize;
    }

    /**
     * underlyingSymbolIndex
     *
     * @return the UnderlyingSymbolIndex field
     */
    public UnderlyingSymbolIndexField underlyingSymbolIndex() {
        return underlyingSymbolIndex;
    }

    /**
     * tradingPolicy
     *
     * @return the TradingPolicy field
     */
    public TradingPolicyField tradingPolicy() {
        return tradingPolicy;
    }

    /**
     * referenceSpreadTableID
     *
     * @return the ReferenceSpreadTableId field
     */
    public ReferenceSpreadTableIdField referenceSpreadTableId() {
        return referenceSpreadTableId;
    }

    /**
     * derivativesMarketModel
     *
     * @return the DerivativesMarketModel field
     */
    public DerivativesMarketModelField derivativesMarketModel() {
        return derivativesMarketModel;
    }

    /**
     * tradingUnit
     *
     * @return the TradingUnit field
     */
    public TradingUnitField tradingUnit() {
        return tradingUnit;
    }

    /**
     * referencePriceOriginInOpeningCall
     *
     * @return the ReferencePriceOriginInOpeningCall field
     */
    public ReferencePriceOriginInOpeningCallField referencePriceOriginInOpeningCall() {
        return referencePriceOriginInOpeningCall;
    }

    /**
     * referencePriceOriginInContinuous
     *
     * @return the ReferencePriceOriginInContinuous field
     */
    public ReferencePriceOriginInContinuousField referencePriceOriginInContinuous() {
        return referencePriceOriginInContinuous;
    }

    /**
     * referencePriceOriginInTradingInterruption
     *
     * @return the ReferencePriceOriginInTradingInterruption field
     */
    public ReferencePriceOriginInTradingInterruptionField referencePriceOriginInTradingInterruption() {
        return referencePriceOriginInTradingInterruption;
    }

    /**
     * collarExpansionFactor
     *
     * @return the CollarExpansionFactor field
     */
    public CollarExpansionFactorField collarExpansionFactor() {
        return collarExpansionFactor;
    }

    /**
     * mIFIDIILiquidFlag
     *
     * @return the MifidiiLiquidFlag field
     */
    public MifidiiLiquidFlagField mifidiiLiquidFlag() {
        return mifidiiLiquidFlag;
    }

    /**
     * pricingAlgorithm
     *
     * @return the PricingAlgorithm field
     */
    public PricingAlgorithmField pricingAlgorithm() {
        return pricingAlgorithm;
    }

    /**
     * lotMultiplier
     *
     * @return the LotMultiplier field
     */
    public LotMultiplierField lotMultiplier() {
        return lotMultiplier;
    }

    /**
     * ContractEMMProperties Block
     *
     * @return the ContractStandingDataMessageContractEmMPropertiesGroups record
     */
    public ContractStandingDataMessageContractEmMPropertiesGroups contractStandingDataMessageContractEmMPropertiesGroups() {
        return contractStandingDataMessageContractEmMPropertiesGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + contractStandingDataMessageContractEmMPropertiesGroups.byteLength() - ContractStandingDataMessageContractEmMPropertiesGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!mdSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MdSeqNumField.BYTE_LENGTH;
        if (!rebroadcastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RebroadcastIndicatorField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!optiqSegment.parse(data, cursor)) {
            return false;
        }
        cursor += OptiqSegmentField.BYTE_LENGTH;
        if (!partitionId.parse(data, cursor)) {
            return false;
        }
        cursor += PartitionIdField.BYTE_LENGTH;
        if (!contractEventDate.parse(data, cursor)) {
            return false;
        }
        cursor += ContractEventDateField.BYTE_LENGTH;
        if (!exchangeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeCodeField.BYTE_LENGTH;
        if (!exerStyle.parse(data, cursor)) {
            return false;
        }
        cursor += ExerStyleField.BYTE_LENGTH;
        if (!contractName.parse(data, cursor)) {
            return false;
        }
        cursor += ContractNameField.BYTE_LENGTH;
        if (!contractType.parse(data, cursor)) {
            return false;
        }
        cursor += ContractTypeField.BYTE_LENGTH;
        if (!underlyingType.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingTypeField.BYTE_LENGTH;
        if (!priceDecimalsOptional.parse(data, cursor)) {
            return false;
        }
        cursor += PriceDecimalsOptionalField.BYTE_LENGTH;
        if (!quantityDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityDecimalsField.BYTE_LENGTH;
        if (!amountDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += AmountDecimalsField.BYTE_LENGTH;
        if (!ratioDecimalsOptional.parse(data, cursor)) {
            return false;
        }
        cursor += RatioDecimalsOptionalField.BYTE_LENGTH;
        if (!mainDepositary.parse(data, cursor)) {
            return false;
        }
        cursor += MainDepositaryField.BYTE_LENGTH;
        if (!mic.parse(data, cursor)) {
            return false;
        }
        cursor += MicField.BYTE_LENGTH;
        if (!countryOfExchange.parse(data, cursor)) {
            return false;
        }
        cursor += CountryOfExchangeField.BYTE_LENGTH;
        if (!productCode.parse(data, cursor)) {
            return false;
        }
        cursor += ProductCodeField.BYTE_LENGTH;
        if (!underlyingMic.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingMicField.BYTE_LENGTH;
        if (!underlyingIsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIsinCodeField.BYTE_LENGTH;
        if (!underlyingExpiry.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingExpiryField.BYTE_LENGTH;
        if (!orderTypeRules.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeRulesField.BYTE_LENGTH;
        if (!settlementMethod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementMethodField.BYTE_LENGTH;
        if (!tradingCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCurrencyField.BYTE_LENGTH;
        if (!strikePriceDecimalsRatio.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceDecimalsRatioField.BYTE_LENGTH;
        if (!mmProtections.parse(data, cursor)) {
            return false;
        }
        cursor += MmProtectionsField.BYTE_LENGTH;
        if (!contractTradingType.parse(data, cursor)) {
            return false;
        }
        cursor += ContractTradingTypeField.BYTE_LENGTH;
        if (!instUnitExp.parse(data, cursor)) {
            return false;
        }
        cursor += InstUnitExpField.BYTE_LENGTH;
        if (!underlyingSubtype.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSubtypeField.BYTE_LENGTH;
        if (!motherStockIsin.parse(data, cursor)) {
            return false;
        }
        cursor += MotherStockIsinField.BYTE_LENGTH;
        if (!settlementTickSize.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementTickSizeField.BYTE_LENGTH;
        if (!edspTickSize.parse(data, cursor)) {
            return false;
        }
        cursor += EdspTickSizeField.BYTE_LENGTH;
        if (!underlyingSymbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolIndexField.BYTE_LENGTH;
        if (!tradingPolicy.parse(data, cursor)) {
            return false;
        }
        cursor += TradingPolicyField.BYTE_LENGTH;
        if (!referenceSpreadTableId.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceSpreadTableIdField.BYTE_LENGTH;
        if (!derivativesMarketModel.parse(data, cursor)) {
            return false;
        }
        cursor += DerivativesMarketModelField.BYTE_LENGTH;
        if (!tradingUnit.parse(data, cursor)) {
            return false;
        }
        cursor += TradingUnitField.BYTE_LENGTH;
        if (!referencePriceOriginInOpeningCall.parse(data, cursor)) {
            return false;
        }
        cursor += ReferencePriceOriginInOpeningCallField.BYTE_LENGTH;
        if (!referencePriceOriginInContinuous.parse(data, cursor)) {
            return false;
        }
        cursor += ReferencePriceOriginInContinuousField.BYTE_LENGTH;
        if (!referencePriceOriginInTradingInterruption.parse(data, cursor)) {
            return false;
        }
        cursor += ReferencePriceOriginInTradingInterruptionField.BYTE_LENGTH;
        if (!collarExpansionFactor.parse(data, cursor)) {
            return false;
        }
        cursor += CollarExpansionFactorField.BYTE_LENGTH;
        if (!mifidiiLiquidFlag.parse(data, cursor)) {
            return false;
        }
        cursor += MifidiiLiquidFlagField.BYTE_LENGTH;
        if (!pricingAlgorithm.parse(data, cursor)) {
            return false;
        }
        cursor += PricingAlgorithmField.BYTE_LENGTH;
        if (!lotMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += LotMultiplierField.BYTE_LENGTH;
        if (!contractStandingDataMessageContractEmMPropertiesGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += contractStandingDataMessageContractEmMPropertiesGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = mdSeqNum.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = optiqSegment.encode(data, cursor);
        cursor = partitionId.encode(data, cursor);
        cursor = contractEventDate.encode(data, cursor);
        cursor = exchangeCode.encode(data, cursor);
        cursor = exerStyle.encode(data, cursor);
        cursor = contractName.encode(data, cursor);
        cursor = contractType.encode(data, cursor);
        cursor = underlyingType.encode(data, cursor);
        cursor = priceDecimalsOptional.encode(data, cursor);
        cursor = quantityDecimals.encode(data, cursor);
        cursor = amountDecimals.encode(data, cursor);
        cursor = ratioDecimalsOptional.encode(data, cursor);
        cursor = mainDepositary.encode(data, cursor);
        cursor = mic.encode(data, cursor);
        cursor = countryOfExchange.encode(data, cursor);
        cursor = productCode.encode(data, cursor);
        cursor = underlyingMic.encode(data, cursor);
        cursor = underlyingIsinCode.encode(data, cursor);
        cursor = underlyingExpiry.encode(data, cursor);
        cursor = orderTypeRules.encode(data, cursor);
        cursor = settlementMethod.encode(data, cursor);
        cursor = tradingCurrency.encode(data, cursor);
        cursor = strikePriceDecimalsRatio.encode(data, cursor);
        cursor = mmProtections.encode(data, cursor);
        cursor = contractTradingType.encode(data, cursor);
        cursor = instUnitExp.encode(data, cursor);
        cursor = underlyingSubtype.encode(data, cursor);
        cursor = motherStockIsin.encode(data, cursor);
        cursor = settlementTickSize.encode(data, cursor);
        cursor = edspTickSize.encode(data, cursor);
        cursor = underlyingSymbolIndex.encode(data, cursor);
        cursor = tradingPolicy.encode(data, cursor);
        cursor = referenceSpreadTableId.encode(data, cursor);
        cursor = derivativesMarketModel.encode(data, cursor);
        cursor = tradingUnit.encode(data, cursor);
        cursor = referencePriceOriginInOpeningCall.encode(data, cursor);
        cursor = referencePriceOriginInContinuous.encode(data, cursor);
        cursor = referencePriceOriginInTradingInterruption.encode(data, cursor);
        cursor = collarExpansionFactor.encode(data, cursor);
        cursor = mifidiiLiquidFlag.encode(data, cursor);
        cursor = pricingAlgorithm.encode(data, cursor);
        cursor = lotMultiplier.encode(data, cursor);
        cursor = contractStandingDataMessageContractEmMPropertiesGroups.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        contractStandingDataMessageContractEmMPropertiesGroups.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return contractStandingDataMessageContractEmMPropertiesGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!contractStandingDataMessageContractEmMPropertiesGroups.isValid()) {
            return false;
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
        if (!mdSeqNum.isDecoded()) {
            return Optional.of(mdSeqNum);
        }
        if (!rebroadcastIndicator.isDecoded()) {
            return Optional.of(rebroadcastIndicator);
        }
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!optiqSegment.isDecoded()) {
            return Optional.of(optiqSegment);
        }
        if (!partitionId.isDecoded()) {
            return Optional.of(partitionId);
        }
        if (!contractEventDate.isDecoded()) {
            return Optional.of(contractEventDate);
        }
        if (!exchangeCode.isDecoded()) {
            return Optional.of(exchangeCode);
        }
        if (!exerStyle.isDecoded()) {
            return Optional.of(exerStyle);
        }
        if (!contractName.isDecoded()) {
            return Optional.of(contractName);
        }
        if (!contractType.isDecoded()) {
            return Optional.of(contractType);
        }
        if (!underlyingType.isDecoded()) {
            return Optional.of(underlyingType);
        }
        if (!priceDecimalsOptional.isDecoded()) {
            return Optional.of(priceDecimalsOptional);
        }
        if (!quantityDecimals.isDecoded()) {
            return Optional.of(quantityDecimals);
        }
        if (!amountDecimals.isDecoded()) {
            return Optional.of(amountDecimals);
        }
        if (!ratioDecimalsOptional.isDecoded()) {
            return Optional.of(ratioDecimalsOptional);
        }
        if (!mainDepositary.isDecoded()) {
            return Optional.of(mainDepositary);
        }
        if (!mic.isDecoded()) {
            return Optional.of(mic);
        }
        if (!countryOfExchange.isDecoded()) {
            return Optional.of(countryOfExchange);
        }
        if (!productCode.isDecoded()) {
            return Optional.of(productCode);
        }
        if (!underlyingMic.isDecoded()) {
            return Optional.of(underlyingMic);
        }
        if (!underlyingIsinCode.isDecoded()) {
            return Optional.of(underlyingIsinCode);
        }
        if (!underlyingExpiry.isDecoded()) {
            return Optional.of(underlyingExpiry);
        }
        if (!orderTypeRules.isDecoded()) {
            return Optional.of(orderTypeRules);
        }
        if (!settlementMethod.isDecoded()) {
            return Optional.of(settlementMethod);
        }
        if (!tradingCurrency.isDecoded()) {
            return Optional.of(tradingCurrency);
        }
        if (!strikePriceDecimalsRatio.isDecoded()) {
            return Optional.of(strikePriceDecimalsRatio);
        }
        if (!mmProtections.isDecoded()) {
            return Optional.of(mmProtections);
        }
        if (!contractTradingType.isDecoded()) {
            return Optional.of(contractTradingType);
        }
        if (!instUnitExp.isDecoded()) {
            return Optional.of(instUnitExp);
        }
        if (!underlyingSubtype.isDecoded()) {
            return Optional.of(underlyingSubtype);
        }
        if (!motherStockIsin.isDecoded()) {
            return Optional.of(motherStockIsin);
        }
        if (!settlementTickSize.isDecoded()) {
            return Optional.of(settlementTickSize);
        }
        if (!edspTickSize.isDecoded()) {
            return Optional.of(edspTickSize);
        }
        if (!underlyingSymbolIndex.isDecoded()) {
            return Optional.of(underlyingSymbolIndex);
        }
        if (!tradingPolicy.isDecoded()) {
            return Optional.of(tradingPolicy);
        }
        if (!referenceSpreadTableId.isDecoded()) {
            return Optional.of(referenceSpreadTableId);
        }
        if (!derivativesMarketModel.isDecoded()) {
            return Optional.of(derivativesMarketModel);
        }
        if (!tradingUnit.isDecoded()) {
            return Optional.of(tradingUnit);
        }
        if (!referencePriceOriginInOpeningCall.isDecoded()) {
            return Optional.of(referencePriceOriginInOpeningCall);
        }
        if (!referencePriceOriginInContinuous.isDecoded()) {
            return Optional.of(referencePriceOriginInContinuous);
        }
        if (!referencePriceOriginInTradingInterruption.isDecoded()) {
            return Optional.of(referencePriceOriginInTradingInterruption);
        }
        if (!collarExpansionFactor.isDecoded()) {
            return Optional.of(collarExpansionFactor);
        }
        if (!mifidiiLiquidFlag.isDecoded()) {
            return Optional.of(mifidiiLiquidFlag);
        }
        if (!pricingAlgorithm.isDecoded()) {
            return Optional.of(pricingAlgorithm);
        }
        if (!lotMultiplier.isDecoded()) {
            return Optional.of(lotMultiplier);
        }
        if (!contractStandingDataMessageContractEmMPropertiesGroups.isDecoded()) {
            return contractStandingDataMessageContractEmMPropertiesGroups.failedAt();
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
            case "MdSeqNum" -> Optional.of(mdSeqNum);
            case "RebroadcastIndicator" -> Optional.of(rebroadcastIndicator);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "OptiqSegment" -> Optional.of(optiqSegment);
            case "PartitionId" -> Optional.of(partitionId);
            case "ContractEventDate" -> Optional.of(contractEventDate);
            case "ExchangeCode" -> Optional.of(exchangeCode);
            case "ExerStyle" -> Optional.of(exerStyle);
            case "ContractName" -> Optional.of(contractName);
            case "ContractType" -> Optional.of(contractType);
            case "UnderlyingType" -> Optional.of(underlyingType);
            case "PriceDecimalsOptional" -> Optional.of(priceDecimalsOptional);
            case "QuantityDecimals" -> Optional.of(quantityDecimals);
            case "AmountDecimals" -> Optional.of(amountDecimals);
            case "RatioDecimalsOptional" -> Optional.of(ratioDecimalsOptional);
            case "MainDepositary" -> Optional.of(mainDepositary);
            case "Mic" -> Optional.of(mic);
            case "CountryOfExchange" -> Optional.of(countryOfExchange);
            case "ProductCode" -> Optional.of(productCode);
            case "UnderlyingMic" -> Optional.of(underlyingMic);
            case "UnderlyingIsinCode" -> Optional.of(underlyingIsinCode);
            case "UnderlyingExpiry" -> Optional.of(underlyingExpiry);
            case "OrderTypeRules" -> Optional.of(orderTypeRules);
            case "SettlementMethod" -> Optional.of(settlementMethod);
            case "TradingCurrency" -> Optional.of(tradingCurrency);
            case "StrikePriceDecimalsRatio" -> Optional.of(strikePriceDecimalsRatio);
            case "MmProtections" -> Optional.of(mmProtections);
            case "ContractTradingType" -> Optional.of(contractTradingType);
            case "InstUnitExp" -> Optional.of(instUnitExp);
            case "UnderlyingSubtype" -> Optional.of(underlyingSubtype);
            case "MotherStockIsin" -> Optional.of(motherStockIsin);
            case "SettlementTickSize" -> Optional.of(settlementTickSize);
            case "EdspTickSize" -> Optional.of(edspTickSize);
            case "UnderlyingSymbolIndex" -> Optional.of(underlyingSymbolIndex);
            case "TradingPolicy" -> Optional.of(tradingPolicy);
            case "ReferenceSpreadTableId" -> Optional.of(referenceSpreadTableId);
            case "DerivativesMarketModel" -> Optional.of(derivativesMarketModel);
            case "TradingUnit" -> Optional.of(tradingUnit);
            case "ReferencePriceOriginInOpeningCall" -> Optional.of(referencePriceOriginInOpeningCall);
            case "ReferencePriceOriginInContinuous" -> Optional.of(referencePriceOriginInContinuous);
            case "ReferencePriceOriginInTradingInterruption" -> Optional.of(referencePriceOriginInTradingInterruption);
            case "CollarExpansionFactor" -> Optional.of(collarExpansionFactor);
            case "MifidiiLiquidFlag" -> Optional.of(mifidiiLiquidFlag);
            case "PricingAlgorithm" -> Optional.of(pricingAlgorithm);
            case "LotMultiplier" -> Optional.of(lotMultiplier);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ContractStandingDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(contractStandingDataMessageContractEmMPropertiesGroups.diffFields(message.contractStandingDataMessageContractEmMPropertiesGroups));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            contractStandingDataMessageContractEmMPropertiesGroups.toFormattedString(builder, options);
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
        contractStandingDataMessageContractEmMPropertiesGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof ContractStandingDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && contractStandingDataMessageContractEmMPropertiesGroups.equals(message.contractStandingDataMessageContractEmMPropertiesGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, contractStandingDataMessageContractEmMPropertiesGroups);
    }
}
