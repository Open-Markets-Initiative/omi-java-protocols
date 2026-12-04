package omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.BasePriceOfUnderlyingAssetField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.CalculationMethodsOfAppraisedPriceAtMaturityField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.DetailsOfRightsField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ElwConversionRateField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ElwFixedPaymentField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ElwGuaranteedRateForPriceDecreasesField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ElwGuaranteedRateForPriceIncreasesField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ElwLpHoldingQuantityField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ElwPaymentAgentField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ElwPaymentDateField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.ElwRightsTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.EnglishNameOfIssuerField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.IndexIdField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.LastTradingDateField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.MarketId1ForUnderlyingAssetsIndicesField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.MarketId2ForUnderlyingAssetsIndicesField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.MarketId3ForUnderlyingAssetsIndicesField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.MarketId4ForUnderlyingAssetsIndicesField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.MarketId5ForUnderlyingAssetsIndicesField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.NameOfIssuerField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.NumbersOfIssuerField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.OptionRightsTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.PaymentMethodsField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.RightsExecutionTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetCompositionRatio1Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetCompositionRatio2Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetCompositionRatio3Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetCompositionRatio4Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetCompositionRatio5Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetTypeCode1Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetTypeCode2Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetTypeCode3Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetTypeCode4Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.fields.UnderlyingAssetTypeCode5Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.securitiesb.exture.v2_018.types.PrintOptions;

/**
 * Represents the SecuritiesElwBatchDataMessage message from the SecuritiesB protocol.
 *
 * <p>ELW Batch Data. Per-issue reference data for Equity Linked Warrants.</p>
 */
public final class SecuritiesElwBatchDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 925;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Elw Batch Data Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 920, 4 };

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Name of issuer such as institutions, exchanges and members.
     */
    private final NameOfIssuerField nameOfIssuer = new NameOfIssuerField();

    /**
     * English name of issuer such as institutions, exchanges and members.
     */
    private final EnglishNameOfIssuerField englishNameOfIssuer = new EnglishNameOfIssuerField();

    /**
     * Numbers of issuer such as institutions, exchanges and members.
     */
    private final NumbersOfIssuerField numbersOfIssuer = new NumbersOfIssuerField();

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     */
    private final MarketId1ForUnderlyingAssetsIndicesField marketId1ForUnderlyingAssetsIndices = new MarketId1ForUnderlyingAssetsIndicesField();

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     */
    private final MarketId2ForUnderlyingAssetsIndicesField marketId2ForUnderlyingAssetsIndices = new MarketId2ForUnderlyingAssetsIndicesField();

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     */
    private final MarketId3ForUnderlyingAssetsIndicesField marketId3ForUnderlyingAssetsIndices = new MarketId3ForUnderlyingAssetsIndicesField();

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     */
    private final MarketId4ForUnderlyingAssetsIndicesField marketId4ForUnderlyingAssetsIndices = new MarketId4ForUnderlyingAssetsIndicesField();

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     */
    private final MarketId5ForUnderlyingAssetsIndicesField marketId5ForUnderlyingAssetsIndices = new MarketId5ForUnderlyingAssetsIndicesField();

    /**
     * Underlying Asset Type Code 1.
     */
    private final UnderlyingAssetTypeCode1Field underlyingAssetTypeCode1 = new UnderlyingAssetTypeCode1Field();

    /**
     * Underlying Asset Type Code 2.
     */
    private final UnderlyingAssetTypeCode2Field underlyingAssetTypeCode2 = new UnderlyingAssetTypeCode2Field();

    /**
     * Underlying Asset Type Code 3.
     */
    private final UnderlyingAssetTypeCode3Field underlyingAssetTypeCode3 = new UnderlyingAssetTypeCode3Field();

    /**
     * Underlying Asset Type Code 4.
     */
    private final UnderlyingAssetTypeCode4Field underlyingAssetTypeCode4 = new UnderlyingAssetTypeCode4Field();

    /**
     * Underlying Asset Type Code 5.
     */
    private final UnderlyingAssetTypeCode5Field underlyingAssetTypeCode5 = new UnderlyingAssetTypeCode5Field();

    /**
     * Underlying Asset Composition Ratio 1.
     */
    private final UnderlyingAssetCompositionRatio1Field underlyingAssetCompositionRatio1 = new UnderlyingAssetCompositionRatio1Field();

    /**
     * Underlying Asset Composition Ratio 2.
     */
    private final UnderlyingAssetCompositionRatio2Field underlyingAssetCompositionRatio2 = new UnderlyingAssetCompositionRatio2Field();

    /**
     * Underlying Asset Composition Ratio 3.
     */
    private final UnderlyingAssetCompositionRatio3Field underlyingAssetCompositionRatio3 = new UnderlyingAssetCompositionRatio3Field();

    /**
     * Underlying Asset Composition Ratio 4.
     */
    private final UnderlyingAssetCompositionRatio4Field underlyingAssetCompositionRatio4 = new UnderlyingAssetCompositionRatio4Field();

    /**
     * Underlying Asset Composition Ratio 5.
     */
    private final UnderlyingAssetCompositionRatio5Field underlyingAssetCompositionRatio5 = new UnderlyingAssetCompositionRatio5Field();

    /**
     * Index ID comprising of 6 digits.
     */
    private final IndexIdField indexId = new IndexIdField();

    /**
     * (Option) Rights_Type Code C: Call P: Put.
     */
    private final OptionRightsTypeCodeField optionRightsTypeCode = new OptionRightsTypeCodeField();

    /**
     * Rights Execution_Type Code A: American E: European Z: Others.
     */
    private final RightsExecutionTypeCodeField rightsExecutionTypeCode = new RightsExecutionTypeCodeField();

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     */
    private final PaymentMethodsField paymentMethods = new PaymentMethodsField();

    /**
     * Last Trading Date.
     */
    private final LastTradingDateField lastTradingDate = new LastTradingDateField();

    /**
     * The date when a payment is being made due to the execution of ELW rights.
     */
    private final ElwPaymentDateField elwPaymentDate = new ElwPaymentDateField();

    /**
     * A price of underlying asset which is a basis for exercise price and issue price.
     */
    private final BasePriceOfUnderlyingAssetField basePriceOfUnderlyingAsset = new BasePriceOfUnderlyingAssetField();

    /**
     * Details of Options/Warrants Rights.
     */
    private final DetailsOfRightsField detailsOfRights = new DetailsOfRightsField();

    /**
     * A ratio of number of equities between ELW and underlying asset.
     */
    private final ElwConversionRateField elwConversionRate = new ElwConversionRateField();

    /**
     * A guaranteed minimum ratio of increase for underlying asset.
     */
    private final ElwGuaranteedRateForPriceIncreasesField elwGuaranteedRateForPriceIncreases = new ElwGuaranteedRateForPriceIncreasesField();

    /**
     * A guaranteed minimum ratio of decrease for underlying asset. In case of knock-out ELW, the ratio is being used to calculate a minimum payment.
     */
    private final ElwGuaranteedRateForPriceDecreasesField elwGuaranteedRateForPriceDecreases = new ElwGuaranteedRateForPriceDecreasesField();

    /**
     * An amount of payment due to an execution of ELW rights.
     */
    private final ElwFixedPaymentField elwFixedPayment = new ElwFixedPaymentField();

    /**
     * The agent which makes a premium payment on a maturity date. (KB Bank, Yeoui-do Branch).
     */
    private final ElwPaymentAgentField elwPaymentAgent = new ElwPaymentAgentField();

    /**
     * A method to calculate an appraised price at maturity.
     */
    private final CalculationMethodsOfAppraisedPriceAtMaturityField calculationMethodsOfAppraisedPriceAtMaturity = new CalculationMethodsOfAppraisedPriceAtMaturityField();

    /**
     * ELW rights type code such as standard and digital. * Digital ELW: An ELW adopting digital option that makes a payment if a price exceeds certain level rather than a profit is being made depends on und.
     */
    private final ElwRightsTypeCodeField elwRightsTypeCode = new ElwRightsTypeCodeField();

    /**
     * An amount of ELW that LP accounts hold.
     */
    private final ElwLpHoldingQuantityField elwLpHoldingQuantity = new ElwLpHoldingQuantityField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, aDesignatedNumberForAnIssue, nameOfIssuer, englishNameOfIssuer, numbersOfIssuer, marketId1ForUnderlyingAssetsIndices, marketId2ForUnderlyingAssetsIndices, marketId3ForUnderlyingAssetsIndices, marketId4ForUnderlyingAssetsIndices, marketId5ForUnderlyingAssetsIndices, underlyingAssetTypeCode1, underlyingAssetTypeCode2, underlyingAssetTypeCode3, underlyingAssetTypeCode4, underlyingAssetTypeCode5, underlyingAssetCompositionRatio1, underlyingAssetCompositionRatio2, underlyingAssetCompositionRatio3, underlyingAssetCompositionRatio4, underlyingAssetCompositionRatio5, indexId, optionRightsTypeCode, rightsExecutionTypeCode, paymentMethods, lastTradingDate, elwPaymentDate, basePriceOfUnderlyingAsset, detailsOfRights, elwConversionRate, elwGuaranteedRateForPriceIncreases, elwGuaranteedRateForPriceDecreases, elwFixedPayment, elwPaymentAgent, calculationMethodsOfAppraisedPriceAtMaturity, elwRightsTypeCode, elwLpHoldingQuantity, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * Name of issuer such as institutions, exchanges and members.
     *
     * @return the NameOfIssuer field
     */
    public NameOfIssuerField nameOfIssuer() {
        return nameOfIssuer;
    }

    /**
     * English name of issuer such as institutions, exchanges and members.
     *
     * @return the EnglishNameOfIssuer field
     */
    public EnglishNameOfIssuerField englishNameOfIssuer() {
        return englishNameOfIssuer;
    }

    /**
     * Numbers of issuer such as institutions, exchanges and members.
     *
     * @return the NumbersOfIssuer field
     */
    public NumbersOfIssuerField numbersOfIssuer() {
        return numbersOfIssuer;
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * @return the MarketId1ForUnderlyingAssetsIndices field
     */
    public MarketId1ForUnderlyingAssetsIndicesField marketId1ForUnderlyingAssetsIndices() {
        return marketId1ForUnderlyingAssetsIndices;
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * @return the MarketId2ForUnderlyingAssetsIndices field
     */
    public MarketId2ForUnderlyingAssetsIndicesField marketId2ForUnderlyingAssetsIndices() {
        return marketId2ForUnderlyingAssetsIndices;
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * @return the MarketId3ForUnderlyingAssetsIndices field
     */
    public MarketId3ForUnderlyingAssetsIndicesField marketId3ForUnderlyingAssetsIndices() {
        return marketId3ForUnderlyingAssetsIndices;
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * @return the MarketId4ForUnderlyingAssetsIndices field
     */
    public MarketId4ForUnderlyingAssetsIndicesField marketId4ForUnderlyingAssetsIndices() {
        return marketId4ForUnderlyingAssetsIndices;
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * @return the MarketId5ForUnderlyingAssetsIndices field
     */
    public MarketId5ForUnderlyingAssetsIndicesField marketId5ForUnderlyingAssetsIndices() {
        return marketId5ForUnderlyingAssetsIndices;
    }

    /**
     * Underlying Asset Type Code 1.
     *
     * @return the UnderlyingAssetTypeCode1 field
     */
    public UnderlyingAssetTypeCode1Field underlyingAssetTypeCode1() {
        return underlyingAssetTypeCode1;
    }

    /**
     * Underlying Asset Type Code 2.
     *
     * @return the UnderlyingAssetTypeCode2 field
     */
    public UnderlyingAssetTypeCode2Field underlyingAssetTypeCode2() {
        return underlyingAssetTypeCode2;
    }

    /**
     * Underlying Asset Type Code 3.
     *
     * @return the UnderlyingAssetTypeCode3 field
     */
    public UnderlyingAssetTypeCode3Field underlyingAssetTypeCode3() {
        return underlyingAssetTypeCode3;
    }

    /**
     * Underlying Asset Type Code 4.
     *
     * @return the UnderlyingAssetTypeCode4 field
     */
    public UnderlyingAssetTypeCode4Field underlyingAssetTypeCode4() {
        return underlyingAssetTypeCode4;
    }

    /**
     * Underlying Asset Type Code 5.
     *
     * @return the UnderlyingAssetTypeCode5 field
     */
    public UnderlyingAssetTypeCode5Field underlyingAssetTypeCode5() {
        return underlyingAssetTypeCode5;
    }

    /**
     * Underlying Asset Composition Ratio 1.
     *
     * @return the UnderlyingAssetCompositionRatio1 field
     */
    public UnderlyingAssetCompositionRatio1Field underlyingAssetCompositionRatio1() {
        return underlyingAssetCompositionRatio1;
    }

    /**
     * Underlying Asset Composition Ratio 2.
     *
     * @return the UnderlyingAssetCompositionRatio2 field
     */
    public UnderlyingAssetCompositionRatio2Field underlyingAssetCompositionRatio2() {
        return underlyingAssetCompositionRatio2;
    }

    /**
     * Underlying Asset Composition Ratio 3.
     *
     * @return the UnderlyingAssetCompositionRatio3 field
     */
    public UnderlyingAssetCompositionRatio3Field underlyingAssetCompositionRatio3() {
        return underlyingAssetCompositionRatio3;
    }

    /**
     * Underlying Asset Composition Ratio 4.
     *
     * @return the UnderlyingAssetCompositionRatio4 field
     */
    public UnderlyingAssetCompositionRatio4Field underlyingAssetCompositionRatio4() {
        return underlyingAssetCompositionRatio4;
    }

    /**
     * Underlying Asset Composition Ratio 5.
     *
     * @return the UnderlyingAssetCompositionRatio5 field
     */
    public UnderlyingAssetCompositionRatio5Field underlyingAssetCompositionRatio5() {
        return underlyingAssetCompositionRatio5;
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * @return the IndexId field
     */
    public IndexIdField indexId() {
        return indexId;
    }

    /**
     * (Option) Rights_Type Code C: Call P: Put.
     *
     * @return the OptionRightsTypeCode field
     */
    public OptionRightsTypeCodeField optionRightsTypeCode() {
        return optionRightsTypeCode;
    }

    /**
     * Rights Execution_Type Code A: American E: European Z: Others.
     *
     * @return the RightsExecutionTypeCode field
     */
    public RightsExecutionTypeCodeField rightsExecutionTypeCode() {
        return rightsExecutionTypeCode;
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the PaymentMethods field
     */
    public PaymentMethodsField paymentMethods() {
        return paymentMethods;
    }

    /**
     * Last Trading Date.
     *
     * @return the LastTradingDate field
     */
    public LastTradingDateField lastTradingDate() {
        return lastTradingDate;
    }

    /**
     * The date when a payment is being made due to the execution of ELW rights.
     *
     * @return the ElwPaymentDate field
     */
    public ElwPaymentDateField elwPaymentDate() {
        return elwPaymentDate;
    }

    /**
     * A price of underlying asset which is a basis for exercise price and issue price.
     *
     * @return the BasePriceOfUnderlyingAsset field
     */
    public BasePriceOfUnderlyingAssetField basePriceOfUnderlyingAsset() {
        return basePriceOfUnderlyingAsset;
    }

    /**
     * Details of Options/Warrants Rights.
     *
     * @return the DetailsOfRights field
     */
    public DetailsOfRightsField detailsOfRights() {
        return detailsOfRights;
    }

    /**
     * A ratio of number of equities between ELW and underlying asset.
     *
     * @return the ElwConversionRate field
     */
    public ElwConversionRateField elwConversionRate() {
        return elwConversionRate;
    }

    /**
     * A guaranteed minimum ratio of increase for underlying asset.
     *
     * @return the ElwGuaranteedRateForPriceIncreases field
     */
    public ElwGuaranteedRateForPriceIncreasesField elwGuaranteedRateForPriceIncreases() {
        return elwGuaranteedRateForPriceIncreases;
    }

    /**
     * A guaranteed minimum ratio of decrease for underlying asset. In case of knock-out ELW, the ratio is being used to calculate a minimum payment.
     *
     * @return the ElwGuaranteedRateForPriceDecreases field
     */
    public ElwGuaranteedRateForPriceDecreasesField elwGuaranteedRateForPriceDecreases() {
        return elwGuaranteedRateForPriceDecreases;
    }

    /**
     * An amount of payment due to an execution of ELW rights.
     *
     * @return the ElwFixedPayment field
     */
    public ElwFixedPaymentField elwFixedPayment() {
        return elwFixedPayment;
    }

    /**
     * The agent which makes a premium payment on a maturity date. (KB Bank, Yeoui-do Branch).
     *
     * @return the ElwPaymentAgent field
     */
    public ElwPaymentAgentField elwPaymentAgent() {
        return elwPaymentAgent;
    }

    /**
     * A method to calculate an appraised price at maturity.
     *
     * @return the CalculationMethodsOfAppraisedPriceAtMaturity field
     */
    public CalculationMethodsOfAppraisedPriceAtMaturityField calculationMethodsOfAppraisedPriceAtMaturity() {
        return calculationMethodsOfAppraisedPriceAtMaturity;
    }

    /**
     * ELW rights type code such as standard and digital. * Digital ELW: An ELW adopting digital option that makes a payment if a price exceeds certain level rather than a profit is being made depends on und.
     *
     * @return the ElwRightsTypeCode field
     */
    public ElwRightsTypeCodeField elwRightsTypeCode() {
        return elwRightsTypeCode;
    }

    /**
     * An amount of ELW that LP accounts hold.
     *
     * @return the ElwLpHoldingQuantity field
     */
    public ElwLpHoldingQuantityField elwLpHoldingQuantity() {
        return elwLpHoldingQuantity;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!nameOfIssuer.parse(data, cursor)) {
            return false;
        }
        cursor += NameOfIssuerField.BYTE_LENGTH;
        if (!englishNameOfIssuer.parse(data, cursor)) {
            return false;
        }
        cursor += EnglishNameOfIssuerField.BYTE_LENGTH;
        if (!numbersOfIssuer.parse(data, cursor)) {
            return false;
        }
        cursor += NumbersOfIssuerField.BYTE_LENGTH;
        if (!marketId1ForUnderlyingAssetsIndices.parse(data, cursor)) {
            return false;
        }
        cursor += MarketId1ForUnderlyingAssetsIndicesField.BYTE_LENGTH;
        if (!marketId2ForUnderlyingAssetsIndices.parse(data, cursor)) {
            return false;
        }
        cursor += MarketId2ForUnderlyingAssetsIndicesField.BYTE_LENGTH;
        if (!marketId3ForUnderlyingAssetsIndices.parse(data, cursor)) {
            return false;
        }
        cursor += MarketId3ForUnderlyingAssetsIndicesField.BYTE_LENGTH;
        if (!marketId4ForUnderlyingAssetsIndices.parse(data, cursor)) {
            return false;
        }
        cursor += MarketId4ForUnderlyingAssetsIndicesField.BYTE_LENGTH;
        if (!marketId5ForUnderlyingAssetsIndices.parse(data, cursor)) {
            return false;
        }
        cursor += MarketId5ForUnderlyingAssetsIndicesField.BYTE_LENGTH;
        if (!underlyingAssetTypeCode1.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetTypeCode1Field.BYTE_LENGTH;
        if (!underlyingAssetTypeCode2.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetTypeCode2Field.BYTE_LENGTH;
        if (!underlyingAssetTypeCode3.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetTypeCode3Field.BYTE_LENGTH;
        if (!underlyingAssetTypeCode4.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetTypeCode4Field.BYTE_LENGTH;
        if (!underlyingAssetTypeCode5.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetTypeCode5Field.BYTE_LENGTH;
        if (!underlyingAssetCompositionRatio1.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetCompositionRatio1Field.BYTE_LENGTH;
        if (!underlyingAssetCompositionRatio2.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetCompositionRatio2Field.BYTE_LENGTH;
        if (!underlyingAssetCompositionRatio3.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetCompositionRatio3Field.BYTE_LENGTH;
        if (!underlyingAssetCompositionRatio4.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetCompositionRatio4Field.BYTE_LENGTH;
        if (!underlyingAssetCompositionRatio5.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingAssetCompositionRatio5Field.BYTE_LENGTH;
        if (!indexId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexIdField.BYTE_LENGTH;
        if (!optionRightsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += OptionRightsTypeCodeField.BYTE_LENGTH;
        if (!rightsExecutionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += RightsExecutionTypeCodeField.BYTE_LENGTH;
        if (!paymentMethods.parse(data, cursor)) {
            return false;
        }
        cursor += PaymentMethodsField.BYTE_LENGTH;
        if (!lastTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradingDateField.BYTE_LENGTH;
        if (!elwPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += ElwPaymentDateField.BYTE_LENGTH;
        if (!basePriceOfUnderlyingAsset.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceOfUnderlyingAssetField.BYTE_LENGTH;
        if (!detailsOfRights.parse(data, cursor)) {
            return false;
        }
        cursor += DetailsOfRightsField.BYTE_LENGTH;
        if (!elwConversionRate.parse(data, cursor)) {
            return false;
        }
        cursor += ElwConversionRateField.BYTE_LENGTH;
        if (!elwGuaranteedRateForPriceIncreases.parse(data, cursor)) {
            return false;
        }
        cursor += ElwGuaranteedRateForPriceIncreasesField.BYTE_LENGTH;
        if (!elwGuaranteedRateForPriceDecreases.parse(data, cursor)) {
            return false;
        }
        cursor += ElwGuaranteedRateForPriceDecreasesField.BYTE_LENGTH;
        if (!elwFixedPayment.parse(data, cursor)) {
            return false;
        }
        cursor += ElwFixedPaymentField.BYTE_LENGTH;
        if (!elwPaymentAgent.parse(data, cursor)) {
            return false;
        }
        cursor += ElwPaymentAgentField.BYTE_LENGTH;
        if (!calculationMethodsOfAppraisedPriceAtMaturity.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationMethodsOfAppraisedPriceAtMaturityField.BYTE_LENGTH;
        if (!elwRightsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ElwRightsTypeCodeField.BYTE_LENGTH;
        if (!elwLpHoldingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += ElwLpHoldingQuantityField.BYTE_LENGTH;
        cursor += 4; // padding
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = nameOfIssuer.encode(data, cursor);
        cursor = englishNameOfIssuer.encode(data, cursor);
        cursor = numbersOfIssuer.encode(data, cursor);
        cursor = marketId1ForUnderlyingAssetsIndices.encode(data, cursor);
        cursor = marketId2ForUnderlyingAssetsIndices.encode(data, cursor);
        cursor = marketId3ForUnderlyingAssetsIndices.encode(data, cursor);
        cursor = marketId4ForUnderlyingAssetsIndices.encode(data, cursor);
        cursor = marketId5ForUnderlyingAssetsIndices.encode(data, cursor);
        cursor = underlyingAssetTypeCode1.encode(data, cursor);
        cursor = underlyingAssetTypeCode2.encode(data, cursor);
        cursor = underlyingAssetTypeCode3.encode(data, cursor);
        cursor = underlyingAssetTypeCode4.encode(data, cursor);
        cursor = underlyingAssetTypeCode5.encode(data, cursor);
        cursor = underlyingAssetCompositionRatio1.encode(data, cursor);
        cursor = underlyingAssetCompositionRatio2.encode(data, cursor);
        cursor = underlyingAssetCompositionRatio3.encode(data, cursor);
        cursor = underlyingAssetCompositionRatio4.encode(data, cursor);
        cursor = underlyingAssetCompositionRatio5.encode(data, cursor);
        cursor = indexId.encode(data, cursor);
        cursor = optionRightsTypeCode.encode(data, cursor);
        cursor = rightsExecutionTypeCode.encode(data, cursor);
        cursor = paymentMethods.encode(data, cursor);
        cursor = lastTradingDate.encode(data, cursor);
        cursor = elwPaymentDate.encode(data, cursor);
        cursor = basePriceOfUnderlyingAsset.encode(data, cursor);
        cursor = detailsOfRights.encode(data, cursor);
        cursor = elwConversionRate.encode(data, cursor);
        cursor = elwGuaranteedRateForPriceIncreases.encode(data, cursor);
        cursor = elwGuaranteedRateForPriceDecreases.encode(data, cursor);
        cursor = elwFixedPayment.encode(data, cursor);
        cursor = elwPaymentAgent.encode(data, cursor);
        cursor = calculationMethodsOfAppraisedPriceAtMaturity.encode(data, cursor);
        cursor = elwRightsTypeCode.encode(data, cursor);
        cursor = elwLpHoldingQuantity.encode(data, cursor);
        if (buffer != null && buffer.length >= 924) {
            System.arraycopy(buffer, 920, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = endKeyword.encode(data, cursor);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "NameOfIssuer" -> Optional.of(nameOfIssuer);
            case "EnglishNameOfIssuer" -> Optional.of(englishNameOfIssuer);
            case "NumbersOfIssuer" -> Optional.of(numbersOfIssuer);
            case "MarketId1ForUnderlyingAssetsIndices" -> Optional.of(marketId1ForUnderlyingAssetsIndices);
            case "MarketId2ForUnderlyingAssetsIndices" -> Optional.of(marketId2ForUnderlyingAssetsIndices);
            case "MarketId3ForUnderlyingAssetsIndices" -> Optional.of(marketId3ForUnderlyingAssetsIndices);
            case "MarketId4ForUnderlyingAssetsIndices" -> Optional.of(marketId4ForUnderlyingAssetsIndices);
            case "MarketId5ForUnderlyingAssetsIndices" -> Optional.of(marketId5ForUnderlyingAssetsIndices);
            case "UnderlyingAssetTypeCode1" -> Optional.of(underlyingAssetTypeCode1);
            case "UnderlyingAssetTypeCode2" -> Optional.of(underlyingAssetTypeCode2);
            case "UnderlyingAssetTypeCode3" -> Optional.of(underlyingAssetTypeCode3);
            case "UnderlyingAssetTypeCode4" -> Optional.of(underlyingAssetTypeCode4);
            case "UnderlyingAssetTypeCode5" -> Optional.of(underlyingAssetTypeCode5);
            case "UnderlyingAssetCompositionRatio1" -> Optional.of(underlyingAssetCompositionRatio1);
            case "UnderlyingAssetCompositionRatio2" -> Optional.of(underlyingAssetCompositionRatio2);
            case "UnderlyingAssetCompositionRatio3" -> Optional.of(underlyingAssetCompositionRatio3);
            case "UnderlyingAssetCompositionRatio4" -> Optional.of(underlyingAssetCompositionRatio4);
            case "UnderlyingAssetCompositionRatio5" -> Optional.of(underlyingAssetCompositionRatio5);
            case "IndexId" -> Optional.of(indexId);
            case "OptionRightsTypeCode" -> Optional.of(optionRightsTypeCode);
            case "RightsExecutionTypeCode" -> Optional.of(rightsExecutionTypeCode);
            case "PaymentMethods" -> Optional.of(paymentMethods);
            case "LastTradingDate" -> Optional.of(lastTradingDate);
            case "ElwPaymentDate" -> Optional.of(elwPaymentDate);
            case "BasePriceOfUnderlyingAsset" -> Optional.of(basePriceOfUnderlyingAsset);
            case "DetailsOfRights" -> Optional.of(detailsOfRights);
            case "ElwConversionRate" -> Optional.of(elwConversionRate);
            case "ElwGuaranteedRateForPriceIncreases" -> Optional.of(elwGuaranteedRateForPriceIncreases);
            case "ElwGuaranteedRateForPriceDecreases" -> Optional.of(elwGuaranteedRateForPriceDecreases);
            case "ElwFixedPayment" -> Optional.of(elwFixedPayment);
            case "ElwPaymentAgent" -> Optional.of(elwPaymentAgent);
            case "CalculationMethodsOfAppraisedPriceAtMaturity" -> Optional.of(calculationMethodsOfAppraisedPriceAtMaturity);
            case "ElwRightsTypeCode" -> Optional.of(elwRightsTypeCode);
            case "ElwLpHoldingQuantity" -> Optional.of(elwLpHoldingQuantity);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesElwBatchDataMessage message)) {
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
        if (!(other instanceof SecuritiesElwBatchDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
