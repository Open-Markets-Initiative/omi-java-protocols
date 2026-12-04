package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AbbreviatedIssueNameField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AbbreviatedIssueNameInEnField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AmortizationTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BasePriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BondCategoryCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BondGuaranteedTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BondIssuanceRateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BondListingTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BusinessDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CouponPaymentDateTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CouponPaymentTimingCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CouponPaymentTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CouponRateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DecimalPointOfCouponTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.InterestPaymentField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.InvestmentCautionBondTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IssueDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IssuingAmountField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LiquidationTradeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ListedAmountField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ListingDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MarketOperationProductIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MonthlyCycleOfCouponPaymentField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.NextCouponPaymentDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.NumberOfAmortizationField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.NumberOfMonthsForGraceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.PerpetualBondMaturityStructureStatusField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.PreIssueSaleCouponPaymentTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.PriorCouponPaymentDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RedemptionDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RedemptionRatioAtMaturityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RetailBondTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SaleDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.StripBondTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TotalNumberOfInstrumentsOfTheContractField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.TradingHaltField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the BondsBatchDataMessage message from the EquityDerivatives protocol.
 *
 * <p>Bonds Batch Data. Per-issue reference data dumped at start-of-day for General Bonds, KTB, and Baby Bonds.</p>
 */
public final class BondsBatchDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 303;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bonds Batch Data Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * - Total number of instruments per each Information Category.
     */
    private final TotalNumberOfInstrumentsOfTheContractField totalNumberOfInstrumentsOfTheContract = new TotalNumberOfInstrumentsOfTheContractField();

    /**
     * Business Date.
     */
    private final BusinessDateField businessDate = new BusinessDateField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * BA: Financial Bonds CA: Corporate Bonds ET: Municipal Bonds EC: Others GA: KTB MA: MSB.
     */
    private final RetailBondTypeCodeField retailBondTypeCode = new RetailBondTypeCodeField();

    /**
     * Abbreviated issue Name.
     */
    private final AbbreviatedIssueNameField abbreviatedIssueName = new AbbreviatedIssueNameField();

    /**
     * Abbreviated issue Name in EN.
     */
    private final AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn = new AbbreviatedIssueNameInEnField();

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     */
    private final MarketOperationProductIdField marketOperationProductId = new MarketOperationProductIdField();

    /**
     * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed.
     */
    private final BondListingTypeCodeField bondListingTypeCode = new BondListingTypeCodeField();

    /**
     * Category code.
     */
    private final BondCategoryCodeField bondCategoryCode = new BondCategoryCodeField();

    /**
     * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond.
     */
    private final BondGuaranteedTypeCodeField bondGuaranteedTypeCode = new BondGuaranteedTypeCodeField();

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Others 21.
     */
    private final CouponPaymentTypeCodeField couponPaymentTypeCode = new CouponPaymentTypeCodeField();

    /**
     * Listing Date of derivatives(CLASS) or issues.
     */
    private final ListingDateField listingDate = new ListingDateField();

    /**
     * Issue Date.
     */
    private final IssueDateField issueDate = new IssueDateField();

    /**
     * Redemption Date.
     */
    private final RedemptionDateField redemptionDate = new RedemptionDateField();

    /**
     * Sale Date.
     */
    private final SaleDateField saleDate = new SaleDateField();

    /**
     * Issuance rate of Bond.
     */
    private final BondIssuanceRateField bondIssuanceRate = new BondIssuanceRateField();

    /**
     * A coupon rate=an amount of yearly interest/A bond's face value.
     */
    private final CouponRateField couponRate = new CouponRateField();

    /**
     * 0: Irregular 0: Coupon Bond, Compound Interest Bond and others are not transmitted.
     */
    private final MonthlyCycleOfCouponPaymentField monthlyCycleOfCouponPayment = new MonthlyCycleOfCouponPaymentField();

    /**
     * 1: Paid in advance 2: Paid afterwards.
     */
    private final CouponPaymentTimingCodeField couponPaymentTimingCode = new CouponPaymentTimingCodeField();

    /**
     * 1: Issuing date 2: Redemption date.
     */
    private final InterestPaymentField interestPayment = new InterestPaymentField();

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date.
     */
    private final CouponPaymentDateTypeCodeField couponPaymentDateTypeCode = new CouponPaymentDateTypeCodeField();

    /**
     * 0: No 1: Floor 2: Ceiling 3: Rounding up.
     */
    private final DecimalPointOfCouponTypeCodeField decimalPointOfCouponTypeCode = new DecimalPointOfCouponTypeCodeField();

    /**
     * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types).
     */
    private final PreIssueSaleCouponPaymentTypeCodeField preIssueSaleCouponPaymentTypeCode = new PreIssueSaleCouponPaymentTypeCodeField();

    /**
     * Issuing Amount.
     */
    private final IssuingAmountField issuingAmount = new IssuingAmountField();

    /**
     * Listed Amount.
     */
    private final ListedAmountField listedAmount = new ListedAmountField();

    /**
     * Redemption Ratio at Maturity.
     */
    private final RedemptionRatioAtMaturityField redemptionRatioAtMaturity = new RedemptionRatioAtMaturityField();

    /**
     * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment.
     */
    private final AmortizationTypeCodeField amortizationTypeCode = new AmortizationTypeCodeField();

    /**
     * Number of Months for Grace.
     */
    private final NumberOfMonthsForGraceField numberOfMonthsForGrace = new NumberOfMonthsForGraceField();

    /**
     * Number of Amortization.
     */
    private final NumberOfAmortizationField numberOfAmortization = new NumberOfAmortizationField();

    /**
     * Y/N to Trading Halt.
     */
    private final TradingHaltField tradingHalt = new TradingHaltField();

    /**
     * Prior Coupon Payment Date.
     */
    private final PriorCouponPaymentDateField priorCouponPaymentDate = new PriorCouponPaymentDateField();

    /**
     * Next Coupon Payment Date.
     */
    private final NextCouponPaymentDateField nextCouponPaymentDate = new NextCouponPaymentDateField();

    /**
     * Perpetual Bond_Maturity Structure Status Y: Applicable N: Not Applicable.
     */
    private final PerpetualBondMaturityStructureStatusField perpetualBondMaturityStructureStatus = new PerpetualBondMaturityStructureStatusField();

    /**
     * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest.
     */
    private final StripBondTypeCodeField stripBondTypeCode = new StripBondTypeCodeField();

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     */
    private final BasePriceField basePrice = new BasePriceField();

    /**
     * Liquidation Trade.
     */
    private final LiquidationTradeField liquidationTrade = new LiquidationTradeField();

    /**
     * Investment caution Bond Type Code 0: N/A 1: Designation Alert 2: Designation.
     */
    private final InvestmentCautionBondTypeCodeField investmentCautionBondTypeCode = new InvestmentCautionBondTypeCodeField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, totalNumberOfInstrumentsOfTheContract, businessDate, isinCode, aDesignatedNumberForAnIssue, retailBondTypeCode, abbreviatedIssueName, abbreviatedIssueNameInEn, marketOperationProductId, bondListingTypeCode, bondCategoryCode, bondGuaranteedTypeCode, couponPaymentTypeCode, listingDate, issueDate, redemptionDate, saleDate, bondIssuanceRate, couponRate, monthlyCycleOfCouponPayment, couponPaymentTimingCode, interestPayment, couponPaymentDateTypeCode, decimalPointOfCouponTypeCode, preIssueSaleCouponPaymentTypeCode, issuingAmount, listedAmount, redemptionRatioAtMaturity, amortizationTypeCode, numberOfMonthsForGrace, numberOfAmortization, tradingHalt, priorCouponPaymentDate, nextCouponPaymentDate, perpetualBondMaturityStructureStatus, stripBondTypeCode, basePrice, liquidationTrade, investmentCautionBondTypeCode, endKeyword);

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
     * - Total number of instruments per each Information Category.
     *
     * @return the TotalNumberOfInstrumentsOfTheContract field
     */
    public TotalNumberOfInstrumentsOfTheContractField totalNumberOfInstrumentsOfTheContract() {
        return totalNumberOfInstrumentsOfTheContract;
    }

    /**
     * Business Date.
     *
     * @return the BusinessDate field
     */
    public BusinessDateField businessDate() {
        return businessDate;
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
     * BA: Financial Bonds CA: Corporate Bonds ET: Municipal Bonds EC: Others GA: KTB MA: MSB.
     *
     * @return the RetailBondTypeCode field
     */
    public RetailBondTypeCodeField retailBondTypeCode() {
        return retailBondTypeCode;
    }

    /**
     * Abbreviated issue Name.
     *
     * @return the AbbreviatedIssueName field
     */
    public AbbreviatedIssueNameField abbreviatedIssueName() {
        return abbreviatedIssueName;
    }

    /**
     * Abbreviated issue Name in EN.
     *
     * @return the AbbreviatedIssueNameInEn field
     */
    public AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn() {
        return abbreviatedIssueNameInEn;
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * @return the MarketOperationProductId field
     */
    public MarketOperationProductIdField marketOperationProductId() {
        return marketOperationProductId;
    }

    /**
     * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed.
     *
     * @return the BondListingTypeCode field
     */
    public BondListingTypeCodeField bondListingTypeCode() {
        return bondListingTypeCode;
    }

    /**
     * Category code.
     *
     * @return the BondCategoryCode field
     */
    public BondCategoryCodeField bondCategoryCode() {
        return bondCategoryCode;
    }

    /**
     * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond.
     *
     * @return the BondGuaranteedTypeCode field
     */
    public BondGuaranteedTypeCodeField bondGuaranteedTypeCode() {
        return bondGuaranteedTypeCode;
    }

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Others 21.
     *
     * @return the CouponPaymentTypeCode field
     */
    public CouponPaymentTypeCodeField couponPaymentTypeCode() {
        return couponPaymentTypeCode;
    }

    /**
     * Listing Date of derivatives(CLASS) or issues.
     *
     * @return the ListingDate field
     */
    public ListingDateField listingDate() {
        return listingDate;
    }

    /**
     * Issue Date.
     *
     * @return the IssueDate field
     */
    public IssueDateField issueDate() {
        return issueDate;
    }

    /**
     * Redemption Date.
     *
     * @return the RedemptionDate field
     */
    public RedemptionDateField redemptionDate() {
        return redemptionDate;
    }

    /**
     * Sale Date.
     *
     * @return the SaleDate field
     */
    public SaleDateField saleDate() {
        return saleDate;
    }

    /**
     * Issuance rate of Bond.
     *
     * @return the BondIssuanceRate field
     */
    public BondIssuanceRateField bondIssuanceRate() {
        return bondIssuanceRate;
    }

    /**
     * A coupon rate=an amount of yearly interest/A bond's face value.
     *
     * @return the CouponRate field
     */
    public CouponRateField couponRate() {
        return couponRate;
    }

    /**
     * 0: Irregular 0: Coupon Bond, Compound Interest Bond and others are not transmitted.
     *
     * @return the MonthlyCycleOfCouponPayment field
     */
    public MonthlyCycleOfCouponPaymentField monthlyCycleOfCouponPayment() {
        return monthlyCycleOfCouponPayment;
    }

    /**
     * 1: Paid in advance 2: Paid afterwards.
     *
     * @return the CouponPaymentTimingCode field
     */
    public CouponPaymentTimingCodeField couponPaymentTimingCode() {
        return couponPaymentTimingCode;
    }

    /**
     * 1: Issuing date 2: Redemption date.
     *
     * @return the InterestPayment field
     */
    public InterestPaymentField interestPayment() {
        return interestPayment;
    }

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date.
     *
     * @return the CouponPaymentDateTypeCode field
     */
    public CouponPaymentDateTypeCodeField couponPaymentDateTypeCode() {
        return couponPaymentDateTypeCode;
    }

    /**
     * 0: No 1: Floor 2: Ceiling 3: Rounding up.
     *
     * @return the DecimalPointOfCouponTypeCode field
     */
    public DecimalPointOfCouponTypeCodeField decimalPointOfCouponTypeCode() {
        return decimalPointOfCouponTypeCode;
    }

    /**
     * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types).
     *
     * @return the PreIssueSaleCouponPaymentTypeCode field
     */
    public PreIssueSaleCouponPaymentTypeCodeField preIssueSaleCouponPaymentTypeCode() {
        return preIssueSaleCouponPaymentTypeCode;
    }

    /**
     * Issuing Amount.
     *
     * @return the IssuingAmount field
     */
    public IssuingAmountField issuingAmount() {
        return issuingAmount;
    }

    /**
     * Listed Amount.
     *
     * @return the ListedAmount field
     */
    public ListedAmountField listedAmount() {
        return listedAmount;
    }

    /**
     * Redemption Ratio at Maturity.
     *
     * @return the RedemptionRatioAtMaturity field
     */
    public RedemptionRatioAtMaturityField redemptionRatioAtMaturity() {
        return redemptionRatioAtMaturity;
    }

    /**
     * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment.
     *
     * @return the AmortizationTypeCode field
     */
    public AmortizationTypeCodeField amortizationTypeCode() {
        return amortizationTypeCode;
    }

    /**
     * Number of Months for Grace.
     *
     * @return the NumberOfMonthsForGrace field
     */
    public NumberOfMonthsForGraceField numberOfMonthsForGrace() {
        return numberOfMonthsForGrace;
    }

    /**
     * Number of Amortization.
     *
     * @return the NumberOfAmortization field
     */
    public NumberOfAmortizationField numberOfAmortization() {
        return numberOfAmortization;
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the TradingHalt field
     */
    public TradingHaltField tradingHalt() {
        return tradingHalt;
    }

    /**
     * Prior Coupon Payment Date.
     *
     * @return the PriorCouponPaymentDate field
     */
    public PriorCouponPaymentDateField priorCouponPaymentDate() {
        return priorCouponPaymentDate;
    }

    /**
     * Next Coupon Payment Date.
     *
     * @return the NextCouponPaymentDate field
     */
    public NextCouponPaymentDateField nextCouponPaymentDate() {
        return nextCouponPaymentDate;
    }

    /**
     * Perpetual Bond_Maturity Structure Status Y: Applicable N: Not Applicable.
     *
     * @return the PerpetualBondMaturityStructureStatus field
     */
    public PerpetualBondMaturityStructureStatusField perpetualBondMaturityStructureStatus() {
        return perpetualBondMaturityStructureStatus;
    }

    /**
     * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest.
     *
     * @return the StripBondTypeCode field
     */
    public StripBondTypeCodeField stripBondTypeCode() {
        return stripBondTypeCode;
    }

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     *
     * @return the BasePrice field
     */
    public BasePriceField basePrice() {
        return basePrice;
    }

    /**
     * Liquidation Trade.
     *
     * @return the LiquidationTrade field
     */
    public LiquidationTradeField liquidationTrade() {
        return liquidationTrade;
    }

    /**
     * Investment caution Bond Type Code 0: N/A 1: Designation Alert 2: Designation.
     *
     * @return the InvestmentCautionBondTypeCode field
     */
    public InvestmentCautionBondTypeCodeField investmentCautionBondTypeCode() {
        return investmentCautionBondTypeCode;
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
        if (!totalNumberOfInstrumentsOfTheContract.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfInstrumentsOfTheContractField.BYTE_LENGTH;
        if (!businessDate.parse(data, cursor)) {
            return false;
        }
        cursor += BusinessDateField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!retailBondTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += RetailBondTypeCodeField.BYTE_LENGTH;
        if (!abbreviatedIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameField.BYTE_LENGTH;
        if (!abbreviatedIssueNameInEn.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameInEnField.BYTE_LENGTH;
        if (!marketOperationProductId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOperationProductIdField.BYTE_LENGTH;
        if (!bondListingTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondListingTypeCodeField.BYTE_LENGTH;
        if (!bondCategoryCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondCategoryCodeField.BYTE_LENGTH;
        if (!bondGuaranteedTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondGuaranteedTypeCodeField.BYTE_LENGTH;
        if (!couponPaymentTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPaymentTypeCodeField.BYTE_LENGTH;
        if (!listingDate.parse(data, cursor)) {
            return false;
        }
        cursor += ListingDateField.BYTE_LENGTH;
        if (!issueDate.parse(data, cursor)) {
            return false;
        }
        cursor += IssueDateField.BYTE_LENGTH;
        if (!redemptionDate.parse(data, cursor)) {
            return false;
        }
        cursor += RedemptionDateField.BYTE_LENGTH;
        if (!saleDate.parse(data, cursor)) {
            return false;
        }
        cursor += SaleDateField.BYTE_LENGTH;
        if (!bondIssuanceRate.parse(data, cursor)) {
            return false;
        }
        cursor += BondIssuanceRateField.BYTE_LENGTH;
        if (!couponRate.parse(data, cursor)) {
            return false;
        }
        cursor += CouponRateField.BYTE_LENGTH;
        if (!monthlyCycleOfCouponPayment.parse(data, cursor)) {
            return false;
        }
        cursor += MonthlyCycleOfCouponPaymentField.BYTE_LENGTH;
        if (!couponPaymentTimingCode.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPaymentTimingCodeField.BYTE_LENGTH;
        if (!interestPayment.parse(data, cursor)) {
            return false;
        }
        cursor += InterestPaymentField.BYTE_LENGTH;
        if (!couponPaymentDateTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPaymentDateTypeCodeField.BYTE_LENGTH;
        if (!decimalPointOfCouponTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalPointOfCouponTypeCodeField.BYTE_LENGTH;
        if (!preIssueSaleCouponPaymentTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += PreIssueSaleCouponPaymentTypeCodeField.BYTE_LENGTH;
        if (!issuingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingAmountField.BYTE_LENGTH;
        if (!listedAmount.parse(data, cursor)) {
            return false;
        }
        cursor += ListedAmountField.BYTE_LENGTH;
        if (!redemptionRatioAtMaturity.parse(data, cursor)) {
            return false;
        }
        cursor += RedemptionRatioAtMaturityField.BYTE_LENGTH;
        if (!amortizationTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += AmortizationTypeCodeField.BYTE_LENGTH;
        if (!numberOfMonthsForGrace.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMonthsForGraceField.BYTE_LENGTH;
        if (!numberOfAmortization.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfAmortizationField.BYTE_LENGTH;
        if (!tradingHalt.parse(data, cursor)) {
            return false;
        }
        cursor += TradingHaltField.BYTE_LENGTH;
        if (!priorCouponPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += PriorCouponPaymentDateField.BYTE_LENGTH;
        if (!nextCouponPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += NextCouponPaymentDateField.BYTE_LENGTH;
        if (!perpetualBondMaturityStructureStatus.parse(data, cursor)) {
            return false;
        }
        cursor += PerpetualBondMaturityStructureStatusField.BYTE_LENGTH;
        if (!stripBondTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += StripBondTypeCodeField.BYTE_LENGTH;
        if (!basePrice.parse(data, cursor)) {
            return false;
        }
        cursor += BasePriceField.BYTE_LENGTH;
        if (!liquidationTrade.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidationTradeField.BYTE_LENGTH;
        if (!investmentCautionBondTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += InvestmentCautionBondTypeCodeField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = totalNumberOfInstrumentsOfTheContract.encode(data, cursor);
        cursor = businessDate.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = retailBondTypeCode.encode(data, cursor);
        cursor = abbreviatedIssueName.encode(data, cursor);
        cursor = abbreviatedIssueNameInEn.encode(data, cursor);
        cursor = marketOperationProductId.encode(data, cursor);
        cursor = bondListingTypeCode.encode(data, cursor);
        cursor = bondCategoryCode.encode(data, cursor);
        cursor = bondGuaranteedTypeCode.encode(data, cursor);
        cursor = couponPaymentTypeCode.encode(data, cursor);
        cursor = listingDate.encode(data, cursor);
        cursor = issueDate.encode(data, cursor);
        cursor = redemptionDate.encode(data, cursor);
        cursor = saleDate.encode(data, cursor);
        cursor = bondIssuanceRate.encode(data, cursor);
        cursor = couponRate.encode(data, cursor);
        cursor = monthlyCycleOfCouponPayment.encode(data, cursor);
        cursor = couponPaymentTimingCode.encode(data, cursor);
        cursor = interestPayment.encode(data, cursor);
        cursor = couponPaymentDateTypeCode.encode(data, cursor);
        cursor = decimalPointOfCouponTypeCode.encode(data, cursor);
        cursor = preIssueSaleCouponPaymentTypeCode.encode(data, cursor);
        cursor = issuingAmount.encode(data, cursor);
        cursor = listedAmount.encode(data, cursor);
        cursor = redemptionRatioAtMaturity.encode(data, cursor);
        cursor = amortizationTypeCode.encode(data, cursor);
        cursor = numberOfMonthsForGrace.encode(data, cursor);
        cursor = numberOfAmortization.encode(data, cursor);
        cursor = tradingHalt.encode(data, cursor);
        cursor = priorCouponPaymentDate.encode(data, cursor);
        cursor = nextCouponPaymentDate.encode(data, cursor);
        cursor = perpetualBondMaturityStructureStatus.encode(data, cursor);
        cursor = stripBondTypeCode.encode(data, cursor);
        cursor = basePrice.encode(data, cursor);
        cursor = liquidationTrade.encode(data, cursor);
        cursor = investmentCautionBondTypeCode.encode(data, cursor);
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
            case "TotalNumberOfInstrumentsOfTheContract" -> Optional.of(totalNumberOfInstrumentsOfTheContract);
            case "BusinessDate" -> Optional.of(businessDate);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "RetailBondTypeCode" -> Optional.of(retailBondTypeCode);
            case "AbbreviatedIssueName" -> Optional.of(abbreviatedIssueName);
            case "AbbreviatedIssueNameInEn" -> Optional.of(abbreviatedIssueNameInEn);
            case "MarketOperationProductId" -> Optional.of(marketOperationProductId);
            case "BondListingTypeCode" -> Optional.of(bondListingTypeCode);
            case "BondCategoryCode" -> Optional.of(bondCategoryCode);
            case "BondGuaranteedTypeCode" -> Optional.of(bondGuaranteedTypeCode);
            case "CouponPaymentTypeCode" -> Optional.of(couponPaymentTypeCode);
            case "ListingDate" -> Optional.of(listingDate);
            case "IssueDate" -> Optional.of(issueDate);
            case "RedemptionDate" -> Optional.of(redemptionDate);
            case "SaleDate" -> Optional.of(saleDate);
            case "BondIssuanceRate" -> Optional.of(bondIssuanceRate);
            case "CouponRate" -> Optional.of(couponRate);
            case "MonthlyCycleOfCouponPayment" -> Optional.of(monthlyCycleOfCouponPayment);
            case "CouponPaymentTimingCode" -> Optional.of(couponPaymentTimingCode);
            case "InterestPayment" -> Optional.of(interestPayment);
            case "CouponPaymentDateTypeCode" -> Optional.of(couponPaymentDateTypeCode);
            case "DecimalPointOfCouponTypeCode" -> Optional.of(decimalPointOfCouponTypeCode);
            case "PreIssueSaleCouponPaymentTypeCode" -> Optional.of(preIssueSaleCouponPaymentTypeCode);
            case "IssuingAmount" -> Optional.of(issuingAmount);
            case "ListedAmount" -> Optional.of(listedAmount);
            case "RedemptionRatioAtMaturity" -> Optional.of(redemptionRatioAtMaturity);
            case "AmortizationTypeCode" -> Optional.of(amortizationTypeCode);
            case "NumberOfMonthsForGrace" -> Optional.of(numberOfMonthsForGrace);
            case "NumberOfAmortization" -> Optional.of(numberOfAmortization);
            case "TradingHalt" -> Optional.of(tradingHalt);
            case "PriorCouponPaymentDate" -> Optional.of(priorCouponPaymentDate);
            case "NextCouponPaymentDate" -> Optional.of(nextCouponPaymentDate);
            case "PerpetualBondMaturityStructureStatus" -> Optional.of(perpetualBondMaturityStructureStatus);
            case "StripBondTypeCode" -> Optional.of(stripBondTypeCode);
            case "BasePrice" -> Optional.of(basePrice);
            case "LiquidationTrade" -> Optional.of(liquidationTrade);
            case "InvestmentCautionBondTypeCode" -> Optional.of(investmentCautionBondTypeCode);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondsBatchDataMessage message)) {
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
        if (!(other instanceof BondsBatchDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
