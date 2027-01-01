package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.CouponPaymentDateTypeCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.CouponPaymentTimingCode;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.InterestPayment;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.RecordDateOfDividendPayout;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the CorporateBondsReferenceMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Corporate Bonds related to Securities and Baby Bonds Issue reference data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CorporateBondsReferenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Corporate Bonds Reference Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 240;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #abbreviatedIssueName()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_OFFSET = 20;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 60;

    /**
     * Where {@link #redemptionDate()} starts, from the message's start.
     */
    public static final int REDEMPTION_DATE_OFFSET = 68;

    /**
     * Where {@link #listingDate()} starts, from the message's start.
     */
    public static final int LISTING_DATE_OFFSET = 76;

    /**
     * Where {@link #couponPaymentTypeCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_TYPE_CODE_OFFSET = 84;

    /**
     * Where {@link #issuingAmount()} starts, from the message's start.
     */
    public static final int ISSUING_AMOUNT_OFFSET = 86;

    /**
     * The decimal places of {@link #issuingAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ISSUING_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #listedAmount()} starts, from the message's start.
     */
    public static final int LISTED_AMOUNT_OFFSET = 108;

    /**
     * The decimal places of {@link #listedAmount()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int LISTED_AMOUNT_DECIMALS = 3;

    /**
     * Where {@link #couponPaymentTimingCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_TIMING_CODE_OFFSET = 130;

    /**
     * Where {@link #numberOfMonthsForGrace()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MONTHS_FOR_GRACE_OFFSET = 131;

    /**
     * Where {@link #numberOfAmortization()} starts, from the message's start.
     */
    public static final int NUMBER_OF_AMORTIZATION_OFFSET = 135;

    /**
     * Where {@link #interestPayment()} starts, from the message's start.
     */
    public static final int INTEREST_PAYMENT_OFFSET = 140;

    /**
     * Where {@link #couponPaymentDateTypeCode()} starts, from the message's start.
     */
    public static final int COUPON_PAYMENT_DATE_TYPE_CODE_OFFSET = 141;

    /**
     * Where {@link #couponRate()} starts, from the message's start.
     */
    public static final int COUPON_RATE_OFFSET = 142;

    /**
     * The decimal places of {@link #couponRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int COUPON_RATE_DECIMALS = 5;

    /**
     * Where {@link #substitutePriceOfSecurities()} starts, from the message's start.
     */
    public static final int SUBSTITUTE_PRICE_OF_SECURITIES_OFFSET = 156;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 167;

    /**
     * Where {@link #dateToStartExercising()} starts, from the message's start.
     */
    public static final int DATE_TO_START_EXERCISING_OFFSET = 179;

    /**
     * Where {@link #dateToEndExercising()} starts, from the message's start.
     */
    public static final int DATE_TO_END_EXERCISING_OFFSET = 187;

    /**
     * Where {@link #recordDateOfDividendPayout()} starts, from the message's start.
     */
    public static final int RECORD_DATE_OF_DIVIDEND_PAYOUT_OFFSET = 195;

    /**
     * Where {@link #exerciseRatio()} starts, from the message's start.
     */
    public static final int EXERCISE_RATIO_OFFSET = 196;

    /**
     * The decimal places of {@link #exerciseRatio()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_RATIO_DECIMALS = 2;

    /**
     * Where {@link #yieldToMaturity()} starts, from the message's start.
     */
    public static final int YIELD_TO_MATURITY_OFFSET = 203;

    /**
     * The decimal places of {@link #yieldToMaturity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int YIELD_TO_MATURITY_DECIMALS = 6;

    /**
     * Where {@link #corporateBondsRelatedToSecuritiesExercisePrice()} starts, from the message's start.
     */
    public static final int CORPORATE_BONDS_RELATED_TO_SECURITIES_EXERCISE_PRICE_OFFSET = 216;

    /**
     * Where {@link #abbreviatedIssueCode()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_CODE_OFFSET = 227;

    /**
     * Where {@link #babyBondsTypeCode()} starts, from the message's start.
     */
    public static final int BABY_BONDS_TYPE_CODE_OFFSET = 236;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 239;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView couponPaymentTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView substitutePriceOfSecuritiesView = new TextView(11, (byte) '0', true, false);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView corporateBondsRelatedToSecuritiesExercisePriceView = new TextView(11, (byte) '0', true, false);

    private final TextView abbreviatedIssueCodeView = new TextView(9, (byte) ' ', false, true);

    private final TextView babyBondsTypeCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CorporateBondsReferenceMessage() {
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
     * Listing Date of derivatives(CLASS) or issues.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long listingDate() {
        return Codec.getClock(buffer, offset + LISTING_DATE_OFFSET, 8, "yyyyoodd");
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
     * A coupon rate=an amount of yearly interest/A bond's face value.
     *
     * @return the raw integer, the value times ten to the power of COUPON_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long couponRate() {
        return Codec.getTextDecimal(buffer, offset + COUPON_RATE_OFFSET, 14, 5, true);
    }

    /**
     * Substitute price of securities as a consignment guarantee money.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView substitutePriceOfSecurities() {
        return substitutePriceOfSecuritiesView.wrap(buffer, offset + SUBSTITUTE_PRICE_OF_SECURITIES_OFFSET);
    }

    /**
     * ISIN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Date to Start Exercising.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long dateToStartExercising() {
        return Codec.getClock(buffer, offset + DATE_TO_START_EXERCISING_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Date to End Exercising.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long dateToEndExercising() {
        return Codec.getClock(buffer, offset + DATE_TO_END_EXERCISING_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year.
     *
     * @return the value, or null when the protocol declares none for {@link #recordDateOfDividendPayoutRaw()}
     */
    public RecordDateOfDividendPayout recordDateOfDividendPayout() {
        return RecordDateOfDividendPayout.get(recordDateOfDividendPayoutRaw());
    }

    /**
     * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year.
     *
     * @return the value as it was sent
     */
    public char recordDateOfDividendPayoutRaw() {
        return (char) (buffer.getByte(offset + RECORD_DATE_OF_DIVIDEND_PAYOUT_OFFSET) & 0xFF);
    }

    /**
     * Exercise Ratio.
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long exerciseRatio() {
        return Codec.getTextDecimal(buffer, offset + EXERCISE_RATIO_OFFSET, 7, 2, true);
    }

    /**
     * Yield to Maturity.
     *
     * @return the raw integer, the value times ten to the power of YIELD_TO_MATURITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long yieldToMaturity() {
        return Codec.getTextDecimal(buffer, offset + YIELD_TO_MATURITY_OFFSET, 13, 6, true);
    }

    /**
     * Equity-linked Bond Exercise Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView corporateBondsRelatedToSecuritiesExercisePrice() {
        return corporateBondsRelatedToSecuritiesExercisePriceView.wrap(buffer, offset + CORPORATE_BONDS_RELATED_TO_SECURITIES_EXERCISE_PRICE_OFFSET);
    }

    /**
     * Abbreviated Issue Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueCode() {
        return abbreviatedIssueCodeView.wrap(buffer, offset + ABBREVIATED_ISSUE_CODE_OFFSET);
    }

    /**
     * Baby Bonds Type Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView babyBondsTypeCode() {
        return babyBondsTypeCodeView.wrap(buffer, offset + BABY_BONDS_TYPE_CODE_OFFSET);
    }

    /**
     * Baby Bonds Type Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long babyBondsTypeCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BABY_BONDS_TYPE_CODE_OFFSET);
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
        builder.append(", isinCode=").append(isinCode());
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        builder.append(", issueDate=");
        Codec.appendText(builder, buffer, offset + ISSUE_DATE_OFFSET, 8);
        builder.append(", redemptionDate=");
        Codec.appendText(builder, buffer, offset + REDEMPTION_DATE_OFFSET, 8);
        builder.append(", listingDate=");
        Codec.appendText(builder, buffer, offset + LISTING_DATE_OFFSET, 8);
        builder.append(", couponPaymentTypeCode=").append(couponPaymentTypeCode());
        builder.append(", issuingAmount=");
        Codec.appendText(builder, buffer, offset + ISSUING_AMOUNT_OFFSET, 22);
        builder.append(", listedAmount=");
        Codec.appendText(builder, buffer, offset + LISTED_AMOUNT_OFFSET, 22);
        CouponPaymentTimingCode couponPaymentTimingCode = couponPaymentTimingCode();
        if (couponPaymentTimingCode == null) {
            builder.append(", couponPaymentTimingCode=").append(couponPaymentTimingCodeRaw());
        }
        else {
            builder.append(", couponPaymentTimingCode=").append(couponPaymentTimingCode.name());
        }
        builder.append(", numberOfMonthsForGrace=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_MONTHS_FOR_GRACE_OFFSET, 4);
        builder.append(", numberOfAmortization=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_AMORTIZATION_OFFSET, 5);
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
        builder.append(", couponRate=");
        Codec.appendText(builder, buffer, offset + COUPON_RATE_OFFSET, 14);
        builder.append(", substitutePriceOfSecurities=").append(substitutePriceOfSecurities());
        builder.append(", isin=").append(isin());
        builder.append(", dateToStartExercising=");
        Codec.appendText(builder, buffer, offset + DATE_TO_START_EXERCISING_OFFSET, 8);
        builder.append(", dateToEndExercising=");
        Codec.appendText(builder, buffer, offset + DATE_TO_END_EXERCISING_OFFSET, 8);
        RecordDateOfDividendPayout recordDateOfDividendPayout = recordDateOfDividendPayout();
        if (recordDateOfDividendPayout == null) {
            builder.append(", recordDateOfDividendPayout=").append(recordDateOfDividendPayoutRaw());
        }
        else {
            builder.append(", recordDateOfDividendPayout=").append(recordDateOfDividendPayout.name());
        }
        builder.append(", exerciseRatio=");
        Codec.appendText(builder, buffer, offset + EXERCISE_RATIO_OFFSET, 7);
        builder.append(", yieldToMaturity=");
        Codec.appendText(builder, buffer, offset + YIELD_TO_MATURITY_OFFSET, 13);
        builder.append(", corporateBondsRelatedToSecuritiesExercisePrice=").append(corporateBondsRelatedToSecuritiesExercisePrice());
        builder.append(", abbreviatedIssueCode=").append(abbreviatedIssueCode());
        builder.append(", babyBondsTypeCode=").append(babyBondsTypeCode());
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
