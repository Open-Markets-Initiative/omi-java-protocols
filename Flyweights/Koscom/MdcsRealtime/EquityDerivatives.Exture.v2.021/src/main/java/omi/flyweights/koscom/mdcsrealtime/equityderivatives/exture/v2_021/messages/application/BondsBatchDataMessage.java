package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.AmortizationTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.BondGuaranteedTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.BondListingTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.CouponPaymentDateTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.CouponPaymentTimingCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.DecimalPointOfCouponTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.InterestPayment;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.InvestmentCautionBondTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.LiquidationTrade;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.PerpetualBondMaturityStructureStatus;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.PreIssueSaleCouponPaymentTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.StripBondTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.TradingHalt;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the BondsBatchDataMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Bonds Batch Data. Per-issue reference data dumped at start-of-day for General Bonds, KTB, and Baby Bonds.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondsBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bonds Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 303;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #totalNumberOfInstrumentsOfTheContract()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET = 8;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 14;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 22;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 34;

    /**
     * Where {@link #retailBondTypeCode()} starts, from the message's start.
     */
    public static final int RETAIL_BOND_TYPE_CODE_OFFSET = 40;

    /**
     * Where {@link #abbreviatedIssueName()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_OFFSET = 42;

    /**
     * Where {@link #abbreviatedIssueNameInEn()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_IN_EN_OFFSET = 82;

    /**
     * Where {@link #marketOperationProductId()} starts, from the message's start.
     */
    public static final int MARKET_OPERATION_PRODUCT_ID_OFFSET = 122;

    /**
     * Where {@link #bondListingTypeCode()} starts, from the message's start.
     */
    public static final int BOND_LISTING_TYPE_CODE_OFFSET = 125;

    /**
     * Where {@link #bondCategoryCode()} starts, from the message's start.
     */
    public static final int BOND_CATEGORY_CODE_OFFSET = 126;

    /**
     * Where {@link #bondGuaranteedTypeCode()} starts, from the message's start.
     */
    public static final int BOND_GUARANTEED_TYPE_CODE_OFFSET = 132;

    /**
     * Where {@link #couponPaymentTypeCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_TYPE_CODE_OFFSET = 133;

    /**
     * Where {@link #listingDate()} starts, from the message's start.
     */
    public static final int LISTING_DATE_OFFSET = 135;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 143;

    /**
     * Where {@link #redemptionDate()} starts, from the message's start.
     */
    public static final int REDEMPTION_DATE_OFFSET = 151;

    /**
     * Where {@link #saleDate()} starts, from the message's start.
     */
    public static final int SALE_DATE_OFFSET = 159;

    /**
     * Where {@link #bondIssuanceRate()} starts, from the message's start.
     */
    public static final int BOND_ISSUANCE_RATE_OFFSET = 167;

    /**
     * The decimal places of {@link #bondIssuanceRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BOND_ISSUANCE_RATE_DECIMALS = 6;

    /**
     * Where {@link #couponRate()} starts, from the message's start.
     */
    public static final int COUPON_RATE_OFFSET = 180;

    /**
     * The decimal places of {@link #couponRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int COUPON_RATE_DECIMALS = 5;

    /**
     * Where {@link #monthlyCycleOfCouponPayment()} starts, from the message's start.
     */
    public static final int MONTHLY_CYCLE_OF_COUPON_PAYMENT_OFFSET = 194;

    /**
     * Where {@link #couponPaymentTimingCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_TIMING_CODE_OFFSET = 198;

    /**
     * Where {@link #interestPayment()} starts, from the message's start.
     */
    public static final int INTEREST_PAYMENT_OFFSET = 199;

    /**
     * Where {@link #couponPaymentDateTypeCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_DATE_TYPE_CODE_OFFSET = 200;

    /**
     * Where {@link #decimalPointOfCouponTypeCode()} starts, from the message's start.
     */
    public static final int DECIMAL_POINT_OF_COUPON_TYPE_CODE_OFFSET = 201;

    /**
     * Where {@link #preIssueSaleCouponPaymentTypeCode()} starts, from the message's start.
     */
    public static final int PRE_ISSUE_SALE_COUPON_PAYMENT_TYPE_CODE_OFFSET = 202;

    /**
     * Where {@link #issuingAmount()} starts, from the message's start.
     */
    public static final int ISSUING_AMOUNT_OFFSET = 203;

    /**
     * The decimal places of {@link #issuingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ISSUING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #listedAmount()} starts, from the message's start.
     */
    public static final int LISTED_AMOUNT_OFFSET = 225;

    /**
     * The decimal places of {@link #listedAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LISTED_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #redemptionRatioAtMaturity()} starts, from the message's start.
     */
    public static final int REDEMPTION_RATIO_AT_MATURITY_OFFSET = 247;

    /**
     * The decimal places of {@link #redemptionRatioAtMaturity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int REDEMPTION_RATIO_AT_MATURITY_DECIMALS = 6;

    /**
     * Where {@link #amortizationTypeCode()} starts, from the message's start.
     */
    public static final int AMORTIZATION_TYPE_CODE_OFFSET = 260;

    /**
     * Where {@link #numberOfMonthsForGrace()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MONTHS_FOR_GRACE_OFFSET = 261;

    /**
     * Where {@link #numberOfAmortization()} starts, from the message's start.
     */
    public static final int NUMBER_OF_AMORTIZATION_OFFSET = 265;

    /**
     * Where {@link #tradingHalt()} starts, from the message's start.
     */
    public static final int TRADING_HALT_OFFSET = 270;

    /**
     * Where {@link #priorCouponPaymentDate()} starts, from the message's start.
     */
    public static final int PRIOR_COUPON_PAYMENT_DATE_OFFSET = 271;

    /**
     * Where {@link #nextCouponPaymentDate()} starts, from the message's start.
     */
    public static final int NEXT_COUPON_PAYMENT_DATE_OFFSET = 279;

    /**
     * Where {@link #perpetualBondMaturityStructureStatus()} starts, from the message's start.
     */
    public static final int PERPETUAL_BOND_MATURITY_STRUCTURE_STATUS_OFFSET = 287;

    /**
     * Where {@link #stripBondTypeCode()} starts, from the message's start.
     */
    public static final int STRIP_BOND_TYPE_CODE_OFFSET = 288;

    /**
     * Where {@link #basePrice()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OFFSET = 289;

    /**
     * Where {@link #liquidationTrade()} starts, from the message's start.
     */
    public static final int LIQUIDATION_TRADE_OFFSET = 300;

    /**
     * Where {@link #investmentCautionBondTypeCode()} starts, from the message's start.
     */
    public static final int INVESTMENT_CAUTION_BOND_TYPE_CODE_OFFSET = 301;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 302;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView retailBondTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameInEnView = new TextView(40, (byte) ' ', false, true);

    private final TextView marketOperationProductIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView bondCategoryCodeView = new TextView(6, (byte) ' ', false, true);

    private final TextView couponPaymentTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView basePriceView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondsBatchDataMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * - Total number of instruments per each Information Category.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfInstrumentsOfTheContract() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET, 6);
    }

    /**
     * Business Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long businessDate() {
        return Codec.getClock(buffer, offset + BUSINESS_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * BA: Financial Bonds CA: Corporate Bonds ET: Municipal Bonds EC: Others GA: KTB MA: MSB.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView retailBondTypeCode() {
        return retailBondTypeCodeView.wrap(buffer, offset + RETAIL_BOND_TYPE_CODE_OFFSET);
    }

    /**
     * BA: Financial Bonds CA: Corporate Bonds ET: Municipal Bonds EC: Others GA: KTB MA: MSB.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long retailBondTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + RETAIL_BOND_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Abbreviated issue Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueName() {
        return abbreviatedIssueNameView.wrap(buffer, offset + ABBREVIATED_ISSUE_NAME_OFFSET);
    }

    /**
     * Abbreviated issue Name in EN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueNameInEn() {
        return abbreviatedIssueNameInEnView.wrap(buffer, offset + ABBREVIATED_ISSUE_NAME_IN_EN_OFFSET);
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketOperationProductId() {
        return marketOperationProductIdView.wrap(buffer, offset + MARKET_OPERATION_PRODUCT_ID_OFFSET);
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketOperationProductIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_OPERATION_PRODUCT_ID_OFFSET);
    }

    /**
     * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed.
     *
     * @return the value, or null when the protocol declares none for {@link #bondListingTypeCodeRaw()}
     */
    public BondListingTypeCode bondListingTypeCode() {
        return BondListingTypeCode.get(bondListingTypeCodeRaw());
    }

    /**
     * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed.
     *
     * @return the value as it was sent
     */
    public char bondListingTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BOND_LISTING_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Category code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondCategoryCode() {
        return bondCategoryCodeView.wrap(buffer, offset + BOND_CATEGORY_CODE_OFFSET);
    }

    /**
     * Category code.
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
     * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond.
     *
     * @return the value, or null when the protocol declares none for {@link #bondGuaranteedTypeCodeRaw()}
     */
    public BondGuaranteedTypeCode bondGuaranteedTypeCode() {
        return BondGuaranteedTypeCode.get(bondGuaranteedTypeCodeRaw());
    }

    /**
     * Bond_Guaranteed Type Code 1:Guaranteed 2:Partial Guaranteed 3:Collateral-backed 4:Non-Guaranteed 5:Government Guaranteed 6:Covered Bond.
     *
     * @return the value as it was sent
     */
    public char bondGuaranteedTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BOND_GUARANTEED_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Others 21.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView couponPaymentTypeCode() {
        return couponPaymentTypeCodeView.wrap(buffer, offset + COUPON_PAYMENT_TYPE_CODE_OFFSET);
    }

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Others 21.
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
     * Listing Date of derivatives(CLASS) or issues.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long listingDate() {
        return Codec.getClock(buffer, offset + LISTING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Issue Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long issueDate() {
        return Codec.getClock(buffer, offset + ISSUE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Redemption Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long redemptionDate() {
        return Codec.getClock(buffer, offset + REDEMPTION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Sale Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long saleDate() {
        return Codec.getClock(buffer, offset + SALE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Issuance rate of Bond.
     *
     * @return the raw integer, the value times ten to the power of BOND_ISSUANCE_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bondIssuanceRate() {
        return Codec.getTextDecimal(buffer, offset + BOND_ISSUANCE_RATE_OFFSET, 13, 6, true);
    }

    /**
     * A coupon rate=an amount of yearly interest/A bond's face value.
     *
     * @return the raw integer, the value times ten to the power of COUPON_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long couponRate() {
        return Codec.getTextDecimal(buffer, offset + COUPON_RATE_OFFSET, 14, 5, true);
    }

    /**
     * 0: Irregular 0: Coupon Bond, Compound Interest Bond and others are not transmitted.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long monthlyCycleOfCouponPayment() {
        return Codec.getDigits(buffer, offset + MONTHLY_CYCLE_OF_COUPON_PAYMENT_OFFSET, 4);
    }

    /**
     * 1: Paid in advance 2: Paid afterwards.
     *
     * @return the value, or null when the protocol declares none for {@link #couponPaymentTimingCodeRaw()}
     */
    public CouponPaymentTimingCode couponPaymentTimingCode() {
        return CouponPaymentTimingCode.get(couponPaymentTimingCodeRaw());
    }

    /**
     * 1: Paid in advance 2: Paid afterwards.
     *
     * @return the value as it was sent
     */
    public char couponPaymentTimingCodeRaw() {
        return (char) (buffer.getByte(offset + COUPON_PAYMENT_TIMING_CODE_OFFSET) & 0xFF);
    }

    /**
     * 1: Issuing date 2: Redemption date.
     *
     * @return the value, or null when the protocol declares none for {@link #interestPaymentRaw()}
     */
    public InterestPayment interestPayment() {
        return InterestPayment.get(interestPaymentRaw());
    }

    /**
     * 1: Issuing date 2: Redemption date.
     *
     * @return the value as it was sent
     */
    public char interestPaymentRaw() {
        return (char) (buffer.getByte(offset + INTEREST_PAYMENT_OFFSET) & 0xFF);
    }

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date.
     *
     * @return the value, or null when the protocol declares none for {@link #couponPaymentDateTypeCodeRaw()}
     */
    public CouponPaymentDateTypeCode couponPaymentDateTypeCode() {
        return CouponPaymentDateTypeCode.get(couponPaymentDateTypeCodeRaw());
    }

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date.
     *
     * @return the value as it was sent
     */
    public char couponPaymentDateTypeCodeRaw() {
        return (char) (buffer.getByte(offset + COUPON_PAYMENT_DATE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * 0: No 1: Floor 2: Ceiling 3: Rounding up.
     *
     * @return the value, or null when the protocol declares none for {@link #decimalPointOfCouponTypeCodeRaw()}
     */
    public DecimalPointOfCouponTypeCode decimalPointOfCouponTypeCode() {
        return DecimalPointOfCouponTypeCode.get(decimalPointOfCouponTypeCodeRaw());
    }

    /**
     * 0: No 1: Floor 2: Ceiling 3: Rounding up.
     *
     * @return the value as it was sent
     */
    public char decimalPointOfCouponTypeCodeRaw() {
        return (char) (buffer.getByte(offset + DECIMAL_POINT_OF_COUPON_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types).
     *
     * @return the value, or null when the protocol declares none for {@link #preIssueSaleCouponPaymentTypeCodeRaw()}
     */
    public PreIssueSaleCouponPaymentTypeCode preIssueSaleCouponPaymentTypeCode() {
        return PreIssueSaleCouponPaymentTypeCode.get(preIssueSaleCouponPaymentTypeCodeRaw());
    }

    /**
     * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types).
     *
     * @return the value as it was sent
     */
    public char preIssueSaleCouponPaymentTypeCodeRaw() {
        return (char) (buffer.getByte(offset + PRE_ISSUE_SALE_COUPON_PAYMENT_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Issuing Amount.
     *
     * @return the raw integer, the value times ten to the power of ISSUING_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long issuingAmount() {
        return Codec.getTextDecimal(buffer, offset + ISSUING_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Listed Amount.
     *
     * @return the raw integer, the value times ten to the power of LISTED_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long listedAmount() {
        return Codec.getTextDecimal(buffer, offset + LISTED_AMOUNT_OFFSET, 22, 3, true);
    }

    /**
     * Redemption Ratio at Maturity.
     *
     * @return the raw integer, the value times ten to the power of REDEMPTION_RATIO_AT_MATURITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long redemptionRatioAtMaturity() {
        return Codec.getTextDecimal(buffer, offset + REDEMPTION_RATIO_AT_MATURITY_OFFSET, 13, 6, true);
    }

    /**
     * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment.
     *
     * @return the value, or null when the protocol declares none for {@link #amortizationTypeCodeRaw()}
     */
    public AmortizationTypeCode amortizationTypeCode() {
        return AmortizationTypeCode.get(amortizationTypeCodeRaw());
    }

    /**
     * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment.
     *
     * @return the value as it was sent
     */
    public char amortizationTypeCodeRaw() {
        return (char) (buffer.getByte(offset + AMORTIZATION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Number of Months for Grace.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfMonthsForGrace() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_MONTHS_FOR_GRACE_OFFSET, 4);
    }

    /**
     * Number of Amortization.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfAmortization() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_AMORTIZATION_OFFSET, 5);
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingHaltRaw()}
     */
    public TradingHalt tradingHalt() {
        return TradingHalt.get(tradingHaltRaw());
    }

    /**
     * Y/N to Trading Halt.
     *
     * @return the value as it was sent
     */
    public char tradingHaltRaw() {
        return (char) (buffer.getByte(offset + TRADING_HALT_OFFSET) & 0xFF);
    }

    /**
     * Prior Coupon Payment Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long priorCouponPaymentDate() {
        return Codec.getClock(buffer, offset + PRIOR_COUPON_PAYMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Next Coupon Payment Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long nextCouponPaymentDate() {
        return Codec.getClock(buffer, offset + NEXT_COUPON_PAYMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Perpetual Bond_Maturity Structure Status Y: Applicable N: Not Applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #perpetualBondMaturityStructureStatusRaw()}
     */
    public PerpetualBondMaturityStructureStatus perpetualBondMaturityStructureStatus() {
        return PerpetualBondMaturityStructureStatus.get(perpetualBondMaturityStructureStatusRaw());
    }

    /**
     * Perpetual Bond_Maturity Structure Status Y: Applicable N: Not Applicable.
     *
     * @return the value as it was sent
     */
    public char perpetualBondMaturityStructureStatusRaw() {
        return (char) (buffer.getByte(offset + PERPETUAL_BOND_MATURITY_STRUCTURE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest.
     *
     * @return the value, or null when the protocol declares none for {@link #stripBondTypeCodeRaw()}
     */
    public StripBondTypeCode stripBondTypeCode() {
        return StripBondTypeCode.get(stripBondTypeCodeRaw());
    }

    /**
     * Strip Bond Type Code 1: General bond 2: Separation of Principal 3: Separation of Interest.
     *
     * @return the value as it was sent
     */
    public char stripBondTypeCodeRaw() {
        return (char) (buffer.getByte(offset + STRIP_BOND_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basePrice() {
        return basePriceView.wrap(buffer, offset + BASE_PRICE_OFFSET);
    }

    /**
     * Liquidation Trade.
     *
     * @return the value, or null when the protocol declares none for {@link #liquidationTradeRaw()}
     */
    public LiquidationTrade liquidationTrade() {
        return LiquidationTrade.get(liquidationTradeRaw());
    }

    /**
     * Liquidation Trade.
     *
     * @return the value as it was sent
     */
    public char liquidationTradeRaw() {
        return (char) (buffer.getByte(offset + LIQUIDATION_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Investment caution Bond Type Code 0: N/A 1: Designation Alert 2: Designation.
     *
     * @return the value, or null when the protocol declares none for {@link #investmentCautionBondTypeCodeRaw()}
     */
    public InvestmentCautionBondTypeCode investmentCautionBondTypeCode() {
        return InvestmentCautionBondTypeCode.get(investmentCautionBondTypeCodeRaw());
    }

    /**
     * Investment caution Bond Type Code 0: N/A 1: Designation Alert 2: Designation.
     *
     * @return the value as it was sent
     */
    public char investmentCautionBondTypeCodeRaw() {
        return (char) (buffer.getByte(offset + INVESTMENT_CAUTION_BOND_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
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
        builder.append(", totalNumberOfInstrumentsOfTheContract=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET, 6);
        builder.append(", businessDate=");
        Codec.appendText(builder, buffer, offset + BUSINESS_DATE_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", retailBondTypeCode=").append(retailBondTypeCode());
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        builder.append(", abbreviatedIssueNameInEn=").append(abbreviatedIssueNameInEn());
        builder.append(", marketOperationProductId=").append(marketOperationProductId());
        BondListingTypeCode bondListingTypeCode = bondListingTypeCode();
        if (bondListingTypeCode == null) {
            builder.append(", bondListingTypeCode=").append(bondListingTypeCodeRaw());
        }
        else {
            builder.append(", bondListingTypeCode=").append(bondListingTypeCode.name());
        }
        builder.append(", bondCategoryCode=").append(bondCategoryCode());
        BondGuaranteedTypeCode bondGuaranteedTypeCode = bondGuaranteedTypeCode();
        if (bondGuaranteedTypeCode == null) {
            builder.append(", bondGuaranteedTypeCode=").append(bondGuaranteedTypeCodeRaw());
        }
        else {
            builder.append(", bondGuaranteedTypeCode=").append(bondGuaranteedTypeCode.name());
        }
        builder.append(", couponPaymentTypeCode=").append(couponPaymentTypeCode());
        builder.append(", listingDate=");
        Codec.appendText(builder, buffer, offset + LISTING_DATE_OFFSET, 8);
        builder.append(", issueDate=");
        Codec.appendText(builder, buffer, offset + ISSUE_DATE_OFFSET, 8);
        builder.append(", redemptionDate=");
        Codec.appendText(builder, buffer, offset + REDEMPTION_DATE_OFFSET, 8);
        builder.append(", saleDate=");
        Codec.appendText(builder, buffer, offset + SALE_DATE_OFFSET, 8);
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
        builder.append(", redemptionRatioAtMaturity=");
        Codec.appendText(builder, buffer, offset + REDEMPTION_RATIO_AT_MATURITY_OFFSET, 13);
        AmortizationTypeCode amortizationTypeCode = amortizationTypeCode();
        if (amortizationTypeCode == null) {
            builder.append(", amortizationTypeCode=").append(amortizationTypeCodeRaw());
        }
        else {
            builder.append(", amortizationTypeCode=").append(amortizationTypeCode.name());
        }
        builder.append(", numberOfMonthsForGrace=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_MONTHS_FOR_GRACE_OFFSET, 4);
        builder.append(", numberOfAmortization=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_AMORTIZATION_OFFSET, 5);
        TradingHalt tradingHalt = tradingHalt();
        if (tradingHalt == null) {
            builder.append(", tradingHalt=").append(tradingHaltRaw());
        }
        else {
            builder.append(", tradingHalt=").append(tradingHalt.name());
        }
        builder.append(", priorCouponPaymentDate=");
        Codec.appendText(builder, buffer, offset + PRIOR_COUPON_PAYMENT_DATE_OFFSET, 8);
        builder.append(", nextCouponPaymentDate=");
        Codec.appendText(builder, buffer, offset + NEXT_COUPON_PAYMENT_DATE_OFFSET, 8);
        PerpetualBondMaturityStructureStatus perpetualBondMaturityStructureStatus = perpetualBondMaturityStructureStatus();
        if (perpetualBondMaturityStructureStatus == null) {
            builder.append(", perpetualBondMaturityStructureStatus=").append(perpetualBondMaturityStructureStatusRaw());
        }
        else {
            builder.append(", perpetualBondMaturityStructureStatus=").append(perpetualBondMaturityStructureStatus.name());
        }
        StripBondTypeCode stripBondTypeCode = stripBondTypeCode();
        if (stripBondTypeCode == null) {
            builder.append(", stripBondTypeCode=").append(stripBondTypeCodeRaw());
        }
        else {
            builder.append(", stripBondTypeCode=").append(stripBondTypeCode.name());
        }
        builder.append(", basePrice=").append(basePrice());
        LiquidationTrade liquidationTrade = liquidationTrade();
        if (liquidationTrade == null) {
            builder.append(", liquidationTrade=").append(liquidationTradeRaw());
        }
        else {
            builder.append(", liquidationTrade=").append(liquidationTrade.name());
        }
        InvestmentCautionBondTypeCode investmentCautionBondTypeCode = investmentCautionBondTypeCode();
        if (investmentCautionBondTypeCode == null) {
            builder.append(", investmentCautionBondTypeCode=").append(investmentCautionBondTypeCodeRaw());
        }
        else {
            builder.append(", investmentCautionBondTypeCode=").append(investmentCautionBondTypeCode.name());
        }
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
