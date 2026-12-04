package omi.koscom.mdcsrealtime.bonda.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AbbreviatedIssueCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AbbreviatedIssueNameField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AbbreviatedIssueNameInEnField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AccruedInterestRateOnBankHolidaysTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AdditionalYieldEffectiveDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AdditionalYieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.AmortizationTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BaseInterestRateOnBankHolidaysTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondCategoryCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondDelistedDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondDelistingReasonCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondGuaranteedTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondIssuanceRateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondIssuanceTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondLeadManagerCompanyCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondListingTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondOddLotDaysBaseInterestTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondSaleTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.BondTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CoCosTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ConfirmationOfLumpSumPaymentField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CouponPaymentDateTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CouponPaymentDecisionCodeForBankHolidaysField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CouponPaymentTimingCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CouponPaymentTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CouponRateConfirmationField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CouponRateDecisionBaseRateTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CouponRateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CrowdfundingField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.CurrencyTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DateToEndExercisingField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DateToStartExercisingField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.DecimalPointOfCouponTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.EquityLinkedBondExercisePriceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.EquityLinkedBondRightsTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ExerciseRatioField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.FacilityFundField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.FirstCallExerciseEndDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.FirstCallExerciseStartDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.FirstPutExerciseEndDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.FirstPutExerciseStartDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.GuaranteedRateForPaymentField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.GuaranteedYieldEffectiveDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.HybridBondField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.InflationIndexedCategoryField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.InscriptionTypeOfBondField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.InstitutionCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.InterestPaymentField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.InterestRateDecisionOtherBaseRateNameField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.InterestTypeCodeDuringAmortizationField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IsinField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IssueCodeOfPostExerciseField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IssueDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IssueNameShortField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IssuerCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.IssuingAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.LevelPaymentAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ListedAmountField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ListingDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.LoanFundField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.LowerLimitCouponRateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.MaintenanceFundField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.MaximumYieldField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.MbTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.MonthlyCycleOfCouponPaymentField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.NumberOfAmortizationField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.NumberOfMonthsForGraceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.NumberOfMonthsToPayInterestField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.OptionEmbeddedTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.OriginalBondTypeCodeSubjecToStripField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.OtherFundsField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.OtherTypesOfBondField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ParticipatingRateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.PaymentAgentCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.PaymentGuarantorCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.PreIssueSaleCouponPaymentTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.PrincipalAccruedInterestRateOnBankHolidaysTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.PrincipalBaseRateOnBankHolidaysTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.PrincipalGuranteedRateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.PrincipalPaymentMethodsOnBankHolidaysTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ProfitParticipatingAccumStatusField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.RecordDateOfDividendPayoutField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.RecordProcessCategoryField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.RedemptionDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.RedemptionPriorityTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.RedemptionRatioAtMaturityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.ReferenceIndexForIssueDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.RegisterInstituteCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.RiskBondRedemptionTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SaleDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SecondCallExerciseEndDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SecondCallExerciseStartDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SecondPutExerciseEndDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SecondPutExerciseStartDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SecuritizationTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SpecialBondIssueCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.SpreadField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.StopOutRateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.StripBondTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TaxationField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.The1StCouponPaymentDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TheDateToDecideInterestRateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TimingOfInterestRateDecisionTypeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TransmissionDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TransmissionTimeLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.TrusteeCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.UnstrippedBalanceField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.UpperLimitCouponRateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.fields.YieldToMaturityField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.bonda.exture.v2_018.types.PrintOptions;

/**
 * Represents the BondsIsinIssueInformationMessage message from the BondA protocol.
 *
 * <p>Bonds ISIN Issue Information (IFMSRID0038) — Bonds A. Comprehensive bond issue reference data.</p>
 */
public final class BondsIsinIssueInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 898;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bonds Isin Issue Information Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Transmission Date
     */
    private final TransmissionDateField transmissionDate = new TransmissionDateField();

    /**
     * Transmission Time
     */
    private final TransmissionTimeLongField transmissionTimeLong = new TransmissionTimeLongField();

    /**
     * Record Process Category D:delete I:Insert O:old U:update
     */
    private final RecordProcessCategoryField recordProcessCategory = new RecordProcessCategoryField();

    /**
     * Abbreviated issue Name
     */
    private final AbbreviatedIssueNameField abbreviatedIssueName = new AbbreviatedIssueNameField();

    /**
     * Abbreviated issue Name in EN
     */
    private final AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn = new AbbreviatedIssueNameInEnField();

    /**
     * Issuer Code
     */
    private final IssuerCodeField issuerCode = new IssuerCodeField();

    /**
     * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed
     */
    private final BondListingTypeCodeField bondListingTypeCode = new BondListingTypeCodeField();

    /**
     * Category code
     */
    private final BondCategoryCodeField bondCategoryCode = new BondCategoryCodeField();

    /**
     * Bond_Type Code AB: Special Bonds CO: Corporate Bonds FO: Foreign Bonds GB: Governmental Bonds MB: Municipal Bonds
     */
    private final BondTypeCodeField bondTypeCode = new BondTypeCodeField();

    /**
     * Special Bond_Issue Code
     */
    private final SpecialBondIssueCodeField specialBondIssueCode = new SpecialBondIssueCodeField();

    /**
     * MB_Type Code 1:Offering Regional Bond 2:Regional Development Bond 3:City Railroad Bond 4:Other MB 5:Others
     */
    private final MbTypeCodeField mbTypeCode = new MbTypeCodeField();

    /**
     * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond
     */
    private final BondGuaranteedTypeCodeField bondGuaranteedTypeCode = new BondGuaranteedTypeCodeField();

    /**
     * Guaranteed Rate for Payment
     */
    private final GuaranteedRateForPaymentField guaranteedRateForPayment = new GuaranteedRateForPaymentField();

    /**
     * Other Types of Bond 1:Regular Bond 2:Equity Related Bond 3:ELS/ELB 4:DLS/DLB 5:Electronic Short-term (For the code 3 and 4; in Bond market, only ELB and DLB can be listed while ELS, DLS cannot.
     */
    private final OtherTypesOfBondField otherTypesOfBond = new OtherTypesOfBondField();

    /**
     * Option-embedded_Type Code 1:Call(Call) 2:Put(Put) 3:CallandPut(Call and Put)
     */
    private final OptionEmbeddedTypeCodeField optionEmbeddedTypeCode = new OptionEmbeddedTypeCodeField();

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Othe
     */
    private final CouponPaymentTypeCodeField couponPaymentTypeCode = new CouponPaymentTypeCodeField();

    /**
     * 1: Maturity, 2: Partially Redeemed, 3: Perpetual Bond
     */
    private final RiskBondRedemptionTypeCodeField riskBondRedemptionTypeCode = new RiskBondRedemptionTypeCodeField();

    /**
     * (Three of them can appear all at once) 100: Indirect Public Issue 010: Direct Public Issue 001: Private Issue 000: QIB Securities
     */
    private final BondIssuanceTypeCodeField bondIssuanceTypeCode = new BondIssuanceTypeCodeField();

    /**
     * Securitization_Type Code 11:ABS(Bond) 12:ABS(Beneficiary Certificate) 13:ABS(unstructured) 21:MBS(Bond) 22:MBS(Beneficiary Certificate) 31:SLBS(Bond) 32:SLBS(Beneficiary Certificate)
     */
    private final SecuritizationTypeCodeField securitizationTypeCode = new SecuritizationTypeCodeField();

    /**
     * Redemption Priority_Type Code 1:Senior(default) 2:Sub-Senior 3:Subordinated 4:Equity-like
     */
    private final RedemptionPriorityTypeCodeField redemptionPriorityTypeCode = new RedemptionPriorityTypeCodeField();

    /**
     * Listing Date of derivatives(CLASS) or issues
     */
    private final ListingDateField listingDate = new ListingDateField();

    /**
     * Issue Date
     */
    private final IssueDateField issueDate = new IssueDateField();

    /**
     * Redemption Date
     */
    private final RedemptionDateField redemptionDate = new RedemptionDateField();

    /**
     * Sale Date
     */
    private final SaleDateField saleDate = new SaleDateField();

    /**
     * The 1st Coupon Payment Date
     */
    private final The1StCouponPaymentDateField the1StCouponPaymentDate = new The1StCouponPaymentDateField();

    /**
     * Issuance rate of Bond
     */
    private final BondIssuanceRateField bondIssuanceRate = new BondIssuanceRateField();

    /**
     * A coupon rate=an amount of yearly interest/A bond's face value
     */
    private final CouponRateField couponRate = new CouponRateField();

    /**
     * 0: Irregular 0: Coupon Bond, Compound Interest Bond and others are not transmitted
     */
    private final MonthlyCycleOfCouponPaymentField monthlyCycleOfCouponPayment = new MonthlyCycleOfCouponPaymentField();

    /**
     * 1: Paid in advance 2: Paid afterwards
     */
    private final CouponPaymentTimingCodeField couponPaymentTimingCode = new CouponPaymentTimingCodeField();

    /**
     * 1: Issuing date 2: Redemption date
     */
    private final InterestPaymentField interestPayment = new InterestPaymentField();

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date
     */
    private final CouponPaymentDateTypeCodeField couponPaymentDateTypeCode = new CouponPaymentDateTypeCodeField();

    /**
     * 0: No 1: Floor 2: Ceiling 3: Rounding up
     */
    private final DecimalPointOfCouponTypeCodeField decimalPointOfCouponTypeCode = new DecimalPointOfCouponTypeCodeField();

    /**
     * Used if it is Coupon Bond, Compounding Interest Bond, or Amortized Bond (Coupon Bond:3-month paid afterwards, 3-month, Compounding Interest Bond:Actual coupon is paid on maturity date. In this case,
     */
    private final NumberOfMonthsToPayInterestField numberOfMonthsToPayInterest = new NumberOfMonthsToPayInterestField();

    /**
     * 1: Pre-Issue Sae ,2: Issue Sale, 3: Post-Issue Sale
     */
    private final BondSaleTypeCodeField bondSaleTypeCode = new BondSaleTypeCodeField();

    /**
     * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types)
     */
    private final PreIssueSaleCouponPaymentTypeCodeField preIssueSaleCouponPaymentTypeCode = new PreIssueSaleCouponPaymentTypeCodeField();

    /**
     * Issuing Amount
     */
    private final IssuingAmountField issuingAmount = new IssuingAmountField();

    /**
     * Listed Amount
     */
    private final ListedAmountField listedAmount = new ListedAmountField();

    /**
     * Confirmation of Lump sum Payment
     */
    private final ConfirmationOfLumpSumPaymentField confirmationOfLumpSumPayment = new ConfirmationOfLumpSumPaymentField();

    /**
     * Currency Codes 1: Korean Won(KRW) 2: US Dollar(USD) 3: Japanese Yen(JPY) 4: Euro(EUR) 5: Yuan Renminbi(CNY) 6: Pound Sterling(GBP) 7: Hong Kong Dollar(HKD) 8: Austrailian Dollar(AUD) 9: Singap
     */
    private final CurrencyTypeCodeField currencyTypeCode = new CurrencyTypeCodeField();

    /**
     * Redemption Ratio at Maturity
     */
    private final RedemptionRatioAtMaturityField redemptionRatioAtMaturity = new RedemptionRatioAtMaturityField();

    /**
     * Yield to Maturity
     */
    private final YieldToMaturityField yieldToMaturity = new YieldToMaturityField();

    /**
     * Guaranteed Yield_Effective Date
     */
    private final GuaranteedYieldEffectiveDateField guaranteedYieldEffectiveDate = new GuaranteedYieldEffectiveDateField();

    /**
     * Additional Yield
     */
    private final AdditionalYieldField additionalYield = new AdditionalYieldField();

    /**
     * Additional Yield_Effective Date
     */
    private final AdditionalYieldEffectiveDateField additionalYieldEffectiveDate = new AdditionalYieldEffectiveDateField();

    /**
     * Facility Fund
     */
    private final FacilityFundField facilityFund = new FacilityFundField();

    /**
     * Maintenance Fund
     */
    private final MaintenanceFundField maintenanceFund = new MaintenanceFundField();

    /**
     * Loan Fund
     */
    private final LoanFundField loanFund = new LoanFundField();

    /**
     * Other Funds
     */
    private final OtherFundsField otherFunds = new OtherFundsField();

    /**
     * Inscription Type of Bond
     */
    private final InscriptionTypeOfBondField inscriptionTypeOfBond = new InscriptionTypeOfBondField();

    /**
     * Taxation
     */
    private final TaxationField taxation = new TaxationField();

    /**
     * Bond Lead Manager Company Code
     */
    private final BondLeadManagerCompanyCodeField bondLeadManagerCompanyCode = new BondLeadManagerCompanyCodeField();

    /**
     * If it is ""Guaranteed"" in Guaranteed Category, Institution Code should exist. (for name verification purpose)
     */
    private final PaymentGuarantorCodeField paymentGuarantorCode = new PaymentGuarantorCodeField();

    /**
     * Trustee Code
     */
    private final TrusteeCodeField trusteeCode = new TrusteeCodeField();

    /**
     * Register Institute Code
     */
    private final RegisterInstituteCodeField registerInstituteCode = new RegisterInstituteCodeField();

    /**
     * Payment Agent Code
     */
    private final PaymentAgentCodeField paymentAgentCode = new PaymentAgentCodeField();

    /**
     * Abbreviated Issue Code
     */
    private final AbbreviatedIssueCodeField abbreviatedIssueCode = new AbbreviatedIssueCodeField();

    /**
     * 01: Matured 02: Repaid in full before maturity 03: Rights exercised etc.
     */
    private final BondDelistingReasonCodeField bondDelistingReasonCode = new BondDelistingReasonCodeField();

    /**
     * Bond_Delisted Date
     */
    private final BondDelistedDateField bondDelistedDate = new BondDelistedDateField();

    /**
     * 10: Convertible 11: Coverting debt to stock (Conditional) 21: Newly Issued Underwriting (Separable) 22: Newly Issued Underwriting (Non-separable) 31: Exchangeable (Separable) 32: Exchangeable(Non-s
     */
    private final EquityLinkedBondRightsTypeCodeField equityLinkedBondRightsTypeCode = new EquityLinkedBondRightsTypeCodeField();

    /**
     * ISIN
     */
    private final IsinField isin = new IsinField();

    /**
     * ISSUE Name
     */
    private final IssueNameShortField issueNameShort = new IssueNameShortField();

    /**
     * Equity-linked Bond Exercise Price
     */
    private final EquityLinkedBondExercisePriceField equityLinkedBondExercisePrice = new EquityLinkedBondExercisePriceField();

    /**
     * Exercise Ratio
     */
    private final ExerciseRatioField exerciseRatio = new ExerciseRatioField();

    /**
     * Date to Start Exercising
     */
    private final DateToStartExercisingField dateToStartExercising = new DateToStartExercisingField();

    /**
     * Date to End Exercising
     */
    private final DateToEndExercisingField dateToEndExercising = new DateToEndExercisingField();

    /**
     * A code for an institution raising a claim
     */
    private final InstitutionCodeField institutionCode = new InstitutionCodeField();

    /**
     * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year
     */
    private final RecordDateOfDividendPayoutField recordDateOfDividendPayout = new RecordDateOfDividendPayoutField();

    /**
     * Profit Participating_Accum. Status Y: Accumulated, N: Non Accumulated
     */
    private final ProfitParticipatingAccumStatusField profitParticipatingAccumStatus = new ProfitParticipatingAccumStatusField();

    /**
     * Issue Code of Post-exercise
     */
    private final IssueCodeOfPostExerciseField issueCodeOfPostExercise = new IssueCodeOfPostExerciseField();

    /**
     * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment
     */
    private final AmortizationTypeCodeField amortizationTypeCode = new AmortizationTypeCodeField();

    /**
     * Level Payment Amount
     */
    private final LevelPaymentAmountField levelPaymentAmount = new LevelPaymentAmountField();

    /**
     * Number of Months for Grace
     */
    private final NumberOfMonthsForGraceField numberOfMonthsForGrace = new NumberOfMonthsForGraceField();

    /**
     * 1: Simple Interest 2: Compounding Interest 3: Coupon Bond
     */
    private final InterestTypeCodeDuringAmortizationField interestTypeCodeDuringAmortization = new InterestTypeCodeDuringAmortizationField();

    /**
     * Number of Amortization
     */
    private final NumberOfAmortizationField numberOfAmortization = new NumberOfAmortizationField();

    /**
     * Interest Rate Decision_Other Base Rate Name
     */
    private final InterestRateDecisionOtherBaseRateNameField interestRateDecisionOtherBaseRateName = new InterestRateDecisionOtherBaseRateNameField();

    /**
     * Spread
     */
    private final SpreadField spread = new SpreadField();

    /**
     * 1: Morning 2: Afternoon
     */
    private final TimingOfInterestRateDecisionTypeCodeField timingOfInterestRateDecisionTypeCode = new TimingOfInterestRateDecisionTypeCodeField();

    /**
     * Upper Limit_Coupon Rate
     */
    private final UpperLimitCouponRateField upperLimitCouponRate = new UpperLimitCouponRateField();

    /**
     * Lower Limit_Coupon Rate
     */
    private final LowerLimitCouponRateField lowerLimitCouponRate = new LowerLimitCouponRateField();

    /**
     * The Date to Decide Interest Rate
     */
    private final TheDateToDecideInterestRateField theDateToDecideInterestRate = new TheDateToDecideInterestRateField();

    /**
     * 1st Call Exercise_Start Date
     */
    private final FirstCallExerciseStartDateField firstCallExerciseStartDate = new FirstCallExerciseStartDateField();

    /**
     * 1st Call Exercise_End Date
     */
    private final FirstCallExerciseEndDateField firstCallExerciseEndDate = new FirstCallExerciseEndDateField();

    /**
     * 2nd Call Exercise_Start Date
     */
    private final SecondCallExerciseStartDateField secondCallExerciseStartDate = new SecondCallExerciseStartDateField();

    /**
     * 2nd Call Exercise_End Date
     */
    private final SecondCallExerciseEndDateField secondCallExerciseEndDate = new SecondCallExerciseEndDateField();

    /**
     * 1st Put Exercise_Start Date
     */
    private final FirstPutExerciseStartDateField firstPutExerciseStartDate = new FirstPutExerciseStartDateField();

    /**
     * 1st Put Exercise_End Date
     */
    private final FirstPutExerciseEndDateField firstPutExerciseEndDate = new FirstPutExerciseEndDateField();

    /**
     * 2nd Put Exercise_Start Date
     */
    private final SecondPutExerciseStartDateField secondPutExerciseStartDate = new SecondPutExerciseStartDateField();

    /**
     * 2nd Put Exercise_End Date
     */
    private final SecondPutExerciseEndDateField secondPutExerciseEndDate = new SecondPutExerciseEndDateField();

    /**
     * 1: Previous Business Day (No accrued interest when coupon paid on the next business day) 2: Previous Business Day (Accrued interest applied when coupon paid on the next business day) 3: Next Busines
     */
    private final CouponPaymentDecisionCodeForBankHolidaysField couponPaymentDecisionCodeForBankHolidays = new CouponPaymentDecisionCodeForBankHolidaysField();

    /**
     * Hybrid Bond
     */
    private final HybridBondField hybridBond = new HybridBondField();

    /**
     * 0: Not applicable 1: Conversion 2: Write-off
     */
    private final CoCosTypeCodeField coCosTypeCode = new CoCosTypeCodeField();

    /**
     * Coupon Rate Confirmation
     */
    private final CouponRateConfirmationField couponRateConfirmation = new CouponRateConfirmationField();

    /**
     * Principal Guranteed Rate
     */
    private final PrincipalGuranteedRateField principalGuranteedRate = new PrincipalGuranteedRateField();

    /**
     * Participating Rate
     */
    private final ParticipatingRateField participatingRate = new ParticipatingRateField();

    /**
     * Maximum Yield
     */
    private final MaximumYieldField maximumYield = new MaximumYieldField();

    /**
     * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest
     */
    private final StripBondTypeCodeField stripBondTypeCode = new StripBondTypeCodeField();

    /**
     * Original Bond Type Code (Subjec to strip)
     */
    private final OriginalBondTypeCodeSubjecToStripField originalBondTypeCodeSubjecToStrip = new OriginalBondTypeCodeSubjecToStripField();

    /**
     * Unstripped Balance
     */
    private final UnstrippedBalanceField unstrippedBalance = new UnstrippedBalanceField();

    /**
     * Inflation Indexed Category
     */
    private final InflationIndexedCategoryField inflationIndexedCategory = new InflationIndexedCategoryField();

    /**
     * Reference Index For Issue Date
     */
    private final ReferenceIndexForIssueDateField referenceIndexForIssueDate = new ReferenceIndexForIssueDateField();

    /**
     * 01: Final Quotes - KTB(3-Month) 02: Final Quotes - KTB(6-Month) 03: Final Quotes - KTB(1-Year) 04: Final Quotes - KTB(3-Year) 05: Final Quotes - KTB(5-Year) 06: Final Quotes - KTB(10-Year) 07: Final Q
     */
    private final CouponRateDecisionBaseRateTypeCodeField couponRateDecisionBaseRateTypeCode = new CouponRateDecisionBaseRateTypeCodeField();

    /**
     * 1: 360 Days, 2: 365 Days, 3: 366 Days
     */
    private final BondOddLotDaysBaseInterestTypeCodeField bondOddLotDaysBaseInterestTypeCode = new BondOddLotDaysBaseInterestTypeCodeField();

    /**
     * 1: Coupon Rate 2: Market Rate
     */
    private final BaseInterestRateOnBankHolidaysTypeCodeField baseInterestRateOnBankHolidaysTypeCode = new BaseInterestRateOnBankHolidaysTypeCodeField();

    /**
     * Accrued Interest Rate on Bank Holidays_Type Code
     */
    private final AccruedInterestRateOnBankHolidaysTypeCodeField accruedInterestRateOnBankHolidaysTypeCode = new AccruedInterestRateOnBankHolidaysTypeCodeField();

    /**
     * 1: Prior to Business Day (No accrued interest) 2: Prior to Business Day (Accrued interest is added) 3: Post Business Day (No accrued interest) 4: Post Business Day (Accrued interest is added)
     */
    private final PrincipalPaymentMethodsOnBankHolidaysTypeCodeField principalPaymentMethodsOnBankHolidaysTypeCode = new PrincipalPaymentMethodsOnBankHolidaysTypeCodeField();

    /**
     * 1: Coupon Rate 2: Market Rate
     */
    private final PrincipalBaseRateOnBankHolidaysTypeCodeField principalBaseRateOnBankHolidaysTypeCode = new PrincipalBaseRateOnBankHolidaysTypeCodeField();

    /**
     * Principal Accrued Interest Rate on Bank Holidays_Type Code
     */
    private final PrincipalAccruedInterestRateOnBankHolidaysTypeCodeField principalAccruedInterestRateOnBankHolidaysTypeCode = new PrincipalAccruedInterestRateOnBankHolidaysTypeCodeField();

    /**
     * Stop-out Rate
     */
    private final StopOutRateField stopOutRate = new StopOutRateField();

    /**
     * Crowdfunding
     */
    private final CrowdfundingField crowdfunding = new CrowdfundingField();

    /**
     * A keyword indicating the end of a message. (%HFF)
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, transmissionDate, transmissionTimeLong, recordProcessCategory, abbreviatedIssueName, abbreviatedIssueNameInEn, issuerCode, bondListingTypeCode, bondCategoryCode, bondTypeCode, specialBondIssueCode, mbTypeCode, bondGuaranteedTypeCode, guaranteedRateForPayment, otherTypesOfBond, optionEmbeddedTypeCode, couponPaymentTypeCode, riskBondRedemptionTypeCode, bondIssuanceTypeCode, securitizationTypeCode, redemptionPriorityTypeCode, listingDate, issueDate, redemptionDate, saleDate, the1StCouponPaymentDate, bondIssuanceRate, couponRate, monthlyCycleOfCouponPayment, couponPaymentTimingCode, interestPayment, couponPaymentDateTypeCode, decimalPointOfCouponTypeCode, numberOfMonthsToPayInterest, bondSaleTypeCode, preIssueSaleCouponPaymentTypeCode, issuingAmount, listedAmount, confirmationOfLumpSumPayment, currencyTypeCode, redemptionRatioAtMaturity, yieldToMaturity, guaranteedYieldEffectiveDate, additionalYield, additionalYieldEffectiveDate, facilityFund, maintenanceFund, loanFund, otherFunds, inscriptionTypeOfBond, taxation, bondLeadManagerCompanyCode, paymentGuarantorCode, trusteeCode, registerInstituteCode, paymentAgentCode, abbreviatedIssueCode, bondDelistingReasonCode, bondDelistedDate, equityLinkedBondRightsTypeCode, isin, issueNameShort, equityLinkedBondExercisePrice, exerciseRatio, dateToStartExercising, dateToEndExercising, institutionCode, recordDateOfDividendPayout, profitParticipatingAccumStatus, issueCodeOfPostExercise, amortizationTypeCode, levelPaymentAmount, numberOfMonthsForGrace, interestTypeCodeDuringAmortization, numberOfAmortization, interestRateDecisionOtherBaseRateName, spread, timingOfInterestRateDecisionTypeCode, upperLimitCouponRate, lowerLimitCouponRate, theDateToDecideInterestRate, firstCallExerciseStartDate, firstCallExerciseEndDate, secondCallExerciseStartDate, secondCallExerciseEndDate, firstPutExerciseStartDate, firstPutExerciseEndDate, secondPutExerciseStartDate, secondPutExerciseEndDate, couponPaymentDecisionCodeForBankHolidays, hybridBond, coCosTypeCode, couponRateConfirmation, principalGuranteedRate, participatingRate, maximumYield, stripBondTypeCode, originalBondTypeCodeSubjecToStrip, unstrippedBalance, inflationIndexedCategory, referenceIndexForIssueDate, couponRateDecisionBaseRateTypeCode, bondOddLotDaysBaseInterestTypeCode, baseInterestRateOnBankHolidaysTypeCode, accruedInterestRateOnBankHolidaysTypeCode, principalPaymentMethodsOnBankHolidaysTypeCode, principalBaseRateOnBankHolidaysTypeCode, principalAccruedInterestRateOnBankHolidaysTypeCode, stopOutRate, crowdfunding, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * ISIN Code
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Transmission Date
     *
     * @return the TransmissionDate field
     */
    public TransmissionDateField transmissionDate() {
        return transmissionDate;
    }

    /**
     * Transmission Time
     *
     * @return the TransmissionTimeLong field
     */
    public TransmissionTimeLongField transmissionTimeLong() {
        return transmissionTimeLong;
    }

    /**
     * Record Process Category D:delete I:Insert O:old U:update
     *
     * @return the RecordProcessCategory field
     */
    public RecordProcessCategoryField recordProcessCategory() {
        return recordProcessCategory;
    }

    /**
     * Abbreviated issue Name
     *
     * @return the AbbreviatedIssueName field
     */
    public AbbreviatedIssueNameField abbreviatedIssueName() {
        return abbreviatedIssueName;
    }

    /**
     * Abbreviated issue Name in EN
     *
     * @return the AbbreviatedIssueNameInEn field
     */
    public AbbreviatedIssueNameInEnField abbreviatedIssueNameInEn() {
        return abbreviatedIssueNameInEn;
    }

    /**
     * Issuer Code
     *
     * @return the IssuerCode field
     */
    public IssuerCodeField issuerCode() {
        return issuerCode;
    }

    /**
     * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed
     *
     * @return the BondListingTypeCode field
     */
    public BondListingTypeCodeField bondListingTypeCode() {
        return bondListingTypeCode;
    }

    /**
     * Category code
     *
     * @return the BondCategoryCode field
     */
    public BondCategoryCodeField bondCategoryCode() {
        return bondCategoryCode;
    }

    /**
     * Bond_Type Code AB: Special Bonds CO: Corporate Bonds FO: Foreign Bonds GB: Governmental Bonds MB: Municipal Bonds
     *
     * @return the BondTypeCode field
     */
    public BondTypeCodeField bondTypeCode() {
        return bondTypeCode;
    }

    /**
     * Special Bond_Issue Code
     *
     * @return the SpecialBondIssueCode field
     */
    public SpecialBondIssueCodeField specialBondIssueCode() {
        return specialBondIssueCode;
    }

    /**
     * MB_Type Code 1:Offering Regional Bond 2:Regional Development Bond 3:City Railroad Bond 4:Other MB 5:Others
     *
     * @return the MbTypeCode field
     */
    public MbTypeCodeField mbTypeCode() {
        return mbTypeCode;
    }

    /**
     * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond
     *
     * @return the BondGuaranteedTypeCode field
     */
    public BondGuaranteedTypeCodeField bondGuaranteedTypeCode() {
        return bondGuaranteedTypeCode;
    }

    /**
     * Guaranteed Rate for Payment
     *
     * @return the GuaranteedRateForPayment field
     */
    public GuaranteedRateForPaymentField guaranteedRateForPayment() {
        return guaranteedRateForPayment;
    }

    /**
     * Other Types of Bond 1:Regular Bond 2:Equity Related Bond 3:ELS/ELB 4:DLS/DLB 5:Electronic Short-term (For the code 3 and 4; in Bond market, only ELB and DLB can be listed while ELS, DLS cannot.
     *
     * @return the OtherTypesOfBond field
     */
    public OtherTypesOfBondField otherTypesOfBond() {
        return otherTypesOfBond;
    }

    /**
     * Option-embedded_Type Code 1:Call(Call) 2:Put(Put) 3:CallandPut(Call and Put)
     *
     * @return the OptionEmbeddedTypeCode field
     */
    public OptionEmbeddedTypeCodeField optionEmbeddedTypeCode() {
        return optionEmbeddedTypeCode;
    }

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Othe
     *
     * @return the CouponPaymentTypeCode field
     */
    public CouponPaymentTypeCodeField couponPaymentTypeCode() {
        return couponPaymentTypeCode;
    }

    /**
     * 1: Maturity, 2: Partially Redeemed, 3: Perpetual Bond
     *
     * @return the RiskBondRedemptionTypeCode field
     */
    public RiskBondRedemptionTypeCodeField riskBondRedemptionTypeCode() {
        return riskBondRedemptionTypeCode;
    }

    /**
     * (Three of them can appear all at once) 100: Indirect Public Issue 010: Direct Public Issue 001: Private Issue 000: QIB Securities
     *
     * @return the BondIssuanceTypeCode field
     */
    public BondIssuanceTypeCodeField bondIssuanceTypeCode() {
        return bondIssuanceTypeCode;
    }

    /**
     * Securitization_Type Code 11:ABS(Bond) 12:ABS(Beneficiary Certificate) 13:ABS(unstructured) 21:MBS(Bond) 22:MBS(Beneficiary Certificate) 31:SLBS(Bond) 32:SLBS(Beneficiary Certificate)
     *
     * @return the SecuritizationTypeCode field
     */
    public SecuritizationTypeCodeField securitizationTypeCode() {
        return securitizationTypeCode;
    }

    /**
     * Redemption Priority_Type Code 1:Senior(default) 2:Sub-Senior 3:Subordinated 4:Equity-like
     *
     * @return the RedemptionPriorityTypeCode field
     */
    public RedemptionPriorityTypeCodeField redemptionPriorityTypeCode() {
        return redemptionPriorityTypeCode;
    }

    /**
     * Listing Date of derivatives(CLASS) or issues
     *
     * @return the ListingDate field
     */
    public ListingDateField listingDate() {
        return listingDate;
    }

    /**
     * Issue Date
     *
     * @return the IssueDate field
     */
    public IssueDateField issueDate() {
        return issueDate;
    }

    /**
     * Redemption Date
     *
     * @return the RedemptionDate field
     */
    public RedemptionDateField redemptionDate() {
        return redemptionDate;
    }

    /**
     * Sale Date
     *
     * @return the SaleDate field
     */
    public SaleDateField saleDate() {
        return saleDate;
    }

    /**
     * The 1st Coupon Payment Date
     *
     * @return the The1StCouponPaymentDate field
     */
    public The1StCouponPaymentDateField the1StCouponPaymentDate() {
        return the1StCouponPaymentDate;
    }

    /**
     * Issuance rate of Bond
     *
     * @return the BondIssuanceRate field
     */
    public BondIssuanceRateField bondIssuanceRate() {
        return bondIssuanceRate;
    }

    /**
     * A coupon rate=an amount of yearly interest/A bond's face value
     *
     * @return the CouponRate field
     */
    public CouponRateField couponRate() {
        return couponRate;
    }

    /**
     * 0: Irregular 0: Coupon Bond, Compound Interest Bond and others are not transmitted
     *
     * @return the MonthlyCycleOfCouponPayment field
     */
    public MonthlyCycleOfCouponPaymentField monthlyCycleOfCouponPayment() {
        return monthlyCycleOfCouponPayment;
    }

    /**
     * 1: Paid in advance 2: Paid afterwards
     *
     * @return the CouponPaymentTimingCode field
     */
    public CouponPaymentTimingCodeField couponPaymentTimingCode() {
        return couponPaymentTimingCode;
    }

    /**
     * 1: Issuing date 2: Redemption date
     *
     * @return the InterestPayment field
     */
    public InterestPaymentField interestPayment() {
        return interestPayment;
    }

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date
     *
     * @return the CouponPaymentDateTypeCode field
     */
    public CouponPaymentDateTypeCodeField couponPaymentDateTypeCode() {
        return couponPaymentDateTypeCode;
    }

    /**
     * 0: No 1: Floor 2: Ceiling 3: Rounding up
     *
     * @return the DecimalPointOfCouponTypeCode field
     */
    public DecimalPointOfCouponTypeCodeField decimalPointOfCouponTypeCode() {
        return decimalPointOfCouponTypeCode;
    }

    /**
     * Used if it is Coupon Bond, Compounding Interest Bond, or Amortized Bond (Coupon Bond:3-month paid afterwards, 3-month, Compounding Interest Bond:Actual coupon is paid on maturity date. In this case,
     *
     * @return the NumberOfMonthsToPayInterest field
     */
    public NumberOfMonthsToPayInterestField numberOfMonthsToPayInterest() {
        return numberOfMonthsToPayInterest;
    }

    /**
     * 1: Pre-Issue Sae ,2: Issue Sale, 3: Post-Issue Sale
     *
     * @return the BondSaleTypeCode field
     */
    public BondSaleTypeCodeField bondSaleTypeCode() {
        return bondSaleTypeCode;
    }

    /**
     * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types)
     *
     * @return the PreIssueSaleCouponPaymentTypeCode field
     */
    public PreIssueSaleCouponPaymentTypeCodeField preIssueSaleCouponPaymentTypeCode() {
        return preIssueSaleCouponPaymentTypeCode;
    }

    /**
     * Issuing Amount
     *
     * @return the IssuingAmount field
     */
    public IssuingAmountField issuingAmount() {
        return issuingAmount;
    }

    /**
     * Listed Amount
     *
     * @return the ListedAmount field
     */
    public ListedAmountField listedAmount() {
        return listedAmount;
    }

    /**
     * Confirmation of Lump sum Payment
     *
     * @return the ConfirmationOfLumpSumPayment field
     */
    public ConfirmationOfLumpSumPaymentField confirmationOfLumpSumPayment() {
        return confirmationOfLumpSumPayment;
    }

    /**
     * Currency Codes 1: Korean Won(KRW) 2: US Dollar(USD) 3: Japanese Yen(JPY) 4: Euro(EUR) 5: Yuan Renminbi(CNY) 6: Pound Sterling(GBP) 7: Hong Kong Dollar(HKD) 8: Austrailian Dollar(AUD) 9: Singap
     *
     * @return the CurrencyTypeCode field
     */
    public CurrencyTypeCodeField currencyTypeCode() {
        return currencyTypeCode;
    }

    /**
     * Redemption Ratio at Maturity
     *
     * @return the RedemptionRatioAtMaturity field
     */
    public RedemptionRatioAtMaturityField redemptionRatioAtMaturity() {
        return redemptionRatioAtMaturity;
    }

    /**
     * Yield to Maturity
     *
     * @return the YieldToMaturity field
     */
    public YieldToMaturityField yieldToMaturity() {
        return yieldToMaturity;
    }

    /**
     * Guaranteed Yield_Effective Date
     *
     * @return the GuaranteedYieldEffectiveDate field
     */
    public GuaranteedYieldEffectiveDateField guaranteedYieldEffectiveDate() {
        return guaranteedYieldEffectiveDate;
    }

    /**
     * Additional Yield
     *
     * @return the AdditionalYield field
     */
    public AdditionalYieldField additionalYield() {
        return additionalYield;
    }

    /**
     * Additional Yield_Effective Date
     *
     * @return the AdditionalYieldEffectiveDate field
     */
    public AdditionalYieldEffectiveDateField additionalYieldEffectiveDate() {
        return additionalYieldEffectiveDate;
    }

    /**
     * Facility Fund
     *
     * @return the FacilityFund field
     */
    public FacilityFundField facilityFund() {
        return facilityFund;
    }

    /**
     * Maintenance Fund
     *
     * @return the MaintenanceFund field
     */
    public MaintenanceFundField maintenanceFund() {
        return maintenanceFund;
    }

    /**
     * Loan Fund
     *
     * @return the LoanFund field
     */
    public LoanFundField loanFund() {
        return loanFund;
    }

    /**
     * Other Funds
     *
     * @return the OtherFunds field
     */
    public OtherFundsField otherFunds() {
        return otherFunds;
    }

    /**
     * Inscription Type of Bond
     *
     * @return the InscriptionTypeOfBond field
     */
    public InscriptionTypeOfBondField inscriptionTypeOfBond() {
        return inscriptionTypeOfBond;
    }

    /**
     * Taxation
     *
     * @return the Taxation field
     */
    public TaxationField taxation() {
        return taxation;
    }

    /**
     * Bond Lead Manager Company Code
     *
     * @return the BondLeadManagerCompanyCode field
     */
    public BondLeadManagerCompanyCodeField bondLeadManagerCompanyCode() {
        return bondLeadManagerCompanyCode;
    }

    /**
     * If it is ""Guaranteed"" in Guaranteed Category, Institution Code should exist. (for name verification purpose)
     *
     * @return the PaymentGuarantorCode field
     */
    public PaymentGuarantorCodeField paymentGuarantorCode() {
        return paymentGuarantorCode;
    }

    /**
     * Trustee Code
     *
     * @return the TrusteeCode field
     */
    public TrusteeCodeField trusteeCode() {
        return trusteeCode;
    }

    /**
     * Register Institute Code
     *
     * @return the RegisterInstituteCode field
     */
    public RegisterInstituteCodeField registerInstituteCode() {
        return registerInstituteCode;
    }

    /**
     * Payment Agent Code
     *
     * @return the PaymentAgentCode field
     */
    public PaymentAgentCodeField paymentAgentCode() {
        return paymentAgentCode;
    }

    /**
     * Abbreviated Issue Code
     *
     * @return the AbbreviatedIssueCode field
     */
    public AbbreviatedIssueCodeField abbreviatedIssueCode() {
        return abbreviatedIssueCode;
    }

    /**
     * 01: Matured 02: Repaid in full before maturity 03: Rights exercised etc.
     *
     * @return the BondDelistingReasonCode field
     */
    public BondDelistingReasonCodeField bondDelistingReasonCode() {
        return bondDelistingReasonCode;
    }

    /**
     * Bond_Delisted Date
     *
     * @return the BondDelistedDate field
     */
    public BondDelistedDateField bondDelistedDate() {
        return bondDelistedDate;
    }

    /**
     * 10: Convertible 11: Coverting debt to stock (Conditional) 21: Newly Issued Underwriting (Separable) 22: Newly Issued Underwriting (Non-separable) 31: Exchangeable (Separable) 32: Exchangeable(Non-s
     *
     * @return the EquityLinkedBondRightsTypeCode field
     */
    public EquityLinkedBondRightsTypeCodeField equityLinkedBondRightsTypeCode() {
        return equityLinkedBondRightsTypeCode;
    }

    /**
     * ISIN
     *
     * @return the Isin field
     */
    public IsinField isin() {
        return isin;
    }

    /**
     * ISSUE Name
     *
     * @return the IssueNameShort field
     */
    public IssueNameShortField issueNameShort() {
        return issueNameShort;
    }

    /**
     * Equity-linked Bond Exercise Price
     *
     * @return the EquityLinkedBondExercisePrice field
     */
    public EquityLinkedBondExercisePriceField equityLinkedBondExercisePrice() {
        return equityLinkedBondExercisePrice;
    }

    /**
     * Exercise Ratio
     *
     * @return the ExerciseRatio field
     */
    public ExerciseRatioField exerciseRatio() {
        return exerciseRatio;
    }

    /**
     * Date to Start Exercising
     *
     * @return the DateToStartExercising field
     */
    public DateToStartExercisingField dateToStartExercising() {
        return dateToStartExercising;
    }

    /**
     * Date to End Exercising
     *
     * @return the DateToEndExercising field
     */
    public DateToEndExercisingField dateToEndExercising() {
        return dateToEndExercising;
    }

    /**
     * A code for an institution raising a claim
     *
     * @return the InstitutionCode field
     */
    public InstitutionCodeField institutionCode() {
        return institutionCode;
    }

    /**
     * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year
     *
     * @return the RecordDateOfDividendPayout field
     */
    public RecordDateOfDividendPayoutField recordDateOfDividendPayout() {
        return recordDateOfDividendPayout;
    }

    /**
     * Profit Participating_Accum. Status Y: Accumulated, N: Non Accumulated
     *
     * @return the ProfitParticipatingAccumStatus field
     */
    public ProfitParticipatingAccumStatusField profitParticipatingAccumStatus() {
        return profitParticipatingAccumStatus;
    }

    /**
     * Issue Code of Post-exercise
     *
     * @return the IssueCodeOfPostExercise field
     */
    public IssueCodeOfPostExerciseField issueCodeOfPostExercise() {
        return issueCodeOfPostExercise;
    }

    /**
     * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment
     *
     * @return the AmortizationTypeCode field
     */
    public AmortizationTypeCodeField amortizationTypeCode() {
        return amortizationTypeCode;
    }

    /**
     * Level Payment Amount
     *
     * @return the LevelPaymentAmount field
     */
    public LevelPaymentAmountField levelPaymentAmount() {
        return levelPaymentAmount;
    }

    /**
     * Number of Months for Grace
     *
     * @return the NumberOfMonthsForGrace field
     */
    public NumberOfMonthsForGraceField numberOfMonthsForGrace() {
        return numberOfMonthsForGrace;
    }

    /**
     * 1: Simple Interest 2: Compounding Interest 3: Coupon Bond
     *
     * @return the InterestTypeCodeDuringAmortization field
     */
    public InterestTypeCodeDuringAmortizationField interestTypeCodeDuringAmortization() {
        return interestTypeCodeDuringAmortization;
    }

    /**
     * Number of Amortization
     *
     * @return the NumberOfAmortization field
     */
    public NumberOfAmortizationField numberOfAmortization() {
        return numberOfAmortization;
    }

    /**
     * Interest Rate Decision_Other Base Rate Name
     *
     * @return the InterestRateDecisionOtherBaseRateName field
     */
    public InterestRateDecisionOtherBaseRateNameField interestRateDecisionOtherBaseRateName() {
        return interestRateDecisionOtherBaseRateName;
    }

    /**
     * Spread
     *
     * @return the Spread field
     */
    public SpreadField spread() {
        return spread;
    }

    /**
     * 1: Morning 2: Afternoon
     *
     * @return the TimingOfInterestRateDecisionTypeCode field
     */
    public TimingOfInterestRateDecisionTypeCodeField timingOfInterestRateDecisionTypeCode() {
        return timingOfInterestRateDecisionTypeCode;
    }

    /**
     * Upper Limit_Coupon Rate
     *
     * @return the UpperLimitCouponRate field
     */
    public UpperLimitCouponRateField upperLimitCouponRate() {
        return upperLimitCouponRate;
    }

    /**
     * Lower Limit_Coupon Rate
     *
     * @return the LowerLimitCouponRate field
     */
    public LowerLimitCouponRateField lowerLimitCouponRate() {
        return lowerLimitCouponRate;
    }

    /**
     * The Date to Decide Interest Rate
     *
     * @return the TheDateToDecideInterestRate field
     */
    public TheDateToDecideInterestRateField theDateToDecideInterestRate() {
        return theDateToDecideInterestRate;
    }

    /**
     * 1st Call Exercise_Start Date
     *
     * @return the FirstCallExerciseStartDate field
     */
    public FirstCallExerciseStartDateField firstCallExerciseStartDate() {
        return firstCallExerciseStartDate;
    }

    /**
     * 1st Call Exercise_End Date
     *
     * @return the FirstCallExerciseEndDate field
     */
    public FirstCallExerciseEndDateField firstCallExerciseEndDate() {
        return firstCallExerciseEndDate;
    }

    /**
     * 2nd Call Exercise_Start Date
     *
     * @return the SecondCallExerciseStartDate field
     */
    public SecondCallExerciseStartDateField secondCallExerciseStartDate() {
        return secondCallExerciseStartDate;
    }

    /**
     * 2nd Call Exercise_End Date
     *
     * @return the SecondCallExerciseEndDate field
     */
    public SecondCallExerciseEndDateField secondCallExerciseEndDate() {
        return secondCallExerciseEndDate;
    }

    /**
     * 1st Put Exercise_Start Date
     *
     * @return the FirstPutExerciseStartDate field
     */
    public FirstPutExerciseStartDateField firstPutExerciseStartDate() {
        return firstPutExerciseStartDate;
    }

    /**
     * 1st Put Exercise_End Date
     *
     * @return the FirstPutExerciseEndDate field
     */
    public FirstPutExerciseEndDateField firstPutExerciseEndDate() {
        return firstPutExerciseEndDate;
    }

    /**
     * 2nd Put Exercise_Start Date
     *
     * @return the SecondPutExerciseStartDate field
     */
    public SecondPutExerciseStartDateField secondPutExerciseStartDate() {
        return secondPutExerciseStartDate;
    }

    /**
     * 2nd Put Exercise_End Date
     *
     * @return the SecondPutExerciseEndDate field
     */
    public SecondPutExerciseEndDateField secondPutExerciseEndDate() {
        return secondPutExerciseEndDate;
    }

    /**
     * 1: Previous Business Day (No accrued interest when coupon paid on the next business day) 2: Previous Business Day (Accrued interest applied when coupon paid on the next business day) 3: Next Busines
     *
     * @return the CouponPaymentDecisionCodeForBankHolidays field
     */
    public CouponPaymentDecisionCodeForBankHolidaysField couponPaymentDecisionCodeForBankHolidays() {
        return couponPaymentDecisionCodeForBankHolidays;
    }

    /**
     * Hybrid Bond
     *
     * @return the HybridBond field
     */
    public HybridBondField hybridBond() {
        return hybridBond;
    }

    /**
     * 0: Not applicable 1: Conversion 2: Write-off
     *
     * @return the CoCosTypeCode field
     */
    public CoCosTypeCodeField coCosTypeCode() {
        return coCosTypeCode;
    }

    /**
     * Coupon Rate Confirmation
     *
     * @return the CouponRateConfirmation field
     */
    public CouponRateConfirmationField couponRateConfirmation() {
        return couponRateConfirmation;
    }

    /**
     * Principal Guranteed Rate
     *
     * @return the PrincipalGuranteedRate field
     */
    public PrincipalGuranteedRateField principalGuranteedRate() {
        return principalGuranteedRate;
    }

    /**
     * Participating Rate
     *
     * @return the ParticipatingRate field
     */
    public ParticipatingRateField participatingRate() {
        return participatingRate;
    }

    /**
     * Maximum Yield
     *
     * @return the MaximumYield field
     */
    public MaximumYieldField maximumYield() {
        return maximumYield;
    }

    /**
     * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest
     *
     * @return the StripBondTypeCode field
     */
    public StripBondTypeCodeField stripBondTypeCode() {
        return stripBondTypeCode;
    }

    /**
     * Original Bond Type Code (Subjec to strip)
     *
     * @return the OriginalBondTypeCodeSubjecToStrip field
     */
    public OriginalBondTypeCodeSubjecToStripField originalBondTypeCodeSubjecToStrip() {
        return originalBondTypeCodeSubjecToStrip;
    }

    /**
     * Unstripped Balance
     *
     * @return the UnstrippedBalance field
     */
    public UnstrippedBalanceField unstrippedBalance() {
        return unstrippedBalance;
    }

    /**
     * Inflation Indexed Category
     *
     * @return the InflationIndexedCategory field
     */
    public InflationIndexedCategoryField inflationIndexedCategory() {
        return inflationIndexedCategory;
    }

    /**
     * Reference Index For Issue Date
     *
     * @return the ReferenceIndexForIssueDate field
     */
    public ReferenceIndexForIssueDateField referenceIndexForIssueDate() {
        return referenceIndexForIssueDate;
    }

    /**
     * 01: Final Quotes - KTB(3-Month) 02: Final Quotes - KTB(6-Month) 03: Final Quotes - KTB(1-Year) 04: Final Quotes - KTB(3-Year) 05: Final Quotes - KTB(5-Year) 06: Final Quotes - KTB(10-Year) 07: Final Q
     *
     * @return the CouponRateDecisionBaseRateTypeCode field
     */
    public CouponRateDecisionBaseRateTypeCodeField couponRateDecisionBaseRateTypeCode() {
        return couponRateDecisionBaseRateTypeCode;
    }

    /**
     * 1: 360 Days, 2: 365 Days, 3: 366 Days
     *
     * @return the BondOddLotDaysBaseInterestTypeCode field
     */
    public BondOddLotDaysBaseInterestTypeCodeField bondOddLotDaysBaseInterestTypeCode() {
        return bondOddLotDaysBaseInterestTypeCode;
    }

    /**
     * 1: Coupon Rate 2: Market Rate
     *
     * @return the BaseInterestRateOnBankHolidaysTypeCode field
     */
    public BaseInterestRateOnBankHolidaysTypeCodeField baseInterestRateOnBankHolidaysTypeCode() {
        return baseInterestRateOnBankHolidaysTypeCode;
    }

    /**
     * Accrued Interest Rate on Bank Holidays_Type Code
     *
     * @return the AccruedInterestRateOnBankHolidaysTypeCode field
     */
    public AccruedInterestRateOnBankHolidaysTypeCodeField accruedInterestRateOnBankHolidaysTypeCode() {
        return accruedInterestRateOnBankHolidaysTypeCode;
    }

    /**
     * 1: Prior to Business Day (No accrued interest) 2: Prior to Business Day (Accrued interest is added) 3: Post Business Day (No accrued interest) 4: Post Business Day (Accrued interest is added)
     *
     * @return the PrincipalPaymentMethodsOnBankHolidaysTypeCode field
     */
    public PrincipalPaymentMethodsOnBankHolidaysTypeCodeField principalPaymentMethodsOnBankHolidaysTypeCode() {
        return principalPaymentMethodsOnBankHolidaysTypeCode;
    }

    /**
     * 1: Coupon Rate 2: Market Rate
     *
     * @return the PrincipalBaseRateOnBankHolidaysTypeCode field
     */
    public PrincipalBaseRateOnBankHolidaysTypeCodeField principalBaseRateOnBankHolidaysTypeCode() {
        return principalBaseRateOnBankHolidaysTypeCode;
    }

    /**
     * Principal Accrued Interest Rate on Bank Holidays_Type Code
     *
     * @return the PrincipalAccruedInterestRateOnBankHolidaysTypeCode field
     */
    public PrincipalAccruedInterestRateOnBankHolidaysTypeCodeField principalAccruedInterestRateOnBankHolidaysTypeCode() {
        return principalAccruedInterestRateOnBankHolidaysTypeCode;
    }

    /**
     * Stop-out Rate
     *
     * @return the StopOutRate field
     */
    public StopOutRateField stopOutRate() {
        return stopOutRate;
    }

    /**
     * Crowdfunding
     *
     * @return the Crowdfunding field
     */
    public CrowdfundingField crowdfunding() {
        return crowdfunding;
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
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
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!transmissionDate.parse(data, cursor)) {
            return false;
        }
        cursor += TransmissionDateField.BYTE_LENGTH;
        if (!transmissionTimeLong.parse(data, cursor)) {
            return false;
        }
        cursor += TransmissionTimeLongField.BYTE_LENGTH;
        if (!recordProcessCategory.parse(data, cursor)) {
            return false;
        }
        cursor += RecordProcessCategoryField.BYTE_LENGTH;
        if (!abbreviatedIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameField.BYTE_LENGTH;
        if (!abbreviatedIssueNameInEn.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameInEnField.BYTE_LENGTH;
        if (!issuerCode.parse(data, cursor)) {
            return false;
        }
        cursor += IssuerCodeField.BYTE_LENGTH;
        if (!bondListingTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondListingTypeCodeField.BYTE_LENGTH;
        if (!bondCategoryCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondCategoryCodeField.BYTE_LENGTH;
        if (!bondTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondTypeCodeField.BYTE_LENGTH;
        if (!specialBondIssueCode.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialBondIssueCodeField.BYTE_LENGTH;
        if (!mbTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += MbTypeCodeField.BYTE_LENGTH;
        if (!bondGuaranteedTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondGuaranteedTypeCodeField.BYTE_LENGTH;
        if (!guaranteedRateForPayment.parse(data, cursor)) {
            return false;
        }
        cursor += GuaranteedRateForPaymentField.BYTE_LENGTH;
        if (!otherTypesOfBond.parse(data, cursor)) {
            return false;
        }
        cursor += OtherTypesOfBondField.BYTE_LENGTH;
        if (!optionEmbeddedTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += OptionEmbeddedTypeCodeField.BYTE_LENGTH;
        if (!couponPaymentTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPaymentTypeCodeField.BYTE_LENGTH;
        if (!riskBondRedemptionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += RiskBondRedemptionTypeCodeField.BYTE_LENGTH;
        if (!bondIssuanceTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondIssuanceTypeCodeField.BYTE_LENGTH;
        if (!securitizationTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritizationTypeCodeField.BYTE_LENGTH;
        if (!redemptionPriorityTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += RedemptionPriorityTypeCodeField.BYTE_LENGTH;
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
        if (!the1StCouponPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += The1StCouponPaymentDateField.BYTE_LENGTH;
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
        if (!numberOfMonthsToPayInterest.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMonthsToPayInterestField.BYTE_LENGTH;
        if (!bondSaleTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondSaleTypeCodeField.BYTE_LENGTH;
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
        if (!confirmationOfLumpSumPayment.parse(data, cursor)) {
            return false;
        }
        cursor += ConfirmationOfLumpSumPaymentField.BYTE_LENGTH;
        if (!currencyTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyTypeCodeField.BYTE_LENGTH;
        if (!redemptionRatioAtMaturity.parse(data, cursor)) {
            return false;
        }
        cursor += RedemptionRatioAtMaturityField.BYTE_LENGTH;
        if (!yieldToMaturity.parse(data, cursor)) {
            return false;
        }
        cursor += YieldToMaturityField.BYTE_LENGTH;
        if (!guaranteedYieldEffectiveDate.parse(data, cursor)) {
            return false;
        }
        cursor += GuaranteedYieldEffectiveDateField.BYTE_LENGTH;
        if (!additionalYield.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalYieldField.BYTE_LENGTH;
        if (!additionalYieldEffectiveDate.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalYieldEffectiveDateField.BYTE_LENGTH;
        if (!facilityFund.parse(data, cursor)) {
            return false;
        }
        cursor += FacilityFundField.BYTE_LENGTH;
        if (!maintenanceFund.parse(data, cursor)) {
            return false;
        }
        cursor += MaintenanceFundField.BYTE_LENGTH;
        if (!loanFund.parse(data, cursor)) {
            return false;
        }
        cursor += LoanFundField.BYTE_LENGTH;
        if (!otherFunds.parse(data, cursor)) {
            return false;
        }
        cursor += OtherFundsField.BYTE_LENGTH;
        if (!inscriptionTypeOfBond.parse(data, cursor)) {
            return false;
        }
        cursor += InscriptionTypeOfBondField.BYTE_LENGTH;
        if (!taxation.parse(data, cursor)) {
            return false;
        }
        cursor += TaxationField.BYTE_LENGTH;
        if (!bondLeadManagerCompanyCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondLeadManagerCompanyCodeField.BYTE_LENGTH;
        if (!paymentGuarantorCode.parse(data, cursor)) {
            return false;
        }
        cursor += PaymentGuarantorCodeField.BYTE_LENGTH;
        if (!trusteeCode.parse(data, cursor)) {
            return false;
        }
        cursor += TrusteeCodeField.BYTE_LENGTH;
        if (!registerInstituteCode.parse(data, cursor)) {
            return false;
        }
        cursor += RegisterInstituteCodeField.BYTE_LENGTH;
        if (!paymentAgentCode.parse(data, cursor)) {
            return false;
        }
        cursor += PaymentAgentCodeField.BYTE_LENGTH;
        if (!abbreviatedIssueCode.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueCodeField.BYTE_LENGTH;
        if (!bondDelistingReasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondDelistingReasonCodeField.BYTE_LENGTH;
        if (!bondDelistedDate.parse(data, cursor)) {
            return false;
        }
        cursor += BondDelistedDateField.BYTE_LENGTH;
        if (!equityLinkedBondRightsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += EquityLinkedBondRightsTypeCodeField.BYTE_LENGTH;
        if (!isin.parse(data, cursor)) {
            return false;
        }
        cursor += IsinField.BYTE_LENGTH;
        if (!issueNameShort.parse(data, cursor)) {
            return false;
        }
        cursor += IssueNameShortField.BYTE_LENGTH;
        if (!equityLinkedBondExercisePrice.parse(data, cursor)) {
            return false;
        }
        cursor += EquityLinkedBondExercisePriceField.BYTE_LENGTH;
        if (!exerciseRatio.parse(data, cursor)) {
            return false;
        }
        cursor += ExerciseRatioField.BYTE_LENGTH;
        if (!dateToStartExercising.parse(data, cursor)) {
            return false;
        }
        cursor += DateToStartExercisingField.BYTE_LENGTH;
        if (!dateToEndExercising.parse(data, cursor)) {
            return false;
        }
        cursor += DateToEndExercisingField.BYTE_LENGTH;
        if (!institutionCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstitutionCodeField.BYTE_LENGTH;
        if (!recordDateOfDividendPayout.parse(data, cursor)) {
            return false;
        }
        cursor += RecordDateOfDividendPayoutField.BYTE_LENGTH;
        if (!profitParticipatingAccumStatus.parse(data, cursor)) {
            return false;
        }
        cursor += ProfitParticipatingAccumStatusField.BYTE_LENGTH;
        if (!issueCodeOfPostExercise.parse(data, cursor)) {
            return false;
        }
        cursor += IssueCodeOfPostExerciseField.BYTE_LENGTH;
        if (!amortizationTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += AmortizationTypeCodeField.BYTE_LENGTH;
        if (!levelPaymentAmount.parse(data, cursor)) {
            return false;
        }
        cursor += LevelPaymentAmountField.BYTE_LENGTH;
        if (!numberOfMonthsForGrace.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMonthsForGraceField.BYTE_LENGTH;
        if (!interestTypeCodeDuringAmortization.parse(data, cursor)) {
            return false;
        }
        cursor += InterestTypeCodeDuringAmortizationField.BYTE_LENGTH;
        if (!numberOfAmortization.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfAmortizationField.BYTE_LENGTH;
        if (!interestRateDecisionOtherBaseRateName.parse(data, cursor)) {
            return false;
        }
        cursor += InterestRateDecisionOtherBaseRateNameField.BYTE_LENGTH;
        if (!spread.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadField.BYTE_LENGTH;
        if (!timingOfInterestRateDecisionTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += TimingOfInterestRateDecisionTypeCodeField.BYTE_LENGTH;
        if (!upperLimitCouponRate.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitCouponRateField.BYTE_LENGTH;
        if (!lowerLimitCouponRate.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLimitCouponRateField.BYTE_LENGTH;
        if (!theDateToDecideInterestRate.parse(data, cursor)) {
            return false;
        }
        cursor += TheDateToDecideInterestRateField.BYTE_LENGTH;
        if (!firstCallExerciseStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += FirstCallExerciseStartDateField.BYTE_LENGTH;
        if (!firstCallExerciseEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += FirstCallExerciseEndDateField.BYTE_LENGTH;
        if (!secondCallExerciseStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += SecondCallExerciseStartDateField.BYTE_LENGTH;
        if (!secondCallExerciseEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += SecondCallExerciseEndDateField.BYTE_LENGTH;
        if (!firstPutExerciseStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += FirstPutExerciseStartDateField.BYTE_LENGTH;
        if (!firstPutExerciseEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += FirstPutExerciseEndDateField.BYTE_LENGTH;
        if (!secondPutExerciseStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += SecondPutExerciseStartDateField.BYTE_LENGTH;
        if (!secondPutExerciseEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += SecondPutExerciseEndDateField.BYTE_LENGTH;
        if (!couponPaymentDecisionCodeForBankHolidays.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPaymentDecisionCodeForBankHolidaysField.BYTE_LENGTH;
        if (!hybridBond.parse(data, cursor)) {
            return false;
        }
        cursor += HybridBondField.BYTE_LENGTH;
        if (!coCosTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CoCosTypeCodeField.BYTE_LENGTH;
        if (!couponRateConfirmation.parse(data, cursor)) {
            return false;
        }
        cursor += CouponRateConfirmationField.BYTE_LENGTH;
        if (!principalGuranteedRate.parse(data, cursor)) {
            return false;
        }
        cursor += PrincipalGuranteedRateField.BYTE_LENGTH;
        if (!participatingRate.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipatingRateField.BYTE_LENGTH;
        if (!maximumYield.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumYieldField.BYTE_LENGTH;
        if (!stripBondTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += StripBondTypeCodeField.BYTE_LENGTH;
        if (!originalBondTypeCodeSubjecToStrip.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalBondTypeCodeSubjecToStripField.BYTE_LENGTH;
        if (!unstrippedBalance.parse(data, cursor)) {
            return false;
        }
        cursor += UnstrippedBalanceField.BYTE_LENGTH;
        if (!inflationIndexedCategory.parse(data, cursor)) {
            return false;
        }
        cursor += InflationIndexedCategoryField.BYTE_LENGTH;
        if (!referenceIndexForIssueDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceIndexForIssueDateField.BYTE_LENGTH;
        if (!couponRateDecisionBaseRateTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CouponRateDecisionBaseRateTypeCodeField.BYTE_LENGTH;
        if (!bondOddLotDaysBaseInterestTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BondOddLotDaysBaseInterestTypeCodeField.BYTE_LENGTH;
        if (!baseInterestRateOnBankHolidaysTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BaseInterestRateOnBankHolidaysTypeCodeField.BYTE_LENGTH;
        if (!accruedInterestRateOnBankHolidaysTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += AccruedInterestRateOnBankHolidaysTypeCodeField.BYTE_LENGTH;
        if (!principalPaymentMethodsOnBankHolidaysTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += PrincipalPaymentMethodsOnBankHolidaysTypeCodeField.BYTE_LENGTH;
        if (!principalBaseRateOnBankHolidaysTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += PrincipalBaseRateOnBankHolidaysTypeCodeField.BYTE_LENGTH;
        if (!principalAccruedInterestRateOnBankHolidaysTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += PrincipalAccruedInterestRateOnBankHolidaysTypeCodeField.BYTE_LENGTH;
        if (!stopOutRate.parse(data, cursor)) {
            return false;
        }
        cursor += StopOutRateField.BYTE_LENGTH;
        if (!crowdfunding.parse(data, cursor)) {
            return false;
        }
        cursor += CrowdfundingField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = transmissionDate.encode(data, cursor);
        cursor = transmissionTimeLong.encode(data, cursor);
        cursor = recordProcessCategory.encode(data, cursor);
        cursor = abbreviatedIssueName.encode(data, cursor);
        cursor = abbreviatedIssueNameInEn.encode(data, cursor);
        cursor = issuerCode.encode(data, cursor);
        cursor = bondListingTypeCode.encode(data, cursor);
        cursor = bondCategoryCode.encode(data, cursor);
        cursor = bondTypeCode.encode(data, cursor);
        cursor = specialBondIssueCode.encode(data, cursor);
        cursor = mbTypeCode.encode(data, cursor);
        cursor = bondGuaranteedTypeCode.encode(data, cursor);
        cursor = guaranteedRateForPayment.encode(data, cursor);
        cursor = otherTypesOfBond.encode(data, cursor);
        cursor = optionEmbeddedTypeCode.encode(data, cursor);
        cursor = couponPaymentTypeCode.encode(data, cursor);
        cursor = riskBondRedemptionTypeCode.encode(data, cursor);
        cursor = bondIssuanceTypeCode.encode(data, cursor);
        cursor = securitizationTypeCode.encode(data, cursor);
        cursor = redemptionPriorityTypeCode.encode(data, cursor);
        cursor = listingDate.encode(data, cursor);
        cursor = issueDate.encode(data, cursor);
        cursor = redemptionDate.encode(data, cursor);
        cursor = saleDate.encode(data, cursor);
        cursor = the1StCouponPaymentDate.encode(data, cursor);
        cursor = bondIssuanceRate.encode(data, cursor);
        cursor = couponRate.encode(data, cursor);
        cursor = monthlyCycleOfCouponPayment.encode(data, cursor);
        cursor = couponPaymentTimingCode.encode(data, cursor);
        cursor = interestPayment.encode(data, cursor);
        cursor = couponPaymentDateTypeCode.encode(data, cursor);
        cursor = decimalPointOfCouponTypeCode.encode(data, cursor);
        cursor = numberOfMonthsToPayInterest.encode(data, cursor);
        cursor = bondSaleTypeCode.encode(data, cursor);
        cursor = preIssueSaleCouponPaymentTypeCode.encode(data, cursor);
        cursor = issuingAmount.encode(data, cursor);
        cursor = listedAmount.encode(data, cursor);
        cursor = confirmationOfLumpSumPayment.encode(data, cursor);
        cursor = currencyTypeCode.encode(data, cursor);
        cursor = redemptionRatioAtMaturity.encode(data, cursor);
        cursor = yieldToMaturity.encode(data, cursor);
        cursor = guaranteedYieldEffectiveDate.encode(data, cursor);
        cursor = additionalYield.encode(data, cursor);
        cursor = additionalYieldEffectiveDate.encode(data, cursor);
        cursor = facilityFund.encode(data, cursor);
        cursor = maintenanceFund.encode(data, cursor);
        cursor = loanFund.encode(data, cursor);
        cursor = otherFunds.encode(data, cursor);
        cursor = inscriptionTypeOfBond.encode(data, cursor);
        cursor = taxation.encode(data, cursor);
        cursor = bondLeadManagerCompanyCode.encode(data, cursor);
        cursor = paymentGuarantorCode.encode(data, cursor);
        cursor = trusteeCode.encode(data, cursor);
        cursor = registerInstituteCode.encode(data, cursor);
        cursor = paymentAgentCode.encode(data, cursor);
        cursor = abbreviatedIssueCode.encode(data, cursor);
        cursor = bondDelistingReasonCode.encode(data, cursor);
        cursor = bondDelistedDate.encode(data, cursor);
        cursor = equityLinkedBondRightsTypeCode.encode(data, cursor);
        cursor = isin.encode(data, cursor);
        cursor = issueNameShort.encode(data, cursor);
        cursor = equityLinkedBondExercisePrice.encode(data, cursor);
        cursor = exerciseRatio.encode(data, cursor);
        cursor = dateToStartExercising.encode(data, cursor);
        cursor = dateToEndExercising.encode(data, cursor);
        cursor = institutionCode.encode(data, cursor);
        cursor = recordDateOfDividendPayout.encode(data, cursor);
        cursor = profitParticipatingAccumStatus.encode(data, cursor);
        cursor = issueCodeOfPostExercise.encode(data, cursor);
        cursor = amortizationTypeCode.encode(data, cursor);
        cursor = levelPaymentAmount.encode(data, cursor);
        cursor = numberOfMonthsForGrace.encode(data, cursor);
        cursor = interestTypeCodeDuringAmortization.encode(data, cursor);
        cursor = numberOfAmortization.encode(data, cursor);
        cursor = interestRateDecisionOtherBaseRateName.encode(data, cursor);
        cursor = spread.encode(data, cursor);
        cursor = timingOfInterestRateDecisionTypeCode.encode(data, cursor);
        cursor = upperLimitCouponRate.encode(data, cursor);
        cursor = lowerLimitCouponRate.encode(data, cursor);
        cursor = theDateToDecideInterestRate.encode(data, cursor);
        cursor = firstCallExerciseStartDate.encode(data, cursor);
        cursor = firstCallExerciseEndDate.encode(data, cursor);
        cursor = secondCallExerciseStartDate.encode(data, cursor);
        cursor = secondCallExerciseEndDate.encode(data, cursor);
        cursor = firstPutExerciseStartDate.encode(data, cursor);
        cursor = firstPutExerciseEndDate.encode(data, cursor);
        cursor = secondPutExerciseStartDate.encode(data, cursor);
        cursor = secondPutExerciseEndDate.encode(data, cursor);
        cursor = couponPaymentDecisionCodeForBankHolidays.encode(data, cursor);
        cursor = hybridBond.encode(data, cursor);
        cursor = coCosTypeCode.encode(data, cursor);
        cursor = couponRateConfirmation.encode(data, cursor);
        cursor = principalGuranteedRate.encode(data, cursor);
        cursor = participatingRate.encode(data, cursor);
        cursor = maximumYield.encode(data, cursor);
        cursor = stripBondTypeCode.encode(data, cursor);
        cursor = originalBondTypeCodeSubjecToStrip.encode(data, cursor);
        cursor = unstrippedBalance.encode(data, cursor);
        cursor = inflationIndexedCategory.encode(data, cursor);
        cursor = referenceIndexForIssueDate.encode(data, cursor);
        cursor = couponRateDecisionBaseRateTypeCode.encode(data, cursor);
        cursor = bondOddLotDaysBaseInterestTypeCode.encode(data, cursor);
        cursor = baseInterestRateOnBankHolidaysTypeCode.encode(data, cursor);
        cursor = accruedInterestRateOnBankHolidaysTypeCode.encode(data, cursor);
        cursor = principalPaymentMethodsOnBankHolidaysTypeCode.encode(data, cursor);
        cursor = principalBaseRateOnBankHolidaysTypeCode.encode(data, cursor);
        cursor = principalAccruedInterestRateOnBankHolidaysTypeCode.encode(data, cursor);
        cursor = stopOutRate.encode(data, cursor);
        cursor = crowdfunding.encode(data, cursor);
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
            case "TransmissionDate" -> Optional.of(transmissionDate);
            case "TransmissionTimeLong" -> Optional.of(transmissionTimeLong);
            case "RecordProcessCategory" -> Optional.of(recordProcessCategory);
            case "AbbreviatedIssueName" -> Optional.of(abbreviatedIssueName);
            case "AbbreviatedIssueNameInEn" -> Optional.of(abbreviatedIssueNameInEn);
            case "IssuerCode" -> Optional.of(issuerCode);
            case "BondListingTypeCode" -> Optional.of(bondListingTypeCode);
            case "BondCategoryCode" -> Optional.of(bondCategoryCode);
            case "BondTypeCode" -> Optional.of(bondTypeCode);
            case "SpecialBondIssueCode" -> Optional.of(specialBondIssueCode);
            case "MbTypeCode" -> Optional.of(mbTypeCode);
            case "BondGuaranteedTypeCode" -> Optional.of(bondGuaranteedTypeCode);
            case "GuaranteedRateForPayment" -> Optional.of(guaranteedRateForPayment);
            case "OtherTypesOfBond" -> Optional.of(otherTypesOfBond);
            case "OptionEmbeddedTypeCode" -> Optional.of(optionEmbeddedTypeCode);
            case "CouponPaymentTypeCode" -> Optional.of(couponPaymentTypeCode);
            case "RiskBondRedemptionTypeCode" -> Optional.of(riskBondRedemptionTypeCode);
            case "BondIssuanceTypeCode" -> Optional.of(bondIssuanceTypeCode);
            case "SecuritizationTypeCode" -> Optional.of(securitizationTypeCode);
            case "RedemptionPriorityTypeCode" -> Optional.of(redemptionPriorityTypeCode);
            case "ListingDate" -> Optional.of(listingDate);
            case "IssueDate" -> Optional.of(issueDate);
            case "RedemptionDate" -> Optional.of(redemptionDate);
            case "SaleDate" -> Optional.of(saleDate);
            case "The1StCouponPaymentDate" -> Optional.of(the1StCouponPaymentDate);
            case "BondIssuanceRate" -> Optional.of(bondIssuanceRate);
            case "CouponRate" -> Optional.of(couponRate);
            case "MonthlyCycleOfCouponPayment" -> Optional.of(monthlyCycleOfCouponPayment);
            case "CouponPaymentTimingCode" -> Optional.of(couponPaymentTimingCode);
            case "InterestPayment" -> Optional.of(interestPayment);
            case "CouponPaymentDateTypeCode" -> Optional.of(couponPaymentDateTypeCode);
            case "DecimalPointOfCouponTypeCode" -> Optional.of(decimalPointOfCouponTypeCode);
            case "NumberOfMonthsToPayInterest" -> Optional.of(numberOfMonthsToPayInterest);
            case "BondSaleTypeCode" -> Optional.of(bondSaleTypeCode);
            case "PreIssueSaleCouponPaymentTypeCode" -> Optional.of(preIssueSaleCouponPaymentTypeCode);
            case "IssuingAmount" -> Optional.of(issuingAmount);
            case "ListedAmount" -> Optional.of(listedAmount);
            case "ConfirmationOfLumpSumPayment" -> Optional.of(confirmationOfLumpSumPayment);
            case "CurrencyTypeCode" -> Optional.of(currencyTypeCode);
            case "RedemptionRatioAtMaturity" -> Optional.of(redemptionRatioAtMaturity);
            case "YieldToMaturity" -> Optional.of(yieldToMaturity);
            case "GuaranteedYieldEffectiveDate" -> Optional.of(guaranteedYieldEffectiveDate);
            case "AdditionalYield" -> Optional.of(additionalYield);
            case "AdditionalYieldEffectiveDate" -> Optional.of(additionalYieldEffectiveDate);
            case "FacilityFund" -> Optional.of(facilityFund);
            case "MaintenanceFund" -> Optional.of(maintenanceFund);
            case "LoanFund" -> Optional.of(loanFund);
            case "OtherFunds" -> Optional.of(otherFunds);
            case "InscriptionTypeOfBond" -> Optional.of(inscriptionTypeOfBond);
            case "Taxation" -> Optional.of(taxation);
            case "BondLeadManagerCompanyCode" -> Optional.of(bondLeadManagerCompanyCode);
            case "PaymentGuarantorCode" -> Optional.of(paymentGuarantorCode);
            case "TrusteeCode" -> Optional.of(trusteeCode);
            case "RegisterInstituteCode" -> Optional.of(registerInstituteCode);
            case "PaymentAgentCode" -> Optional.of(paymentAgentCode);
            case "AbbreviatedIssueCode" -> Optional.of(abbreviatedIssueCode);
            case "BondDelistingReasonCode" -> Optional.of(bondDelistingReasonCode);
            case "BondDelistedDate" -> Optional.of(bondDelistedDate);
            case "EquityLinkedBondRightsTypeCode" -> Optional.of(equityLinkedBondRightsTypeCode);
            case "Isin" -> Optional.of(isin);
            case "IssueNameShort" -> Optional.of(issueNameShort);
            case "EquityLinkedBondExercisePrice" -> Optional.of(equityLinkedBondExercisePrice);
            case "ExerciseRatio" -> Optional.of(exerciseRatio);
            case "DateToStartExercising" -> Optional.of(dateToStartExercising);
            case "DateToEndExercising" -> Optional.of(dateToEndExercising);
            case "InstitutionCode" -> Optional.of(institutionCode);
            case "RecordDateOfDividendPayout" -> Optional.of(recordDateOfDividendPayout);
            case "ProfitParticipatingAccumStatus" -> Optional.of(profitParticipatingAccumStatus);
            case "IssueCodeOfPostExercise" -> Optional.of(issueCodeOfPostExercise);
            case "AmortizationTypeCode" -> Optional.of(amortizationTypeCode);
            case "LevelPaymentAmount" -> Optional.of(levelPaymentAmount);
            case "NumberOfMonthsForGrace" -> Optional.of(numberOfMonthsForGrace);
            case "InterestTypeCodeDuringAmortization" -> Optional.of(interestTypeCodeDuringAmortization);
            case "NumberOfAmortization" -> Optional.of(numberOfAmortization);
            case "InterestRateDecisionOtherBaseRateName" -> Optional.of(interestRateDecisionOtherBaseRateName);
            case "Spread" -> Optional.of(spread);
            case "TimingOfInterestRateDecisionTypeCode" -> Optional.of(timingOfInterestRateDecisionTypeCode);
            case "UpperLimitCouponRate" -> Optional.of(upperLimitCouponRate);
            case "LowerLimitCouponRate" -> Optional.of(lowerLimitCouponRate);
            case "TheDateToDecideInterestRate" -> Optional.of(theDateToDecideInterestRate);
            case "FirstCallExerciseStartDate" -> Optional.of(firstCallExerciseStartDate);
            case "FirstCallExerciseEndDate" -> Optional.of(firstCallExerciseEndDate);
            case "SecondCallExerciseStartDate" -> Optional.of(secondCallExerciseStartDate);
            case "SecondCallExerciseEndDate" -> Optional.of(secondCallExerciseEndDate);
            case "FirstPutExerciseStartDate" -> Optional.of(firstPutExerciseStartDate);
            case "FirstPutExerciseEndDate" -> Optional.of(firstPutExerciseEndDate);
            case "SecondPutExerciseStartDate" -> Optional.of(secondPutExerciseStartDate);
            case "SecondPutExerciseEndDate" -> Optional.of(secondPutExerciseEndDate);
            case "CouponPaymentDecisionCodeForBankHolidays" -> Optional.of(couponPaymentDecisionCodeForBankHolidays);
            case "HybridBond" -> Optional.of(hybridBond);
            case "CoCosTypeCode" -> Optional.of(coCosTypeCode);
            case "CouponRateConfirmation" -> Optional.of(couponRateConfirmation);
            case "PrincipalGuranteedRate" -> Optional.of(principalGuranteedRate);
            case "ParticipatingRate" -> Optional.of(participatingRate);
            case "MaximumYield" -> Optional.of(maximumYield);
            case "StripBondTypeCode" -> Optional.of(stripBondTypeCode);
            case "OriginalBondTypeCodeSubjecToStrip" -> Optional.of(originalBondTypeCodeSubjecToStrip);
            case "UnstrippedBalance" -> Optional.of(unstrippedBalance);
            case "InflationIndexedCategory" -> Optional.of(inflationIndexedCategory);
            case "ReferenceIndexForIssueDate" -> Optional.of(referenceIndexForIssueDate);
            case "CouponRateDecisionBaseRateTypeCode" -> Optional.of(couponRateDecisionBaseRateTypeCode);
            case "BondOddLotDaysBaseInterestTypeCode" -> Optional.of(bondOddLotDaysBaseInterestTypeCode);
            case "BaseInterestRateOnBankHolidaysTypeCode" -> Optional.of(baseInterestRateOnBankHolidaysTypeCode);
            case "AccruedInterestRateOnBankHolidaysTypeCode" -> Optional.of(accruedInterestRateOnBankHolidaysTypeCode);
            case "PrincipalPaymentMethodsOnBankHolidaysTypeCode" -> Optional.of(principalPaymentMethodsOnBankHolidaysTypeCode);
            case "PrincipalBaseRateOnBankHolidaysTypeCode" -> Optional.of(principalBaseRateOnBankHolidaysTypeCode);
            case "PrincipalAccruedInterestRateOnBankHolidaysTypeCode" -> Optional.of(principalAccruedInterestRateOnBankHolidaysTypeCode);
            case "StopOutRate" -> Optional.of(stopOutRate);
            case "Crowdfunding" -> Optional.of(crowdfunding);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondsIsinIssueInformationMessage message)) {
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
        if (!(other instanceof BondsIsinIssueInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
