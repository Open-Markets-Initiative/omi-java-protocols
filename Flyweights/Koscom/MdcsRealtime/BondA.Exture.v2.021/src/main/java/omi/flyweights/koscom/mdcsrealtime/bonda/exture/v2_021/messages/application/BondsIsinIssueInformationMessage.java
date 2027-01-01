package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.AmortizationTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.BaseInterestRateOnBankHolidaysTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.BondGuaranteedTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.BondListingTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.BondOddLotDaysBaseInterestTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.BondSaleTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.CoCosTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.CouponPaymentDateTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.CouponPaymentDecisionCodeForBankHolidays;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.CouponPaymentTimingCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.CurrencyTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.DecimalPointOfCouponTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.InterestPayment;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.InterestTypeCodeDuringAmortization;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.MbTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.OptionEmbeddedTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.OtherTypesOfBond;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.PreIssueSaleCouponPaymentTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.PrincipalBaseRateOnBankHolidaysTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.PrincipalPaymentMethodsOnBankHolidaysTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.RecordDateOfDividendPayout;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.RecordProcessCategory;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.RedemptionPriorityTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.RiskBondRedemptionTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.StripBondTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.TimingOfInterestRateDecisionTypeCode;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.TextView;

/**
 * Represents the BondsIsinIssueInformationMessage message from the BondA protocol.
 *
 * <p>
 * Bonds ISIN Issue Information (IFMSRID0038) — Bonds A. Comprehensive bond issue reference data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondsIsinIssueInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bonds Isin Issue Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 898;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #transmissionDate()} starts, from the message's start.
     */
    public static final int TRANSMISSION_DATE_OFFSET = 20;

    /**
     * Where {@link #transmissionTimeLong()} starts, from the message's start.
     */
    public static final int TRANSMISSION_TIME_LONG_OFFSET = 28;

    /**
     * Where {@link #recordProcessCategory()} starts, from the message's start.
     */
    public static final int RECORD_PROCESS_CATEGORY_OFFSET = 37;

    /**
     * Where {@link #abbreviatedIssueName()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_OFFSET = 38;

    /**
     * Where {@link #abbreviatedIssueNameInEn()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_IN_EN_OFFSET = 78;

    /**
     * Where {@link #issuerCode()} starts, from the message's start.
     */
    public static final int ISSUER_CODE_OFFSET = 118;

    /**
     * Where {@link #bondListingTypeCode()} starts, from the message's start.
     */
    public static final int BOND_LISTING_TYPE_CODE_OFFSET = 123;

    /**
     * Where {@link #bondCategoryCode()} starts, from the message's start.
     */
    public static final int BOND_CATEGORY_CODE_OFFSET = 124;

    /**
     * Where {@link #bondTypeCode()} starts, from the message's start.
     */
    public static final int BOND_TYPE_CODE_OFFSET = 130;

    /**
     * Where {@link #specialBondIssueCode()} starts, from the message's start.
     */
    public static final int SPECIAL_BOND_ISSUE_CODE_OFFSET = 132;

    /**
     * Where {@link #mbTypeCode()} starts, from the message's start.
     */
    public static final int MB_TYPE_CODE_OFFSET = 135;

    /**
     * Where {@link #bondGuaranteedTypeCode()} starts, from the message's start.
     */
    public static final int BOND_GUARANTEED_TYPE_CODE_OFFSET = 136;

    /**
     * Where {@link #guaranteedRateForPayment()} starts, from the message's start.
     */
    public static final int GUARANTEED_RATE_FOR_PAYMENT_OFFSET = 137;

    /**
     * The decimal places of {@link #guaranteedRateForPayment()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int GUARANTEED_RATE_FOR_PAYMENT_DECIMALS = 6;

    /**
     * Where {@link #otherTypesOfBond()} starts, from the message's start.
     */
    public static final int OTHER_TYPES_OF_BOND_OFFSET = 150;

    /**
     * Where {@link #optionEmbeddedTypeCode()} starts, from the message's start.
     */
    public static final int OPTION_EMBEDDED_TYPE_CODE_OFFSET = 151;

    /**
     * Where {@link #couponPaymentTypeCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_TYPE_CODE_OFFSET = 152;

    /**
     * Where {@link #riskBondRedemptionTypeCode()} starts, from the message's start.
     */
    public static final int RISK_BOND_REDEMPTION_TYPE_CODE_OFFSET = 154;

    /**
     * Where {@link #bondIssuanceTypeCode()} starts, from the message's start.
     */
    public static final int BOND_ISSUANCE_TYPE_CODE_OFFSET = 155;

    /**
     * Where {@link #securitizationTypeCode()} starts, from the message's start.
     */
    public static final int SECURITIZATION_TYPE_CODE_OFFSET = 158;

    /**
     * Where {@link #redemptionPriorityTypeCode()} starts, from the message's start.
     */
    public static final int REDEMPTION_PRIORITY_TYPE_CODE_OFFSET = 160;

    /**
     * Where {@link #listingDate()} starts, from the message's start.
     */
    public static final int LISTING_DATE_OFFSET = 161;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 169;

    /**
     * Where {@link #redemptionDate()} starts, from the message's start.
     */
    public static final int REDEMPTION_DATE_OFFSET = 177;

    /**
     * Where {@link #saleDate()} starts, from the message's start.
     */
    public static final int SALE_DATE_OFFSET = 185;

    /**
     * Where {@link #the1StCouponPaymentDate()} starts, from the message's start.
     */
    public static final int THE_1_ST_COUPON_PAYMENT_DATE_OFFSET = 193;

    /**
     * Where {@link #bondIssuanceRate()} starts, from the message's start.
     */
    public static final int BOND_ISSUANCE_RATE_OFFSET = 201;

    /**
     * The decimal places of {@link #bondIssuanceRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BOND_ISSUANCE_RATE_DECIMALS = 6;

    /**
     * Where {@link #couponRate()} starts, from the message's start.
     */
    public static final int COUPON_RATE_OFFSET = 214;

    /**
     * The decimal places of {@link #couponRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int COUPON_RATE_DECIMALS = 5;

    /**
     * Where {@link #monthlyCycleOfCouponPayment()} starts, from the message's start.
     */
    public static final int MONTHLY_CYCLE_OF_COUPON_PAYMENT_OFFSET = 228;

    /**
     * Where {@link #couponPaymentTimingCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_TIMING_CODE_OFFSET = 232;

    /**
     * Where {@link #interestPayment()} starts, from the message's start.
     */
    public static final int INTEREST_PAYMENT_OFFSET = 233;

    /**
     * Where {@link #couponPaymentDateTypeCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_DATE_TYPE_CODE_OFFSET = 234;

    /**
     * Where {@link #decimalPointOfCouponTypeCode()} starts, from the message's start.
     */
    public static final int DECIMAL_POINT_OF_COUPON_TYPE_CODE_OFFSET = 235;

    /**
     * Where {@link #numberOfMonthsToPayInterest()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MONTHS_TO_PAY_INTEREST_OFFSET = 236;

    /**
     * Where {@link #bondSaleTypeCode()} starts, from the message's start.
     */
    public static final int BOND_SALE_TYPE_CODE_OFFSET = 240;

    /**
     * Where {@link #preIssueSaleCouponPaymentTypeCode()} starts, from the message's start.
     */
    public static final int PRE_ISSUE_SALE_COUPON_PAYMENT_TYPE_CODE_OFFSET = 241;

    /**
     * Where {@link #issuingAmount()} starts, from the message's start.
     */
    public static final int ISSUING_AMOUNT_OFFSET = 242;

    /**
     * The decimal places of {@link #issuingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ISSUING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #listedAmount()} starts, from the message's start.
     */
    public static final int LISTED_AMOUNT_OFFSET = 264;

    /**
     * The decimal places of {@link #listedAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LISTED_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #confirmationOfLumpSumPayment()} starts, from the message's start.
     */
    public static final int CONFIRMATION_OF_LUMP_SUM_PAYMENT_OFFSET = 286;

    /**
     * Where {@link #currencyTypeCode()} starts, from the message's start.
     */
    public static final int CURRENCY_TYPE_CODE_OFFSET = 287;

    /**
     * Where {@link #redemptionRatioAtMaturity()} starts, from the message's start.
     */
    public static final int REDEMPTION_RATIO_AT_MATURITY_OFFSET = 288;

    /**
     * The decimal places of {@link #redemptionRatioAtMaturity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int REDEMPTION_RATIO_AT_MATURITY_DECIMALS = 6;

    /**
     * Where {@link #yieldToMaturity()} starts, from the message's start.
     */
    public static final int YIELD_TO_MATURITY_OFFSET = 301;

    /**
     * The decimal places of {@link #yieldToMaturity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int YIELD_TO_MATURITY_DECIMALS = 6;

    /**
     * Where {@link #guaranteedYieldEffectiveDate()} starts, from the message's start.
     */
    public static final int GUARANTEED_YIELD_EFFECTIVE_DATE_OFFSET = 314;

    /**
     * Where {@link #additionalYield()} starts, from the message's start.
     */
    public static final int ADDITIONAL_YIELD_OFFSET = 322;

    /**
     * The decimal places of {@link #additionalYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ADDITIONAL_YIELD_DECIMALS = 6;

    /**
     * Where {@link #additionalYieldEffectiveDate()} starts, from the message's start.
     */
    public static final int ADDITIONAL_YIELD_EFFECTIVE_DATE_OFFSET = 335;

    /**
     * Where {@link #facilityFund()} starts, from the message's start.
     */
    public static final int FACILITY_FUND_OFFSET = 343;

    /**
     * The decimal places of {@link #facilityFund()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int FACILITY_FUND_DECIMALS = 3;

    /**
     * Where {@link #maintenanceFund()} starts, from the message's start.
     */
    public static final int MAINTENANCE_FUND_OFFSET = 365;

    /**
     * The decimal places of {@link #maintenanceFund()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MAINTENANCE_FUND_DECIMALS = 3;

    /**
     * Where {@link #loanFund()} starts, from the message's start.
     */
    public static final int LOAN_FUND_OFFSET = 387;

    /**
     * The decimal places of {@link #loanFund()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LOAN_FUND_DECIMALS = 3;

    /**
     * Where {@link #otherFunds()} starts, from the message's start.
     */
    public static final int OTHER_FUNDS_OFFSET = 409;

    /**
     * The decimal places of {@link #otherFunds()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int OTHER_FUNDS_DECIMALS = 3;

    /**
     * Where {@link #inscriptionTypeOfBond()} starts, from the message's start.
     */
    public static final int INSCRIPTION_TYPE_OF_BOND_OFFSET = 431;

    /**
     * Where {@link #taxation()} starts, from the message's start.
     */
    public static final int TAXATION_OFFSET = 432;

    /**
     * Where {@link #bondLeadManagerCompanyCode()} starts, from the message's start.
     */
    public static final int BOND_LEAD_MANAGER_COMPANY_CODE_OFFSET = 433;

    /**
     * Where {@link #paymentGuarantorCode()} starts, from the message's start.
     */
    public static final int PAYMENT_GUARANTOR_CODE_OFFSET = 437;

    /**
     * Where {@link #trusteeCode()} starts, from the message's start.
     */
    public static final int TRUSTEE_CODE_OFFSET = 441;

    /**
     * Where {@link #registerInstituteCode()} starts, from the message's start.
     */
    public static final int REGISTER_INSTITUTE_CODE_OFFSET = 445;

    /**
     * Where {@link #paymentAgentCode()} starts, from the message's start.
     */
    public static final int PAYMENT_AGENT_CODE_OFFSET = 449;

    /**
     * Where {@link #abbreviatedIssueCode()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_CODE_OFFSET = 453;

    /**
     * Where {@link #bondDelistingReasonCode()} starts, from the message's start.
     */
    public static final int BOND_DELISTING_REASON_CODE_OFFSET = 462;

    /**
     * Where {@link #bondDelistedDate()} starts, from the message's start.
     */
    public static final int BOND_DELISTED_DATE_OFFSET = 464;

    /**
     * Where {@link #equityLinkedBondRightsTypeCode()} starts, from the message's start.
     */
    public static final int EQUITY_LINKED_BOND_RIGHTS_TYPE_CODE_OFFSET = 472;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 474;

    /**
     * Where {@link #issueNameShort()} starts, from the message's start.
     */
    public static final int ISSUE_NAME_SHORT_OFFSET = 486;

    /**
     * Where {@link #equityLinkedBondExercisePrice()} starts, from the message's start.
     */
    public static final int EQUITY_LINKED_BOND_EXERCISE_PRICE_OFFSET = 546;

    /**
     * The decimal places of {@link #equityLinkedBondExercisePrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EQUITY_LINKED_BOND_EXERCISE_PRICE_DECIMALS = 3;

    /**
     * Where {@link #exerciseRatio()} starts, from the message's start.
     */
    public static final int EXERCISE_RATIO_OFFSET = 557;

    /**
     * The decimal places of {@link #exerciseRatio()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_RATIO_DECIMALS = 2;

    /**
     * Where {@link #dateToStartExercising()} starts, from the message's start.
     */
    public static final int DATE_TO_START_EXERCISING_OFFSET = 564;

    /**
     * Where {@link #dateToEndExercising()} starts, from the message's start.
     */
    public static final int DATE_TO_END_EXERCISING_OFFSET = 572;

    /**
     * Where {@link #institutionCode()} starts, from the message's start.
     */
    public static final int INSTITUTION_CODE_OFFSET = 580;

    /**
     * Where {@link #recordDateOfDividendPayout()} starts, from the message's start.
     */
    public static final int RECORD_DATE_OF_DIVIDEND_PAYOUT_OFFSET = 584;

    /**
     * Where {@link #profitParticipatingAccumStatus()} starts, from the message's start.
     */
    public static final int PROFIT_PARTICIPATING_ACCUM_STATUS_OFFSET = 585;

    /**
     * Where {@link #issueCodeOfPostExercise()} starts, from the message's start.
     */
    public static final int ISSUE_CODE_OF_POST_EXERCISE_OFFSET = 586;

    /**
     * Where {@link #amortizationTypeCode()} starts, from the message's start.
     */
    public static final int AMORTIZATION_TYPE_CODE_OFFSET = 598;

    /**
     * Where {@link #levelPaymentAmount()} starts, from the message's start.
     */
    public static final int LEVEL_PAYMENT_AMOUNT_OFFSET = 599;

    /**
     * The decimal places of {@link #levelPaymentAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LEVEL_PAYMENT_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #numberOfMonthsForGrace()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MONTHS_FOR_GRACE_OFFSET = 621;

    /**
     * Where {@link #interestTypeCodeDuringAmortization()} starts, from the message's start.
     */
    public static final int INTEREST_TYPE_CODE_DURING_AMORTIZATION_OFFSET = 625;

    /**
     * Where {@link #numberOfAmortization()} starts, from the message's start.
     */
    public static final int NUMBER_OF_AMORTIZATION_OFFSET = 626;

    /**
     * Where {@link #interestRateDecisionOtherBaseRateName()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_DECISION_OTHER_BASE_RATE_NAME_OFFSET = 631;

    /**
     * Where {@link #spread()} starts, from the message's start.
     */
    public static final int SPREAD_OFFSET = 651;

    /**
     * The decimal places of {@link #spread()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_DECIMALS = 5;

    /**
     * Where {@link #timingOfInterestRateDecisionTypeCode()} starts, from the message's start.
     */
    public static final int TIMING_OF_INTEREST_RATE_DECISION_TYPE_CODE_OFFSET = 661;

    /**
     * Where {@link #upperLimitCouponRate()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_COUPON_RATE_OFFSET = 662;

    /**
     * The decimal places of {@link #upperLimitCouponRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UPPER_LIMIT_COUPON_RATE_DECIMALS = 5;

    /**
     * Where {@link #lowerLimitCouponRate()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_COUPON_RATE_OFFSET = 676;

    /**
     * The decimal places of {@link #lowerLimitCouponRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LOWER_LIMIT_COUPON_RATE_DECIMALS = 5;

    /**
     * Where {@link #theDateToDecideInterestRate()} starts, from the message's start.
     */
    public static final int THE_DATE_TO_DECIDE_INTEREST_RATE_OFFSET = 690;

    /**
     * Where {@link #firstCallExerciseStartDate()} starts, from the message's start.
     */
    public static final int FIRST_CALL_EXERCISE_START_DATE_OFFSET = 698;

    /**
     * Where {@link #firstCallExerciseEndDate()} starts, from the message's start.
     */
    public static final int FIRST_CALL_EXERCISE_END_DATE_OFFSET = 706;

    /**
     * Where {@link #secondCallExerciseStartDate()} starts, from the message's start.
     */
    public static final int SECOND_CALL_EXERCISE_START_DATE_OFFSET = 714;

    /**
     * Where {@link #secondCallExerciseEndDate()} starts, from the message's start.
     */
    public static final int SECOND_CALL_EXERCISE_END_DATE_OFFSET = 722;

    /**
     * Where {@link #firstPutExerciseStartDate()} starts, from the message's start.
     */
    public static final int FIRST_PUT_EXERCISE_START_DATE_OFFSET = 730;

    /**
     * Where {@link #firstPutExerciseEndDate()} starts, from the message's start.
     */
    public static final int FIRST_PUT_EXERCISE_END_DATE_OFFSET = 738;

    /**
     * Where {@link #secondPutExerciseStartDate()} starts, from the message's start.
     */
    public static final int SECOND_PUT_EXERCISE_START_DATE_OFFSET = 746;

    /**
     * Where {@link #secondPutExerciseEndDate()} starts, from the message's start.
     */
    public static final int SECOND_PUT_EXERCISE_END_DATE_OFFSET = 754;

    /**
     * Where {@link #couponPaymentDecisionCodeForBankHolidays()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_DECISION_CODE_FOR_BANK_HOLIDAYS_OFFSET = 762;

    /**
     * Where {@link #hybridBond()} starts, from the message's start.
     */
    public static final int HYBRID_BOND_OFFSET = 763;

    /**
     * Where {@link #coCosTypeCode()} starts, from the message's start.
     */
    public static final int CO_COS_TYPE_CODE_OFFSET = 764;

    /**
     * Where {@link #couponRateConfirmation()} starts, from the message's start.
     */
    public static final int COUPON_RATE_CONFIRMATION_OFFSET = 765;

    /**
     * Where {@link #principalGuranteedRate()} starts, from the message's start.
     */
    public static final int PRINCIPAL_GURANTEED_RATE_OFFSET = 766;

    /**
     * The decimal places of {@link #principalGuranteedRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PRINCIPAL_GURANTEED_RATE_DECIMALS = 6;

    /**
     * Where {@link #participatingRate()} starts, from the message's start.
     */
    public static final int PARTICIPATING_RATE_OFFSET = 779;

    /**
     * The decimal places of {@link #participatingRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PARTICIPATING_RATE_DECIMALS = 6;

    /**
     * Where {@link #maximumYield()} starts, from the message's start.
     */
    public static final int MAXIMUM_YIELD_OFFSET = 790;

    /**
     * The decimal places of {@link #maximumYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_YIELD_DECIMALS = 6;

    /**
     * Where {@link #stripBondTypeCode()} starts, from the message's start.
     */
    public static final int STRIP_BOND_TYPE_CODE_OFFSET = 801;

    /**
     * Where {@link #originalBondTypeCodeSubjecToStrip()} starts, from the message's start.
     */
    public static final int ORIGINAL_BOND_TYPE_CODE_SUBJEC_TO_STRIP_OFFSET = 802;

    /**
     * Where {@link #unstrippedBalance()} starts, from the message's start.
     */
    public static final int UNSTRIPPED_BALANCE_OFFSET = 814;

    /**
     * The decimal places of {@link #unstrippedBalance()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UNSTRIPPED_BALANCE_DECIMALS = 3;

    /**
     * Where {@link #inflationIndexedCategory()} starts, from the message's start.
     */
    public static final int INFLATION_INDEXED_CATEGORY_OFFSET = 836;

    /**
     * Where {@link #referenceIndexForIssueDate()} starts, from the message's start.
     */
    public static final int REFERENCE_INDEX_FOR_ISSUE_DATE_OFFSET = 837;

    /**
     * The decimal places of {@link #referenceIndexForIssueDate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_INDEX_FOR_ISSUE_DATE_DECIMALS = 5;

    /**
     * Where {@link #couponRateDecisionBaseRateTypeCode()} starts, from the message's start.
     */
    public static final int COUPON_RATE_DECISION_BASE_RATE_TYPE_CODE_OFFSET = 848;

    /**
     * Where {@link #bondOddLotDaysBaseInterestTypeCode()} starts, from the message's start.
     */
    public static final int BOND_ODD_LOT_DAYS_BASE_INTEREST_TYPE_CODE_OFFSET = 850;

    /**
     * Where {@link #baseInterestRateOnBankHolidaysTypeCode()} starts, from the message's start.
     */
    public static final int BASE_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET = 851;

    /**
     * Where {@link #accruedInterestRateOnBankHolidaysTypeCode()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET = 852;

    /**
     * The decimal places of {@link #accruedInterestRateOnBankHolidaysTypeCode()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_DECIMALS = 5;

    /**
     * Where {@link #principalPaymentMethodsOnBankHolidaysTypeCode()} starts, from the message's start.
     */
    public static final int PRINCIPAL_PAYMENT_METHODS_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET = 866;

    /**
     * Where {@link #principalBaseRateOnBankHolidaysTypeCode()} starts, from the message's start.
     */
    public static final int PRINCIPAL_BASE_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET = 867;

    /**
     * Where {@link #principalAccruedInterestRateOnBankHolidaysTypeCode()} starts, from the message's start.
     */
    public static final int PRINCIPAL_ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET = 868;

    /**
     * The decimal places of {@link #principalAccruedInterestRateOnBankHolidaysTypeCode()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PRINCIPAL_ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_DECIMALS = 5;

    /**
     * Where {@link #stopOutRate()} starts, from the message's start.
     */
    public static final int STOP_OUT_RATE_OFFSET = 882;

    /**
     * The decimal places of {@link #stopOutRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int STOP_OUT_RATE_DECIMALS = 5;

    /**
     * Where {@link #crowdfunding()} starts, from the message's start.
     */
    public static final int CROWDFUNDING_OFFSET = 896;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 897;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameInEnView = new TextView(40, (byte) ' ', false, true);

    private final TextView issuerCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView bondCategoryCodeView = new TextView(6, (byte) ' ', false, true);

    private final TextView bondTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView specialBondIssueCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView couponPaymentTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView bondIssuanceTypeCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView securitizationTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView bondLeadManagerCompanyCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView paymentGuarantorCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView trusteeCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView registerInstituteCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView paymentAgentCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView abbreviatedIssueCodeView = new TextView(9, (byte) ' ', false, true);

    private final TextView bondDelistingReasonCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView equityLinkedBondRightsTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView issueNameShortView = new TextView(60, (byte) ' ', false, true);

    private final TextView institutionCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView issueCodeOfPostExerciseView = new TextView(12, (byte) ' ', false, true);

    private final TextView interestRateDecisionOtherBaseRateNameView = new TextView(20, (byte) ' ', false, true);

    private final TextView originalBondTypeCodeSubjecToStripView = new TextView(12, (byte) ' ', false, true);

    private final TextView couponRateDecisionBaseRateTypeCodeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondsIsinIssueInformationMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Transmission Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long transmissionDate() {
        return Codec.getClock(buffer, offset + TRANSMISSION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Transmission Time
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long transmissionTimeLong() {
        return Codec.getClock(buffer, offset + TRANSMISSION_TIME_LONG_OFFSET, 9, "hhiissfff");
    }

    /**
     * Record Process Category D:delete I:Insert O:old U:update
     *
     * @return the value, or null when the protocol declares none for {@link #recordProcessCategoryRaw()}
     */
    public RecordProcessCategory recordProcessCategory() {
        return RecordProcessCategory.get(recordProcessCategoryRaw());
    }

    /**
     * Record Process Category D:delete I:Insert O:old U:update
     *
     * @return the value as it was sent
     */
    public char recordProcessCategoryRaw() {
        return (char) (buffer.getByte(offset + RECORD_PROCESS_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Abbreviated issue Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueName() {
        return abbreviatedIssueNameView.wrap(buffer, offset + ABBREVIATED_ISSUE_NAME_OFFSET);
    }

    /**
     * Abbreviated issue Name in EN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueNameInEn() {
        return abbreviatedIssueNameInEnView.wrap(buffer, offset + ABBREVIATED_ISSUE_NAME_IN_EN_OFFSET);
    }

    /**
     * Issuer Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuerCode() {
        return issuerCodeView.wrap(buffer, offset + ISSUER_CODE_OFFSET);
    }

    /**
     * Issuer Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuerCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ISSUER_CODE_OFFSET);
    }

    /**
     * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed
     *
     * @return the value, or null when the protocol declares none for {@link #bondListingTypeCodeRaw()}
     */
    public BondListingTypeCode bondListingTypeCode() {
        return BondListingTypeCode.get(bondListingTypeCodeRaw());
    }

    /**
     * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed
     *
     * @return the value as it was sent
     */
    public char bondListingTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BOND_LISTING_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Category code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondCategoryCode() {
        return bondCategoryCodeView.wrap(buffer, offset + BOND_CATEGORY_CODE_OFFSET);
    }

    /**
     * Category code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondCategoryCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + BOND_CATEGORY_CODE_OFFSET);
    }

    /**
     * Bond_Type Code AB: Special Bonds CO: Corporate Bonds FO: Foreign Bonds GB: Governmental Bonds MB: Municipal Bonds
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondTypeCode() {
        return bondTypeCodeView.wrap(buffer, offset + BOND_TYPE_CODE_OFFSET);
    }

    /**
     * Bond_Type Code AB: Special Bonds CO: Corporate Bonds FO: Foreign Bonds GB: Governmental Bonds MB: Municipal Bonds
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + BOND_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Special Bond_Issue Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView specialBondIssueCode() {
        return specialBondIssueCodeView.wrap(buffer, offset + SPECIAL_BOND_ISSUE_CODE_OFFSET);
    }

    /**
     * Special Bond_Issue Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long specialBondIssueCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SPECIAL_BOND_ISSUE_CODE_OFFSET);
    }

    /**
     * MB_Type Code 1:Offering Regional Bond 2:Regional Development Bond 3:City Railroad Bond 4:Other MB 5:Others
     *
     * @return the value, or null when the protocol declares none for {@link #mbTypeCodeRaw()}
     */
    public MbTypeCode mbTypeCode() {
        return MbTypeCode.get(mbTypeCodeRaw());
    }

    /**
     * MB_Type Code 1:Offering Regional Bond 2:Regional Development Bond 3:City Railroad Bond 4:Other MB 5:Others
     *
     * @return the value as it was sent
     */
    public char mbTypeCodeRaw() {
        return (char) (buffer.getByte(offset + MB_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond
     *
     * @return the value, or null when the protocol declares none for {@link #bondGuaranteedTypeCodeRaw()}
     */
    public BondGuaranteedTypeCode bondGuaranteedTypeCode() {
        return BondGuaranteedTypeCode.get(bondGuaranteedTypeCodeRaw());
    }

    /**
     * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond
     *
     * @return the value as it was sent
     */
    public char bondGuaranteedTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BOND_GUARANTEED_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Guaranteed Rate for Payment
     *
     * @return the raw integer, the value times ten to the power of GUARANTEED_RATE_FOR_PAYMENT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long guaranteedRateForPayment() {
        return Codec.getTextDecimal(buffer, offset + GUARANTEED_RATE_FOR_PAYMENT_OFFSET, 13, 6, true);
    }

    /**
     * Other Types of Bond 1:Regular Bond 2:Equity Related Bond 3:ELS/ELB 4:DLS/DLB 5:Electronic Short-term (For the code 3 and 4; in Bond market, only ELB and DLB can be listed while ELS, DLS cannot.
     *
     * @return the value, or null when the protocol declares none for {@link #otherTypesOfBondRaw()}
     */
    public OtherTypesOfBond otherTypesOfBond() {
        return OtherTypesOfBond.get(otherTypesOfBondRaw());
    }

    /**
     * Other Types of Bond 1:Regular Bond 2:Equity Related Bond 3:ELS/ELB 4:DLS/DLB 5:Electronic Short-term (For the code 3 and 4; in Bond market, only ELB and DLB can be listed while ELS, DLS cannot.
     *
     * @return the value as it was sent
     */
    public char otherTypesOfBondRaw() {
        return (char) (buffer.getByte(offset + OTHER_TYPES_OF_BOND_OFFSET) & 0xFF);
    }

    /**
     * Option-embedded_Type Code 1:Call(Call) 2:Put(Put) 3:CallandPut(Call and Put)
     *
     * @return the value, or null when the protocol declares none for {@link #optionEmbeddedTypeCodeRaw()}
     */
    public OptionEmbeddedTypeCode optionEmbeddedTypeCode() {
        return OptionEmbeddedTypeCode.get(optionEmbeddedTypeCodeRaw());
    }

    /**
     * Option-embedded_Type Code 1:Call(Call) 2:Put(Put) 3:CallandPut(Call and Put)
     *
     * @return the value as it was sent
     */
    public char optionEmbeddedTypeCodeRaw() {
        return (char) (buffer.getByte(offset + OPTION_EMBEDDED_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Othe
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView couponPaymentTypeCode() {
        return couponPaymentTypeCodeView.wrap(buffer, offset + COUPON_PAYMENT_TYPE_CODE_OFFSET);
    }

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Othe
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long couponPaymentTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + COUPON_PAYMENT_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * 1: Maturity, 2: Partially Redeemed, 3: Perpetual Bond
     *
     * @return the value, or null when the protocol declares none for {@link #riskBondRedemptionTypeCodeRaw()}
     */
    public RiskBondRedemptionTypeCode riskBondRedemptionTypeCode() {
        return RiskBondRedemptionTypeCode.get(riskBondRedemptionTypeCodeRaw());
    }

    /**
     * 1: Maturity, 2: Partially Redeemed, 3: Perpetual Bond
     *
     * @return the value as it was sent
     */
    public char riskBondRedemptionTypeCodeRaw() {
        return (char) (buffer.getByte(offset + RISK_BOND_REDEMPTION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * (Three of them can appear all at once) 100: Indirect Public Issue 010: Direct Public Issue 001: Private Issue 000: QIB Securities
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondIssuanceTypeCode() {
        return bondIssuanceTypeCodeView.wrap(buffer, offset + BOND_ISSUANCE_TYPE_CODE_OFFSET);
    }

    /**
     * (Three of them can appear all at once) 100: Indirect Public Issue 010: Direct Public Issue 001: Private Issue 000: QIB Securities
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondIssuanceTypeCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BOND_ISSUANCE_TYPE_CODE_OFFSET);
    }

    /**
     * Securitization_Type Code 11:ABS(Bond) 12:ABS(Beneficiary Certificate) 13:ABS(unstructured) 21:MBS(Bond) 22:MBS(Beneficiary Certificate) 31:SLBS(Bond) 32:SLBS(Beneficiary Certificate)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitizationTypeCode() {
        return securitizationTypeCodeView.wrap(buffer, offset + SECURITIZATION_TYPE_CODE_OFFSET);
    }

    /**
     * Securitization_Type Code 11:ABS(Bond) 12:ABS(Beneficiary Certificate) 13:ABS(unstructured) 21:MBS(Bond) 22:MBS(Beneficiary Certificate) 31:SLBS(Bond) 32:SLBS(Beneficiary Certificate)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitizationTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITIZATION_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Redemption Priority_Type Code 1:Senior(default) 2:Sub-Senior 3:Subordinated 4:Equity-like
     *
     * @return the value, or null when the protocol declares none for {@link #redemptionPriorityTypeCodeRaw()}
     */
    public RedemptionPriorityTypeCode redemptionPriorityTypeCode() {
        return RedemptionPriorityTypeCode.get(redemptionPriorityTypeCodeRaw());
    }

    /**
     * Redemption Priority_Type Code 1:Senior(default) 2:Sub-Senior 3:Subordinated 4:Equity-like
     *
     * @return the value as it was sent
     */
    public char redemptionPriorityTypeCodeRaw() {
        return (char) (buffer.getByte(offset + REDEMPTION_PRIORITY_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Listing Date of derivatives(CLASS) or issues
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long listingDate() {
        return Codec.getClock(buffer, offset + LISTING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Issue Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long issueDate() {
        return Codec.getClock(buffer, offset + ISSUE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Redemption Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long redemptionDate() {
        return Codec.getClock(buffer, offset + REDEMPTION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Sale Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long saleDate() {
        return Codec.getClock(buffer, offset + SALE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The 1st Coupon Payment Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long the1StCouponPaymentDate() {
        return Codec.getClock(buffer, offset + THE_1_ST_COUPON_PAYMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Issuance rate of Bond
     *
     * @return the raw integer, the value times ten to the power of BOND_ISSUANCE_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bondIssuanceRate() {
        return Codec.getTextDecimal(buffer, offset + BOND_ISSUANCE_RATE_OFFSET, 13, 6, true);
    }

    /**
     * A coupon rate=an amount of yearly interest/A bond's face value
     *
     * @return the raw integer, the value times ten to the power of COUPON_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long couponRate() {
        return Codec.getTextDecimal(buffer, offset + COUPON_RATE_OFFSET, 14, 5, true);
    }

    /**
     * 0: Irregular 0: Coupon Bond, Compound Interest Bond and others are not transmitted
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long monthlyCycleOfCouponPayment() {
        return Codec.getDigits(buffer, offset + MONTHLY_CYCLE_OF_COUPON_PAYMENT_OFFSET, 4);
    }

    /**
     * 1: Paid in advance 2: Paid afterwards
     *
     * @return the value, or null when the protocol declares none for {@link #couponPaymentTimingCodeRaw()}
     */
    public CouponPaymentTimingCode couponPaymentTimingCode() {
        return CouponPaymentTimingCode.get(couponPaymentTimingCodeRaw());
    }

    /**
     * 1: Paid in advance 2: Paid afterwards
     *
     * @return the value as it was sent
     */
    public char couponPaymentTimingCodeRaw() {
        return (char) (buffer.getByte(offset + COUPON_PAYMENT_TIMING_CODE_OFFSET) & 0xFF);
    }

    /**
     * 1: Issuing date 2: Redemption date
     *
     * @return the value, or null when the protocol declares none for {@link #interestPaymentRaw()}
     */
    public InterestPayment interestPayment() {
        return InterestPayment.get(interestPaymentRaw());
    }

    /**
     * 1: Issuing date 2: Redemption date
     *
     * @return the value as it was sent
     */
    public char interestPaymentRaw() {
        return (char) (buffer.getByte(offset + INTEREST_PAYMENT_OFFSET) & 0xFF);
    }

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date
     *
     * @return the value, or null when the protocol declares none for {@link #couponPaymentDateTypeCodeRaw()}
     */
    public CouponPaymentDateTypeCode couponPaymentDateTypeCode() {
        return CouponPaymentDateTypeCode.get(couponPaymentDateTypeCodeRaw());
    }

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date
     *
     * @return the value as it was sent
     */
    public char couponPaymentDateTypeCodeRaw() {
        return (char) (buffer.getByte(offset + COUPON_PAYMENT_DATE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * 0: No 1: Floor 2: Ceiling 3: Rounding up
     *
     * @return the value, or null when the protocol declares none for {@link #decimalPointOfCouponTypeCodeRaw()}
     */
    public DecimalPointOfCouponTypeCode decimalPointOfCouponTypeCode() {
        return DecimalPointOfCouponTypeCode.get(decimalPointOfCouponTypeCodeRaw());
    }

    /**
     * 0: No 1: Floor 2: Ceiling 3: Rounding up
     *
     * @return the value as it was sent
     */
    public char decimalPointOfCouponTypeCodeRaw() {
        return (char) (buffer.getByte(offset + DECIMAL_POINT_OF_COUPON_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Used if it is Coupon Bond, Compounding Interest Bond, or Amortized Bond (Coupon Bond:3-month paid afterwards, 3-month, Compounding Interest Bond:Actual coupon is paid on maturity date. In this case,
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfMonthsToPayInterest() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_MONTHS_TO_PAY_INTEREST_OFFSET, 4);
    }

    /**
     * 1: Pre-Issue Sae ,2: Issue Sale, 3: Post-Issue Sale
     *
     * @return the value, or null when the protocol declares none for {@link #bondSaleTypeCodeRaw()}
     */
    public BondSaleTypeCode bondSaleTypeCode() {
        return BondSaleTypeCode.get(bondSaleTypeCodeRaw());
    }

    /**
     * 1: Pre-Issue Sae ,2: Issue Sale, 3: Post-Issue Sale
     *
     * @return the value as it was sent
     */
    public char bondSaleTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BOND_SALE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types)
     *
     * @return the value, or null when the protocol declares none for {@link #preIssueSaleCouponPaymentTypeCodeRaw()}
     */
    public PreIssueSaleCouponPaymentTypeCode preIssueSaleCouponPaymentTypeCode() {
        return PreIssueSaleCouponPaymentTypeCode.get(preIssueSaleCouponPaymentTypeCodeRaw());
    }

    /**
     * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types)
     *
     * @return the value as it was sent
     */
    public char preIssueSaleCouponPaymentTypeCodeRaw() {
        return (char) (buffer.getByte(offset + PRE_ISSUE_SALE_COUPON_PAYMENT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Issuing Amount
     *
     * @return the raw integer, the value times ten to the power of ISSUING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long issuingAmount() {
        return Codec.getTextDecimal(buffer, offset + ISSUING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Listed Amount
     *
     * @return the raw integer, the value times ten to the power of LISTED_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long listedAmount() {
        return Codec.getTextDecimal(buffer, offset + LISTED_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Confirmation of Lump sum Payment
     *
     * @return the character
     */
    public char confirmationOfLumpSumPayment() {
        return (char) (buffer.getByte(offset + CONFIRMATION_OF_LUMP_SUM_PAYMENT_OFFSET) & 0xFF);
    }

    /**
     * Currency Codes 1: Korean Won(KRW) 2: US Dollar(USD) 3: Japanese Yen(JPY) 4: Euro(EUR) 5: Yuan Renminbi(CNY) 6: Pound Sterling(GBP) 7: Hong Kong Dollar(HKD) 8: Austrailian Dollar(AUD) 9: Singap
     *
     * @return the value, or null when the protocol declares none for {@link #currencyTypeCodeRaw()}
     */
    public CurrencyTypeCode currencyTypeCode() {
        return CurrencyTypeCode.get(currencyTypeCodeRaw());
    }

    /**
     * Currency Codes 1: Korean Won(KRW) 2: US Dollar(USD) 3: Japanese Yen(JPY) 4: Euro(EUR) 5: Yuan Renminbi(CNY) 6: Pound Sterling(GBP) 7: Hong Kong Dollar(HKD) 8: Austrailian Dollar(AUD) 9: Singap
     *
     * @return the value as it was sent
     */
    public char currencyTypeCodeRaw() {
        return (char) (buffer.getByte(offset + CURRENCY_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Redemption Ratio at Maturity
     *
     * @return the raw integer, the value times ten to the power of REDEMPTION_RATIO_AT_MATURITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long redemptionRatioAtMaturity() {
        return Codec.getTextDecimal(buffer, offset + REDEMPTION_RATIO_AT_MATURITY_OFFSET, 13, 6, true);
    }

    /**
     * Yield to Maturity
     *
     * @return the raw integer, the value times ten to the power of YIELD_TO_MATURITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long yieldToMaturity() {
        return Codec.getTextDecimal(buffer, offset + YIELD_TO_MATURITY_OFFSET, 13, 6, true);
    }

    /**
     * Guaranteed Yield_Effective Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long guaranteedYieldEffectiveDate() {
        return Codec.getClock(buffer, offset + GUARANTEED_YIELD_EFFECTIVE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Additional Yield
     *
     * @return the raw integer, the value times ten to the power of ADDITIONAL_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long additionalYield() {
        return Codec.getTextDecimal(buffer, offset + ADDITIONAL_YIELD_OFFSET, 13, 6, true);
    }

    /**
     * Additional Yield_Effective Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long additionalYieldEffectiveDate() {
        return Codec.getClock(buffer, offset + ADDITIONAL_YIELD_EFFECTIVE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Facility Fund
     *
     * @return the raw integer, the value times ten to the power of FACILITY_FUND_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long facilityFund() {
        return Codec.getTextDecimal(buffer, offset + FACILITY_FUND_OFFSET, 22, 3, true);
    }

    /**
     * Maintenance Fund
     *
     * @return the raw integer, the value times ten to the power of MAINTENANCE_FUND_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long maintenanceFund() {
        return Codec.getTextDecimal(buffer, offset + MAINTENANCE_FUND_OFFSET, 22, 3, true);
    }

    /**
     * Loan Fund
     *
     * @return the raw integer, the value times ten to the power of LOAN_FUND_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long loanFund() {
        return Codec.getTextDecimal(buffer, offset + LOAN_FUND_OFFSET, 22, 3, true);
    }

    /**
     * Other Funds
     *
     * @return the raw integer, the value times ten to the power of OTHER_FUNDS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long otherFunds() {
        return Codec.getTextDecimal(buffer, offset + OTHER_FUNDS_OFFSET, 22, 3, true);
    }

    /**
     * Inscription Type of Bond
     *
     * @return the character
     */
    public char inscriptionTypeOfBond() {
        return (char) (buffer.getByte(offset + INSCRIPTION_TYPE_OF_BOND_OFFSET) & 0xFF);
    }

    /**
     * Taxation
     *
     * @return the character
     */
    public char taxation() {
        return (char) (buffer.getByte(offset + TAXATION_OFFSET) & 0xFF);
    }

    /**
     * Bond Lead Manager Company Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondLeadManagerCompanyCode() {
        return bondLeadManagerCompanyCodeView.wrap(buffer, offset + BOND_LEAD_MANAGER_COMPANY_CODE_OFFSET);
    }

    /**
     * Bond Lead Manager Company Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondLeadManagerCompanyCodeRaw() {
        return (Codec.getIntBE(buffer, offset + BOND_LEAD_MANAGER_COMPANY_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * If it is ""Guaranteed"" in Guaranteed Category, Institution Code should exist. (for name verification purpose)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView paymentGuarantorCode() {
        return paymentGuarantorCodeView.wrap(buffer, offset + PAYMENT_GUARANTOR_CODE_OFFSET);
    }

    /**
     * If it is ""Guaranteed"" in Guaranteed Category, Institution Code should exist. (for name verification purpose)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long paymentGuarantorCodeRaw() {
        return (Codec.getIntBE(buffer, offset + PAYMENT_GUARANTOR_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trustee Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trusteeCode() {
        return trusteeCodeView.wrap(buffer, offset + TRUSTEE_CODE_OFFSET);
    }

    /**
     * Trustee Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long trusteeCodeRaw() {
        return (Codec.getIntBE(buffer, offset + TRUSTEE_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Register Institute Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView registerInstituteCode() {
        return registerInstituteCodeView.wrap(buffer, offset + REGISTER_INSTITUTE_CODE_OFFSET);
    }

    /**
     * Register Institute Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long registerInstituteCodeRaw() {
        return (Codec.getIntBE(buffer, offset + REGISTER_INSTITUTE_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Payment Agent Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView paymentAgentCode() {
        return paymentAgentCodeView.wrap(buffer, offset + PAYMENT_AGENT_CODE_OFFSET);
    }

    /**
     * Payment Agent Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long paymentAgentCodeRaw() {
        return (Codec.getIntBE(buffer, offset + PAYMENT_AGENT_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Abbreviated Issue Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueCode() {
        return abbreviatedIssueCodeView.wrap(buffer, offset + ABBREVIATED_ISSUE_CODE_OFFSET);
    }

    /**
     * 01: Matured 02: Repaid in full before maturity 03: Rights exercised etc.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondDelistingReasonCode() {
        return bondDelistingReasonCodeView.wrap(buffer, offset + BOND_DELISTING_REASON_CODE_OFFSET);
    }

    /**
     * 01: Matured 02: Repaid in full before maturity 03: Rights exercised etc.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondDelistingReasonCodeRaw() {
        return (Codec.getShortBE(buffer, offset + BOND_DELISTING_REASON_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Bond_Delisted Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long bondDelistedDate() {
        return Codec.getClock(buffer, offset + BOND_DELISTED_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 10: Convertible 11: Coverting debt to stock (Conditional) 21: Newly Issued Underwriting (Separable) 22: Newly Issued Underwriting (Non-separable) 31: Exchangeable (Separable) 32: Exchangeable(Non-s
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView equityLinkedBondRightsTypeCode() {
        return equityLinkedBondRightsTypeCodeView.wrap(buffer, offset + EQUITY_LINKED_BOND_RIGHTS_TYPE_CODE_OFFSET);
    }

    /**
     * 10: Convertible 11: Coverting debt to stock (Conditional) 21: Newly Issued Underwriting (Separable) 22: Newly Issued Underwriting (Non-separable) 31: Exchangeable (Separable) 32: Exchangeable(Non-s
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long equityLinkedBondRightsTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + EQUITY_LINKED_BOND_RIGHTS_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * ISSUE Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueNameShort() {
        return issueNameShortView.wrap(buffer, offset + ISSUE_NAME_SHORT_OFFSET);
    }

    /**
     * Equity-linked Bond Exercise Price
     *
     * @return the raw integer, the value times ten to the power of EQUITY_LINKED_BOND_EXERCISE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long equityLinkedBondExercisePrice() {
        return Codec.getTextDecimal(buffer, offset + EQUITY_LINKED_BOND_EXERCISE_PRICE_OFFSET, 11, 3, true);
    }

    /**
     * Exercise Ratio
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long exerciseRatio() {
        return Codec.getTextDecimal(buffer, offset + EXERCISE_RATIO_OFFSET, 7, 2, true);
    }

    /**
     * Date to Start Exercising
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long dateToStartExercising() {
        return Codec.getClock(buffer, offset + DATE_TO_START_EXERCISING_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Date to End Exercising
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long dateToEndExercising() {
        return Codec.getClock(buffer, offset + DATE_TO_END_EXERCISING_OFFSET, 8, "yyyyoodd");
    }

    /**
     * A code for an institution raising a claim
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView institutionCode() {
        return institutionCodeView.wrap(buffer, offset + INSTITUTION_CODE_OFFSET);
    }

    /**
     * A code for an institution raising a claim
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long institutionCodeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTITUTION_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year
     *
     * @return the value, or null when the protocol declares none for {@link #recordDateOfDividendPayoutRaw()}
     */
    public RecordDateOfDividendPayout recordDateOfDividendPayout() {
        return RecordDateOfDividendPayout.get(recordDateOfDividendPayoutRaw());
    }

    /**
     * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year
     *
     * @return the value as it was sent
     */
    public char recordDateOfDividendPayoutRaw() {
        return (char) (buffer.getByte(offset + RECORD_DATE_OF_DIVIDEND_PAYOUT_OFFSET) & 0xFF);
    }

    /**
     * Profit Participating_Accum. Status Y: Accumulated, N: Non Accumulated
     *
     * @return the character
     */
    public char profitParticipatingAccumStatus() {
        return (char) (buffer.getByte(offset + PROFIT_PARTICIPATING_ACCUM_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Issue Code of Post-exercise
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueCodeOfPostExercise() {
        return issueCodeOfPostExerciseView.wrap(buffer, offset + ISSUE_CODE_OF_POST_EXERCISE_OFFSET);
    }

    /**
     * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment
     *
     * @return the value, or null when the protocol declares none for {@link #amortizationTypeCodeRaw()}
     */
    public AmortizationTypeCode amortizationTypeCode() {
        return AmortizationTypeCode.get(amortizationTypeCodeRaw());
    }

    /**
     * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment
     *
     * @return the value as it was sent
     */
    public char amortizationTypeCodeRaw() {
        return (char) (buffer.getByte(offset + AMORTIZATION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Level Payment Amount
     *
     * @return the raw integer, the value times ten to the power of LEVEL_PAYMENT_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long levelPaymentAmount() {
        return Codec.getTextDecimal(buffer, offset + LEVEL_PAYMENT_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Number of Months for Grace
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfMonthsForGrace() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_MONTHS_FOR_GRACE_OFFSET, 4);
    }

    /**
     * 1: Simple Interest 2: Compounding Interest 3: Coupon Bond
     *
     * @return the value, or null when the protocol declares none for {@link #interestTypeCodeDuringAmortizationRaw()}
     */
    public InterestTypeCodeDuringAmortization interestTypeCodeDuringAmortization() {
        return InterestTypeCodeDuringAmortization.get(interestTypeCodeDuringAmortizationRaw());
    }

    /**
     * 1: Simple Interest 2: Compounding Interest 3: Coupon Bond
     *
     * @return the value as it was sent
     */
    public char interestTypeCodeDuringAmortizationRaw() {
        return (char) (buffer.getByte(offset + INTEREST_TYPE_CODE_DURING_AMORTIZATION_OFFSET) & 0xFF);
    }

    /**
     * Number of Amortization
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfAmortization() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_AMORTIZATION_OFFSET, 5);
    }

    /**
     * Interest Rate Decision_Other Base Rate Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView interestRateDecisionOtherBaseRateName() {
        return interestRateDecisionOtherBaseRateNameView.wrap(buffer, offset + INTEREST_RATE_DECISION_OTHER_BASE_RATE_NAME_OFFSET);
    }

    /**
     * Spread
     *
     * @return the raw integer, the value times ten to the power of SPREAD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long spread() {
        return Codec.getTextDecimal(buffer, offset + SPREAD_OFFSET, 10, 5, true);
    }

    /**
     * 1: Morning 2: Afternoon
     *
     * @return the value, or null when the protocol declares none for {@link #timingOfInterestRateDecisionTypeCodeRaw()}
     */
    public TimingOfInterestRateDecisionTypeCode timingOfInterestRateDecisionTypeCode() {
        return TimingOfInterestRateDecisionTypeCode.get(timingOfInterestRateDecisionTypeCodeRaw());
    }

    /**
     * 1: Morning 2: Afternoon
     *
     * @return the value as it was sent
     */
    public char timingOfInterestRateDecisionTypeCodeRaw() {
        return (char) (buffer.getByte(offset + TIMING_OF_INTEREST_RATE_DECISION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Upper Limit_Coupon Rate
     *
     * @return the raw integer, the value times ten to the power of UPPER_LIMIT_COUPON_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long upperLimitCouponRate() {
        return Codec.getTextDecimal(buffer, offset + UPPER_LIMIT_COUPON_RATE_OFFSET, 14, 5, true);
    }

    /**
     * Lower Limit_Coupon Rate
     *
     * @return the raw integer, the value times ten to the power of LOWER_LIMIT_COUPON_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long lowerLimitCouponRate() {
        return Codec.getTextDecimal(buffer, offset + LOWER_LIMIT_COUPON_RATE_OFFSET, 14, 5, true);
    }

    /**
     * The Date to Decide Interest Rate
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long theDateToDecideInterestRate() {
        return Codec.getClock(buffer, offset + THE_DATE_TO_DECIDE_INTEREST_RATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 1st Call Exercise_Start Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long firstCallExerciseStartDate() {
        return Codec.getClock(buffer, offset + FIRST_CALL_EXERCISE_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 1st Call Exercise_End Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long firstCallExerciseEndDate() {
        return Codec.getClock(buffer, offset + FIRST_CALL_EXERCISE_END_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 2nd Call Exercise_Start Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long secondCallExerciseStartDate() {
        return Codec.getClock(buffer, offset + SECOND_CALL_EXERCISE_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 2nd Call Exercise_End Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long secondCallExerciseEndDate() {
        return Codec.getClock(buffer, offset + SECOND_CALL_EXERCISE_END_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 1st Put Exercise_Start Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long firstPutExerciseStartDate() {
        return Codec.getClock(buffer, offset + FIRST_PUT_EXERCISE_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 1st Put Exercise_End Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long firstPutExerciseEndDate() {
        return Codec.getClock(buffer, offset + FIRST_PUT_EXERCISE_END_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 2nd Put Exercise_Start Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long secondPutExerciseStartDate() {
        return Codec.getClock(buffer, offset + SECOND_PUT_EXERCISE_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 2nd Put Exercise_End Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long secondPutExerciseEndDate() {
        return Codec.getClock(buffer, offset + SECOND_PUT_EXERCISE_END_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * 1: Previous Business Day (No accrued interest when coupon paid on the next business day) 2: Previous Business Day (Accrued interest applied when coupon paid on the next business day) 3: Next Busines
     *
     * @return the value, or null when the protocol declares none for {@link #couponPaymentDecisionCodeForBankHolidaysRaw()}
     */
    public CouponPaymentDecisionCodeForBankHolidays couponPaymentDecisionCodeForBankHolidays() {
        return CouponPaymentDecisionCodeForBankHolidays.get(couponPaymentDecisionCodeForBankHolidaysRaw());
    }

    /**
     * 1: Previous Business Day (No accrued interest when coupon paid on the next business day) 2: Previous Business Day (Accrued interest applied when coupon paid on the next business day) 3: Next Busines
     *
     * @return the value as it was sent
     */
    public char couponPaymentDecisionCodeForBankHolidaysRaw() {
        return (char) (buffer.getByte(offset + COUPON_PAYMENT_DECISION_CODE_FOR_BANK_HOLIDAYS_OFFSET) & 0xFF);
    }

    /**
     * Hybrid Bond
     *
     * @return the character
     */
    public char hybridBond() {
        return (char) (buffer.getByte(offset + HYBRID_BOND_OFFSET) & 0xFF);
    }

    /**
     * 0: Not applicable 1: Conversion 2: Write-off
     *
     * @return the value, or null when the protocol declares none for {@link #coCosTypeCodeRaw()}
     */
    public CoCosTypeCode coCosTypeCode() {
        return CoCosTypeCode.get(coCosTypeCodeRaw());
    }

    /**
     * 0: Not applicable 1: Conversion 2: Write-off
     *
     * @return the value as it was sent
     */
    public char coCosTypeCodeRaw() {
        return (char) (buffer.getByte(offset + CO_COS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Coupon Rate Confirmation
     *
     * @return the character
     */
    public char couponRateConfirmation() {
        return (char) (buffer.getByte(offset + COUPON_RATE_CONFIRMATION_OFFSET) & 0xFF);
    }

    /**
     * Principal Guranteed Rate
     *
     * @return the raw integer, the value times ten to the power of PRINCIPAL_GURANTEED_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long principalGuranteedRate() {
        return Codec.getTextDecimal(buffer, offset + PRINCIPAL_GURANTEED_RATE_OFFSET, 13, 6, true);
    }

    /**
     * Participating Rate
     *
     * @return the raw integer, the value times ten to the power of PARTICIPATING_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long participatingRate() {
        return Codec.getTextDecimal(buffer, offset + PARTICIPATING_RATE_OFFSET, 11, 6, true);
    }

    /**
     * Maximum Yield
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long maximumYield() {
        return Codec.getTextDecimal(buffer, offset + MAXIMUM_YIELD_OFFSET, 11, 6, true);
    }

    /**
     * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest
     *
     * @return the value, or null when the protocol declares none for {@link #stripBondTypeCodeRaw()}
     */
    public StripBondTypeCode stripBondTypeCode() {
        return StripBondTypeCode.get(stripBondTypeCodeRaw());
    }

    /**
     * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest
     *
     * @return the value as it was sent
     */
    public char stripBondTypeCodeRaw() {
        return (char) (buffer.getByte(offset + STRIP_BOND_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Original Bond Type Code (Subjec to strip)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalBondTypeCodeSubjecToStrip() {
        return originalBondTypeCodeSubjecToStripView.wrap(buffer, offset + ORIGINAL_BOND_TYPE_CODE_SUBJEC_TO_STRIP_OFFSET);
    }

    /**
     * Unstripped Balance
     *
     * @return the raw integer, the value times ten to the power of UNSTRIPPED_BALANCE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long unstrippedBalance() {
        return Codec.getTextDecimal(buffer, offset + UNSTRIPPED_BALANCE_OFFSET, 22, 3, true);
    }

    /**
     * Inflation Indexed Category
     *
     * @return the character
     */
    public char inflationIndexedCategory() {
        return (char) (buffer.getByte(offset + INFLATION_INDEXED_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Reference Index For Issue Date
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_INDEX_FOR_ISSUE_DATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long referenceIndexForIssueDate() {
        return Codec.getTextDecimal(buffer, offset + REFERENCE_INDEX_FOR_ISSUE_DATE_OFFSET, 11, 5, true);
    }

    /**
     * 01: Final Quotes - KTB(3-Month) 02: Final Quotes - KTB(6-Month) 03: Final Quotes - KTB(1-Year) 04: Final Quotes - KTB(3-Year) 05: Final Quotes - KTB(5-Year) 06: Final Quotes - KTB(10-Year) 07: Final Q
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView couponRateDecisionBaseRateTypeCode() {
        return couponRateDecisionBaseRateTypeCodeView.wrap(buffer, offset + COUPON_RATE_DECISION_BASE_RATE_TYPE_CODE_OFFSET);
    }

    /**
     * 01: Final Quotes - KTB(3-Month) 02: Final Quotes - KTB(6-Month) 03: Final Quotes - KTB(1-Year) 04: Final Quotes - KTB(3-Year) 05: Final Quotes - KTB(5-Year) 06: Final Quotes - KTB(10-Year) 07: Final Q
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long couponRateDecisionBaseRateTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + COUPON_RATE_DECISION_BASE_RATE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * 1: 360 Days, 2: 365 Days, 3: 366 Days
     *
     * @return the value, or null when the protocol declares none for {@link #bondOddLotDaysBaseInterestTypeCodeRaw()}
     */
    public BondOddLotDaysBaseInterestTypeCode bondOddLotDaysBaseInterestTypeCode() {
        return BondOddLotDaysBaseInterestTypeCode.get(bondOddLotDaysBaseInterestTypeCodeRaw());
    }

    /**
     * 1: 360 Days, 2: 365 Days, 3: 366 Days
     *
     * @return the value as it was sent
     */
    public char bondOddLotDaysBaseInterestTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BOND_ODD_LOT_DAYS_BASE_INTEREST_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * 1: Coupon Rate 2: Market Rate
     *
     * @return the value, or null when the protocol declares none for {@link #baseInterestRateOnBankHolidaysTypeCodeRaw()}
     */
    public BaseInterestRateOnBankHolidaysTypeCode baseInterestRateOnBankHolidaysTypeCode() {
        return BaseInterestRateOnBankHolidaysTypeCode.get(baseInterestRateOnBankHolidaysTypeCodeRaw());
    }

    /**
     * 1: Coupon Rate 2: Market Rate
     *
     * @return the value as it was sent
     */
    public char baseInterestRateOnBankHolidaysTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BASE_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Accrued Interest Rate on Bank Holidays_Type Code
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accruedInterestRateOnBankHolidaysTypeCode() {
        return Codec.getTextDecimal(buffer, offset + ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET, 14, 5, true);
    }

    /**
     * 1: Prior to Business Day (No accrued interest) 2: Prior to Business Day (Accrued interest is added) 3: Post Business Day (No accrued interest) 4: Post Business Day (Accrued interest is added)
     *
     * @return the value, or null when the protocol declares none for {@link #principalPaymentMethodsOnBankHolidaysTypeCodeRaw()}
     */
    public PrincipalPaymentMethodsOnBankHolidaysTypeCode principalPaymentMethodsOnBankHolidaysTypeCode() {
        return PrincipalPaymentMethodsOnBankHolidaysTypeCode.get(principalPaymentMethodsOnBankHolidaysTypeCodeRaw());
    }

    /**
     * 1: Prior to Business Day (No accrued interest) 2: Prior to Business Day (Accrued interest is added) 3: Post Business Day (No accrued interest) 4: Post Business Day (Accrued interest is added)
     *
     * @return the value as it was sent
     */
    public char principalPaymentMethodsOnBankHolidaysTypeCodeRaw() {
        return (char) (buffer.getByte(offset + PRINCIPAL_PAYMENT_METHODS_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * 1: Coupon Rate 2: Market Rate
     *
     * @return the value, or null when the protocol declares none for {@link #principalBaseRateOnBankHolidaysTypeCodeRaw()}
     */
    public PrincipalBaseRateOnBankHolidaysTypeCode principalBaseRateOnBankHolidaysTypeCode() {
        return PrincipalBaseRateOnBankHolidaysTypeCode.get(principalBaseRateOnBankHolidaysTypeCodeRaw());
    }

    /**
     * 1: Coupon Rate 2: Market Rate
     *
     * @return the value as it was sent
     */
    public char principalBaseRateOnBankHolidaysTypeCodeRaw() {
        return (char) (buffer.getByte(offset + PRINCIPAL_BASE_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Principal Accrued Interest Rate on Bank Holidays_Type Code
     *
     * @return the raw integer, the value times ten to the power of PRINCIPAL_ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long principalAccruedInterestRateOnBankHolidaysTypeCode() {
        return Codec.getTextDecimal(buffer, offset + PRINCIPAL_ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET, 14, 5, true);
    }

    /**
     * Stop-out Rate
     *
     * @return the raw integer, the value times ten to the power of STOP_OUT_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long stopOutRate() {
        return Codec.getTextDecimal(buffer, offset + STOP_OUT_RATE_OFFSET, 14, 5, true);
    }

    /**
     * Crowdfunding
     *
     * @return the character
     */
    public char crowdfunding() {
        return (char) (buffer.getByte(offset + CROWDFUNDING_OFFSET) & 0xFF);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", transmissionDate=");
        Codec.appendText(builder, buffer, offset + TRANSMISSION_DATE_OFFSET, 8);
        builder.append(", transmissionTimeLong=");
        Codec.appendText(builder, buffer, offset + TRANSMISSION_TIME_LONG_OFFSET, 9);
        RecordProcessCategory recordProcessCategory = recordProcessCategory();
        if (recordProcessCategory == null) {
            builder.append(", recordProcessCategory=").append(recordProcessCategoryRaw());
        }
        else {
            builder.append(", recordProcessCategory=").append(recordProcessCategory.name());
        }
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        builder.append(", abbreviatedIssueNameInEn=").append(abbreviatedIssueNameInEn());
        builder.append(", issuerCode=").append(issuerCode());
        BondListingTypeCode bondListingTypeCode = bondListingTypeCode();
        if (bondListingTypeCode == null) {
            builder.append(", bondListingTypeCode=").append(bondListingTypeCodeRaw());
        }
        else {
            builder.append(", bondListingTypeCode=").append(bondListingTypeCode.name());
        }
        builder.append(", bondCategoryCode=").append(bondCategoryCode());
        builder.append(", bondTypeCode=").append(bondTypeCode());
        builder.append(", specialBondIssueCode=").append(specialBondIssueCode());
        MbTypeCode mbTypeCode = mbTypeCode();
        if (mbTypeCode == null) {
            builder.append(", mbTypeCode=").append(mbTypeCodeRaw());
        }
        else {
            builder.append(", mbTypeCode=").append(mbTypeCode.name());
        }
        BondGuaranteedTypeCode bondGuaranteedTypeCode = bondGuaranteedTypeCode();
        if (bondGuaranteedTypeCode == null) {
            builder.append(", bondGuaranteedTypeCode=").append(bondGuaranteedTypeCodeRaw());
        }
        else {
            builder.append(", bondGuaranteedTypeCode=").append(bondGuaranteedTypeCode.name());
        }
        builder.append(", guaranteedRateForPayment=");
        Codec.appendText(builder, buffer, offset + GUARANTEED_RATE_FOR_PAYMENT_OFFSET, 13);
        OtherTypesOfBond otherTypesOfBond = otherTypesOfBond();
        if (otherTypesOfBond == null) {
            builder.append(", otherTypesOfBond=").append(otherTypesOfBondRaw());
        }
        else {
            builder.append(", otherTypesOfBond=").append(otherTypesOfBond.name());
        }
        OptionEmbeddedTypeCode optionEmbeddedTypeCode = optionEmbeddedTypeCode();
        if (optionEmbeddedTypeCode == null) {
            builder.append(", optionEmbeddedTypeCode=").append(optionEmbeddedTypeCodeRaw());
        }
        else {
            builder.append(", optionEmbeddedTypeCode=").append(optionEmbeddedTypeCode.name());
        }
        builder.append(", couponPaymentTypeCode=").append(couponPaymentTypeCode());
        RiskBondRedemptionTypeCode riskBondRedemptionTypeCode = riskBondRedemptionTypeCode();
        if (riskBondRedemptionTypeCode == null) {
            builder.append(", riskBondRedemptionTypeCode=").append(riskBondRedemptionTypeCodeRaw());
        }
        else {
            builder.append(", riskBondRedemptionTypeCode=").append(riskBondRedemptionTypeCode.name());
        }
        builder.append(", bondIssuanceTypeCode=").append(bondIssuanceTypeCode());
        builder.append(", securitizationTypeCode=").append(securitizationTypeCode());
        RedemptionPriorityTypeCode redemptionPriorityTypeCode = redemptionPriorityTypeCode();
        if (redemptionPriorityTypeCode == null) {
            builder.append(", redemptionPriorityTypeCode=").append(redemptionPriorityTypeCodeRaw());
        }
        else {
            builder.append(", redemptionPriorityTypeCode=").append(redemptionPriorityTypeCode.name());
        }
        builder.append(", listingDate=");
        Codec.appendText(builder, buffer, offset + LISTING_DATE_OFFSET, 8);
        builder.append(", issueDate=");
        Codec.appendText(builder, buffer, offset + ISSUE_DATE_OFFSET, 8);
        builder.append(", redemptionDate=");
        Codec.appendText(builder, buffer, offset + REDEMPTION_DATE_OFFSET, 8);
        builder.append(", saleDate=");
        Codec.appendText(builder, buffer, offset + SALE_DATE_OFFSET, 8);
        builder.append(", the1StCouponPaymentDate=");
        Codec.appendText(builder, buffer, offset + THE_1_ST_COUPON_PAYMENT_DATE_OFFSET, 8);
        builder.append(", bondIssuanceRate=");
        Codec.appendText(builder, buffer, offset + BOND_ISSUANCE_RATE_OFFSET, 13);
        builder.append(", couponRate=");
        Codec.appendText(builder, buffer, offset + COUPON_RATE_OFFSET, 14);
        builder.append(", monthlyCycleOfCouponPayment=");
        Codec.appendText(builder, buffer, offset + MONTHLY_CYCLE_OF_COUPON_PAYMENT_OFFSET, 4);
        CouponPaymentTimingCode couponPaymentTimingCode = couponPaymentTimingCode();
        if (couponPaymentTimingCode == null) {
            builder.append(", couponPaymentTimingCode=").append(couponPaymentTimingCodeRaw());
        }
        else {
            builder.append(", couponPaymentTimingCode=").append(couponPaymentTimingCode.name());
        }
        InterestPayment interestPayment = interestPayment();
        if (interestPayment == null) {
            builder.append(", interestPayment=").append(interestPaymentRaw());
        }
        else {
            builder.append(", interestPayment=").append(interestPayment.name());
        }
        CouponPaymentDateTypeCode couponPaymentDateTypeCode = couponPaymentDateTypeCode();
        if (couponPaymentDateTypeCode == null) {
            builder.append(", couponPaymentDateTypeCode=").append(couponPaymentDateTypeCodeRaw());
        }
        else {
            builder.append(", couponPaymentDateTypeCode=").append(couponPaymentDateTypeCode.name());
        }
        DecimalPointOfCouponTypeCode decimalPointOfCouponTypeCode = decimalPointOfCouponTypeCode();
        if (decimalPointOfCouponTypeCode == null) {
            builder.append(", decimalPointOfCouponTypeCode=").append(decimalPointOfCouponTypeCodeRaw());
        }
        else {
            builder.append(", decimalPointOfCouponTypeCode=").append(decimalPointOfCouponTypeCode.name());
        }
        builder.append(", numberOfMonthsToPayInterest=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_MONTHS_TO_PAY_INTEREST_OFFSET, 4);
        BondSaleTypeCode bondSaleTypeCode = bondSaleTypeCode();
        if (bondSaleTypeCode == null) {
            builder.append(", bondSaleTypeCode=").append(bondSaleTypeCodeRaw());
        }
        else {
            builder.append(", bondSaleTypeCode=").append(bondSaleTypeCode.name());
        }
        PreIssueSaleCouponPaymentTypeCode preIssueSaleCouponPaymentTypeCode = preIssueSaleCouponPaymentTypeCode();
        if (preIssueSaleCouponPaymentTypeCode == null) {
            builder.append(", preIssueSaleCouponPaymentTypeCode=").append(preIssueSaleCouponPaymentTypeCodeRaw());
        }
        else {
            builder.append(", preIssueSaleCouponPaymentTypeCode=").append(preIssueSaleCouponPaymentTypeCode.name());
        }
        builder.append(", issuingAmount=");
        Codec.appendText(builder, buffer, offset + ISSUING_AMOUNT_OFFSET, 22);
        builder.append(", listedAmount=");
        Codec.appendText(builder, buffer, offset + LISTED_AMOUNT_OFFSET, 22);
        builder.append(", confirmationOfLumpSumPayment=").append(confirmationOfLumpSumPayment());
        CurrencyTypeCode currencyTypeCode = currencyTypeCode();
        if (currencyTypeCode == null) {
            builder.append(", currencyTypeCode=").append(currencyTypeCodeRaw());
        }
        else {
            builder.append(", currencyTypeCode=").append(currencyTypeCode.name());
        }
        builder.append(", redemptionRatioAtMaturity=");
        Codec.appendText(builder, buffer, offset + REDEMPTION_RATIO_AT_MATURITY_OFFSET, 13);
        builder.append(", yieldToMaturity=");
        Codec.appendText(builder, buffer, offset + YIELD_TO_MATURITY_OFFSET, 13);
        builder.append(", guaranteedYieldEffectiveDate=");
        Codec.appendText(builder, buffer, offset + GUARANTEED_YIELD_EFFECTIVE_DATE_OFFSET, 8);
        builder.append(", additionalYield=");
        Codec.appendText(builder, buffer, offset + ADDITIONAL_YIELD_OFFSET, 13);
        builder.append(", additionalYieldEffectiveDate=");
        Codec.appendText(builder, buffer, offset + ADDITIONAL_YIELD_EFFECTIVE_DATE_OFFSET, 8);
        builder.append(", facilityFund=");
        Codec.appendText(builder, buffer, offset + FACILITY_FUND_OFFSET, 22);
        builder.append(", maintenanceFund=");
        Codec.appendText(builder, buffer, offset + MAINTENANCE_FUND_OFFSET, 22);
        builder.append(", loanFund=");
        Codec.appendText(builder, buffer, offset + LOAN_FUND_OFFSET, 22);
        builder.append(", otherFunds=");
        Codec.appendText(builder, buffer, offset + OTHER_FUNDS_OFFSET, 22);
        builder.append(", inscriptionTypeOfBond=").append(inscriptionTypeOfBond());
        builder.append(", taxation=").append(taxation());
        builder.append(", bondLeadManagerCompanyCode=").append(bondLeadManagerCompanyCode());
        builder.append(", paymentGuarantorCode=").append(paymentGuarantorCode());
        builder.append(", trusteeCode=").append(trusteeCode());
        builder.append(", registerInstituteCode=").append(registerInstituteCode());
        builder.append(", paymentAgentCode=").append(paymentAgentCode());
        builder.append(", abbreviatedIssueCode=").append(abbreviatedIssueCode());
        builder.append(", bondDelistingReasonCode=").append(bondDelistingReasonCode());
        builder.append(", bondDelistedDate=");
        Codec.appendText(builder, buffer, offset + BOND_DELISTED_DATE_OFFSET, 8);
        builder.append(", equityLinkedBondRightsTypeCode=").append(equityLinkedBondRightsTypeCode());
        builder.append(", isin=").append(isin());
        builder.append(", issueNameShort=").append(issueNameShort());
        builder.append(", equityLinkedBondExercisePrice=");
        Codec.appendText(builder, buffer, offset + EQUITY_LINKED_BOND_EXERCISE_PRICE_OFFSET, 11);
        builder.append(", exerciseRatio=");
        Codec.appendText(builder, buffer, offset + EXERCISE_RATIO_OFFSET, 7);
        builder.append(", dateToStartExercising=");
        Codec.appendText(builder, buffer, offset + DATE_TO_START_EXERCISING_OFFSET, 8);
        builder.append(", dateToEndExercising=");
        Codec.appendText(builder, buffer, offset + DATE_TO_END_EXERCISING_OFFSET, 8);
        builder.append(", institutionCode=").append(institutionCode());
        RecordDateOfDividendPayout recordDateOfDividendPayout = recordDateOfDividendPayout();
        if (recordDateOfDividendPayout == null) {
            builder.append(", recordDateOfDividendPayout=").append(recordDateOfDividendPayoutRaw());
        }
        else {
            builder.append(", recordDateOfDividendPayout=").append(recordDateOfDividendPayout.name());
        }
        builder.append(", profitParticipatingAccumStatus=").append(profitParticipatingAccumStatus());
        builder.append(", issueCodeOfPostExercise=").append(issueCodeOfPostExercise());
        AmortizationTypeCode amortizationTypeCode = amortizationTypeCode();
        if (amortizationTypeCode == null) {
            builder.append(", amortizationTypeCode=").append(amortizationTypeCodeRaw());
        }
        else {
            builder.append(", amortizationTypeCode=").append(amortizationTypeCode.name());
        }
        builder.append(", levelPaymentAmount=");
        Codec.appendText(builder, buffer, offset + LEVEL_PAYMENT_AMOUNT_OFFSET, 22);
        builder.append(", numberOfMonthsForGrace=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_MONTHS_FOR_GRACE_OFFSET, 4);
        InterestTypeCodeDuringAmortization interestTypeCodeDuringAmortization = interestTypeCodeDuringAmortization();
        if (interestTypeCodeDuringAmortization == null) {
            builder.append(", interestTypeCodeDuringAmortization=").append(interestTypeCodeDuringAmortizationRaw());
        }
        else {
            builder.append(", interestTypeCodeDuringAmortization=").append(interestTypeCodeDuringAmortization.name());
        }
        builder.append(", numberOfAmortization=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_AMORTIZATION_OFFSET, 5);
        builder.append(", interestRateDecisionOtherBaseRateName=").append(interestRateDecisionOtherBaseRateName());
        builder.append(", spread=");
        Codec.appendText(builder, buffer, offset + SPREAD_OFFSET, 10);
        TimingOfInterestRateDecisionTypeCode timingOfInterestRateDecisionTypeCode = timingOfInterestRateDecisionTypeCode();
        if (timingOfInterestRateDecisionTypeCode == null) {
            builder.append(", timingOfInterestRateDecisionTypeCode=").append(timingOfInterestRateDecisionTypeCodeRaw());
        }
        else {
            builder.append(", timingOfInterestRateDecisionTypeCode=").append(timingOfInterestRateDecisionTypeCode.name());
        }
        builder.append(", upperLimitCouponRate=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_COUPON_RATE_OFFSET, 14);
        builder.append(", lowerLimitCouponRate=");
        Codec.appendText(builder, buffer, offset + LOWER_LIMIT_COUPON_RATE_OFFSET, 14);
        builder.append(", theDateToDecideInterestRate=");
        Codec.appendText(builder, buffer, offset + THE_DATE_TO_DECIDE_INTEREST_RATE_OFFSET, 8);
        builder.append(", firstCallExerciseStartDate=");
        Codec.appendText(builder, buffer, offset + FIRST_CALL_EXERCISE_START_DATE_OFFSET, 8);
        builder.append(", firstCallExerciseEndDate=");
        Codec.appendText(builder, buffer, offset + FIRST_CALL_EXERCISE_END_DATE_OFFSET, 8);
        builder.append(", secondCallExerciseStartDate=");
        Codec.appendText(builder, buffer, offset + SECOND_CALL_EXERCISE_START_DATE_OFFSET, 8);
        builder.append(", secondCallExerciseEndDate=");
        Codec.appendText(builder, buffer, offset + SECOND_CALL_EXERCISE_END_DATE_OFFSET, 8);
        builder.append(", firstPutExerciseStartDate=");
        Codec.appendText(builder, buffer, offset + FIRST_PUT_EXERCISE_START_DATE_OFFSET, 8);
        builder.append(", firstPutExerciseEndDate=");
        Codec.appendText(builder, buffer, offset + FIRST_PUT_EXERCISE_END_DATE_OFFSET, 8);
        builder.append(", secondPutExerciseStartDate=");
        Codec.appendText(builder, buffer, offset + SECOND_PUT_EXERCISE_START_DATE_OFFSET, 8);
        builder.append(", secondPutExerciseEndDate=");
        Codec.appendText(builder, buffer, offset + SECOND_PUT_EXERCISE_END_DATE_OFFSET, 8);
        CouponPaymentDecisionCodeForBankHolidays couponPaymentDecisionCodeForBankHolidays = couponPaymentDecisionCodeForBankHolidays();
        if (couponPaymentDecisionCodeForBankHolidays == null) {
            builder.append(", couponPaymentDecisionCodeForBankHolidays=").append(couponPaymentDecisionCodeForBankHolidaysRaw());
        }
        else {
            builder.append(", couponPaymentDecisionCodeForBankHolidays=").append(couponPaymentDecisionCodeForBankHolidays.name());
        }
        builder.append(", hybridBond=").append(hybridBond());
        CoCosTypeCode coCosTypeCode = coCosTypeCode();
        if (coCosTypeCode == null) {
            builder.append(", coCosTypeCode=").append(coCosTypeCodeRaw());
        }
        else {
            builder.append(", coCosTypeCode=").append(coCosTypeCode.name());
        }
        builder.append(", couponRateConfirmation=").append(couponRateConfirmation());
        builder.append(", principalGuranteedRate=");
        Codec.appendText(builder, buffer, offset + PRINCIPAL_GURANTEED_RATE_OFFSET, 13);
        builder.append(", participatingRate=");
        Codec.appendText(builder, buffer, offset + PARTICIPATING_RATE_OFFSET, 11);
        builder.append(", maximumYield=");
        Codec.appendText(builder, buffer, offset + MAXIMUM_YIELD_OFFSET, 11);
        StripBondTypeCode stripBondTypeCode = stripBondTypeCode();
        if (stripBondTypeCode == null) {
            builder.append(", stripBondTypeCode=").append(stripBondTypeCodeRaw());
        }
        else {
            builder.append(", stripBondTypeCode=").append(stripBondTypeCode.name());
        }
        builder.append(", originalBondTypeCodeSubjecToStrip=").append(originalBondTypeCodeSubjecToStrip());
        builder.append(", unstrippedBalance=");
        Codec.appendText(builder, buffer, offset + UNSTRIPPED_BALANCE_OFFSET, 22);
        builder.append(", inflationIndexedCategory=").append(inflationIndexedCategory());
        builder.append(", referenceIndexForIssueDate=");
        Codec.appendText(builder, buffer, offset + REFERENCE_INDEX_FOR_ISSUE_DATE_OFFSET, 11);
        builder.append(", couponRateDecisionBaseRateTypeCode=").append(couponRateDecisionBaseRateTypeCode());
        BondOddLotDaysBaseInterestTypeCode bondOddLotDaysBaseInterestTypeCode = bondOddLotDaysBaseInterestTypeCode();
        if (bondOddLotDaysBaseInterestTypeCode == null) {
            builder.append(", bondOddLotDaysBaseInterestTypeCode=").append(bondOddLotDaysBaseInterestTypeCodeRaw());
        }
        else {
            builder.append(", bondOddLotDaysBaseInterestTypeCode=").append(bondOddLotDaysBaseInterestTypeCode.name());
        }
        BaseInterestRateOnBankHolidaysTypeCode baseInterestRateOnBankHolidaysTypeCode = baseInterestRateOnBankHolidaysTypeCode();
        if (baseInterestRateOnBankHolidaysTypeCode == null) {
            builder.append(", baseInterestRateOnBankHolidaysTypeCode=").append(baseInterestRateOnBankHolidaysTypeCodeRaw());
        }
        else {
            builder.append(", baseInterestRateOnBankHolidaysTypeCode=").append(baseInterestRateOnBankHolidaysTypeCode.name());
        }
        builder.append(", accruedInterestRateOnBankHolidaysTypeCode=");
        Codec.appendText(builder, buffer, offset + ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET, 14);
        PrincipalPaymentMethodsOnBankHolidaysTypeCode principalPaymentMethodsOnBankHolidaysTypeCode = principalPaymentMethodsOnBankHolidaysTypeCode();
        if (principalPaymentMethodsOnBankHolidaysTypeCode == null) {
            builder.append(", principalPaymentMethodsOnBankHolidaysTypeCode=").append(principalPaymentMethodsOnBankHolidaysTypeCodeRaw());
        }
        else {
            builder.append(", principalPaymentMethodsOnBankHolidaysTypeCode=").append(principalPaymentMethodsOnBankHolidaysTypeCode.name());
        }
        PrincipalBaseRateOnBankHolidaysTypeCode principalBaseRateOnBankHolidaysTypeCode = principalBaseRateOnBankHolidaysTypeCode();
        if (principalBaseRateOnBankHolidaysTypeCode == null) {
            builder.append(", principalBaseRateOnBankHolidaysTypeCode=").append(principalBaseRateOnBankHolidaysTypeCodeRaw());
        }
        else {
            builder.append(", principalBaseRateOnBankHolidaysTypeCode=").append(principalBaseRateOnBankHolidaysTypeCode.name());
        }
        builder.append(", principalAccruedInterestRateOnBankHolidaysTypeCode=");
        Codec.appendText(builder, buffer, offset + PRINCIPAL_ACCRUED_INTEREST_RATE_ON_BANK_HOLIDAYS_TYPE_CODE_OFFSET, 14);
        builder.append(", stopOutRate=");
        Codec.appendText(builder, buffer, offset + STOP_OUT_RATE_OFFSET, 14);
        builder.append(", crowdfunding=").append(crowdfunding());
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
