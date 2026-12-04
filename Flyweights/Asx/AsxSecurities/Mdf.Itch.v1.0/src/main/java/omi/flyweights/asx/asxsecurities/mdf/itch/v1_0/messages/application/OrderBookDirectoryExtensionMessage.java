package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.AccruedInterestUpdown;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.CalculationConvention;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.CleanPriceUpdown;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.DayCalculationRule;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.DayCountConvention;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.EndOfMonthCountConvention;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.FixedIncomeType;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.SetEndConsideration;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.SetStartConsideration;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;

/**
 * Represents the OrderBookDirectoryExtensionMessage message from the Mdf protocol.
 *
 * <p>
 * Provides additional information that are valid only for Fixed Income instruments; sent for all instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookDirectoryExtensionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Directory Extension Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #accruedInterestRounding()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_ROUNDING_OFFSET = 8;

    /**
     * Where {@link #accruedInterestUpdown()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_UPDOWN_OFFSET = 12;

    /**
     * Where {@link #calculationConvention()} starts, from the message's start.
     */
    public static final int CALCULATION_CONVENTION_OFFSET = 13;

    /**
     * Where {@link #cleanPriceRounding()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_ROUNDING_OFFSET = 14;

    /**
     * Where {@link #cleanPriceUpdown()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_UPDOWN_OFFSET = 18;

    /**
     * Where {@link #couponFrequency()} starts, from the message's start.
     */
    public static final int COUPON_FREQUENCY_OFFSET = 19;

    /**
     * Where {@link #couponInterest()} starts, from the message's start.
     */
    public static final int COUPON_INTEREST_OFFSET = 23;

    /**
     * Where {@link #couponFromDate()} starts, from the message's start.
     */
    public static final int COUPON_FROM_DATE_OFFSET = 31;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 35;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 39;

    /**
     * Where {@link #dayCalculationRule()} starts, from the message's start.
     */
    public static final int DAY_CALCULATION_RULE_OFFSET = 43;

    /**
     * Where {@link #dayCountConvention()} starts, from the message's start.
     */
    public static final int DAY_COUNT_CONVENTION_OFFSET = 44;

    /**
     * Where {@link #exCouponPeriod()} starts, from the message's start.
     */
    public static final int EX_COUPON_PERIOD_OFFSET = 45;

    /**
     * Where {@link #dividend()} starts, from the message's start.
     */
    public static final int DIVIDEND_OFFSET = 49;

    /**
     * Where {@link #fixedIncomeType()} starts, from the message's start.
     */
    public static final int FIXED_INCOME_TYPE_OFFSET = 57;

    /**
     * Where {@link #rateDeterminationDays()} starts, from the message's start.
     */
    public static final int RATE_DETERMINATION_DAYS_OFFSET = 58;

    /**
     * Where {@link #yieldConvention()} starts, from the message's start.
     */
    public static final int YIELD_CONVENTION_OFFSET = 62;

    /**
     * Where {@link #endOfMonthCountConvention()} starts, from the message's start.
     */
    public static final int END_OF_MONTH_COUNT_CONVENTION_OFFSET = 66;

    /**
     * Where {@link #firstSettlementDate()} starts, from the message's start.
     */
    public static final int FIRST_SETTLEMENT_DATE_OFFSET = 70;

    /**
     * Where {@link #couponDivDate()} starts, from the message's start.
     */
    public static final int COUPON_DIV_DATE_OFFSET = 74;

    /**
     * Where {@link #dateBooksClose()} starts, from the message's start.
     */
    public static final int DATE_BOOKS_CLOSE_OFFSET = 78;

    /**
     * Where {@link #effectiveExpirationDate()} starts, from the message's start.
     */
    public static final int EFFECTIVE_EXPIRATION_DATE_OFFSET = 82;

    /**
     * Where {@link #proceedDate()} starts, from the message's start.
     */
    public static final int PROCEED_DATE_OFFSET = 86;

    /**
     * Where {@link #setEndConsideration()} starts, from the message's start.
     */
    public static final int SET_END_CONSIDERATION_OFFSET = 90;

    /**
     * Where {@link #setStartConsideration()} starts, from the message's start.
     */
    public static final int SET_START_CONSIDERATION_OFFSET = 91;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookDirectoryExtensionMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accrued interest rounding decimals
     *
     * @return the value
     */
    public long accruedInterestRounding() {
        return Codec.getIntBE(buffer, offset + ACCRUED_INTEREST_ROUNDING_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accrued interest up/down.
     *
     * @return the value, or null when the protocol declares none for {@link #accruedInterestUpdownRaw()}
     */
    public AccruedInterestUpdown accruedInterestUpdown() {
        return AccruedInterestUpdown.get(accruedInterestUpdownRaw());
    }

    /**
     * Accrued interest up/down.
     *
     * @return the value as it was sent
     */
    public short accruedInterestUpdownRaw() {
        return (short) (buffer.getByte(offset + ACCRUED_INTEREST_UPDOWN_OFFSET) & 0xFF);
    }

    /**
     * Calculation Convention
     *
     * @return the value, or null when the protocol declares none for {@link #calculationConventionRaw()}
     */
    public CalculationConvention calculationConvention() {
        return CalculationConvention.get(calculationConventionRaw());
    }

    /**
     * Calculation Convention
     *
     * @return the value as it was sent
     */
    public short calculationConventionRaw() {
        return (short) (buffer.getByte(offset + CALCULATION_CONVENTION_OFFSET) & 0xFF);
    }

    /**
     * Clean price rounding decimals
     *
     * @return the value
     */
    public long cleanPriceRounding() {
        return Codec.getIntBE(buffer, offset + CLEAN_PRICE_ROUNDING_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Clean price up/down.
     *
     * @return the value, or null when the protocol declares none for {@link #cleanPriceUpdownRaw()}
     */
    public CleanPriceUpdown cleanPriceUpdown() {
        return CleanPriceUpdown.get(cleanPriceUpdownRaw());
    }

    /**
     * Clean price up/down.
     *
     * @return the value as it was sent
     */
    public short cleanPriceUpdownRaw() {
        return (short) (buffer.getByte(offset + CLEAN_PRICE_UPDOWN_OFFSET) & 0xFF);
    }

    /**
     * Number of coupons per year
     *
     * @return the value
     */
    public long couponFrequency() {
        return Codec.getIntBE(buffer, offset + COUPON_FREQUENCY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Coupon interest for the underlying. Only applicable for interest related underlyings
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long couponInterest() {
        return Codec.getLongBE(buffer, offset + COUPON_INTEREST_OFFSET);
    }

    /**
     * Dated date. Contains the date of the underlying from when the coupon interest is calculated.
     *
     * @return the value
     */
    public long couponFromDate() {
        return Codec.getIntBE(buffer, offset + COUPON_FROM_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the issue date of the underlying if it has a limited lifetime.
     *
     * @return the value
     */
    public long issueDate() {
        return Codec.getIntBE(buffer, offset + ISSUE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the maturity date of the underlying if it has a limited lifetime.
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntBE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day Calculation Rule
     *
     * @return the value, or null when the protocol declares none for {@link #dayCalculationRuleRaw()}
     */
    public DayCalculationRule dayCalculationRule() {
        return DayCalculationRule.get(dayCalculationRuleRaw());
    }

    /**
     * Day Calculation Rule
     *
     * @return the value as it was sent
     */
    public short dayCalculationRuleRaw() {
        return (short) (buffer.getByte(offset + DAY_CALCULATION_RULE_OFFSET) & 0xFF);
    }

    /**
     * Day Count Convention
     *
     * @return the value, or null when the protocol declares none for {@link #dayCountConventionRaw()}
     */
    public DayCountConvention dayCountConvention() {
        return DayCountConvention.get(dayCountConventionRaw());
    }

    /**
     * Day Count Convention
     *
     * @return the value as it was sent
     */
    public short dayCountConventionRaw() {
        return (short) (buffer.getByte(offset + DAY_COUNT_CONVENTION_OFFSET) & 0xFF);
    }

    /**
     * Ex coupon period
     *
     * @return the value
     */
    public long exCouponPeriod() {
        return Codec.getIntBE(buffer, offset + EX_COUPON_PERIOD_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The dividend for the stock
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long dividend() {
        return Codec.getLongBE(buffer, offset + DIVIDEND_OFFSET);
    }

    /**
     * Type of fixed income security
     *
     * @return the value, or null when the protocol declares none for {@link #fixedIncomeTypeRaw()}
     */
    public FixedIncomeType fixedIncomeType() {
        return FixedIncomeType.get(fixedIncomeTypeRaw());
    }

    /**
     * Type of fixed income security
     *
     * @return the value as it was sent
     */
    public short fixedIncomeTypeRaw() {
        return (short) (buffer.getByte(offset + FIXED_INCOME_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Specifies number of rate determination days
     *
     * @return the value
     */
    public long rateDeterminationDays() {
        return Codec.getIntBE(buffer, offset + RATE_DETERMINATION_DAYS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yield convention. Number of months.
     *
     * @return the value
     */
    public long yieldConvention() {
        return Codec.getIntBE(buffer, offset + YIELD_CONVENTION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * End of month count convention.
     *
     * @return the value, or null when the protocol declares none for {@link #endOfMonthCountConventionRaw()}
     */
    public EndOfMonthCountConvention endOfMonthCountConvention() {
        return EndOfMonthCountConvention.get(endOfMonthCountConventionRaw());
    }

    /**
     * End of month count convention.
     *
     * @return the value as it was sent
     */
    public long endOfMonthCountConventionRaw() {
        return Codec.getIntBE(buffer, offset + END_OF_MONTH_COUNT_CONVENTION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * First settlement date in YYYYMMDD format.
     *
     * @return the value
     */
    public long firstSettlementDate() {
        return Codec.getIntBE(buffer, offset + FIRST_SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Coupon date for bond underlying or dividend date for stock underlying.
     *
     * @return the value
     */
    public long couponDivDate() {
        return Codec.getIntBE(buffer, offset + COUPON_DIV_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Books close date for bond underlying.
     *
     * @return the value
     */
    public long dateBooksClose() {
        return Codec.getIntBE(buffer, offset + DATE_BOOKS_CLOSE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The effective expiration date is the actual expiration date of the series.
     *
     * @return the value
     */
    public long effectiveExpirationDate() {
        return Codec.getIntBE(buffer, offset + EFFECTIVE_EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Proceed date for fixed income underlying.
     *
     * @return the value
     */
    public long proceedDate() {
        return Codec.getIntBE(buffer, offset + PROCEED_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * End consideration.
     *
     * @return the value, or null when the protocol declares none for {@link #setEndConsiderationRaw()}
     */
    public SetEndConsideration setEndConsideration() {
        return SetEndConsideration.get(setEndConsiderationRaw());
    }

    /**
     * End consideration.
     *
     * @return the value as it was sent
     */
    public short setEndConsiderationRaw() {
        return (short) (buffer.getByte(offset + SET_END_CONSIDERATION_OFFSET) & 0xFF);
    }

    /**
     * Start consideration.
     *
     * @return the value, or null when the protocol declares none for {@link #setStartConsiderationRaw()}
     */
    public SetStartConsideration setStartConsideration() {
        return SetStartConsideration.get(setStartConsiderationRaw());
    }

    /**
     * Start consideration.
     *
     * @return the value as it was sent
     */
    public short setStartConsiderationRaw() {
        return (short) (buffer.getByte(offset + SET_START_CONSIDERATION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", accruedInterestRounding=").append(accruedInterestRounding());
        AccruedInterestUpdown accruedInterestUpdown = accruedInterestUpdown();
        if (accruedInterestUpdown == null) {
            builder.append(", accruedInterestUpdown=").append(accruedInterestUpdownRaw());
        }
        else {
            builder.append(", accruedInterestUpdown=").append(accruedInterestUpdown.name());
        }
        CalculationConvention calculationConvention = calculationConvention();
        if (calculationConvention == null) {
            builder.append(", calculationConvention=").append(calculationConventionRaw());
        }
        else {
            builder.append(", calculationConvention=").append(calculationConvention.name());
        }
        builder.append(", cleanPriceRounding=").append(cleanPriceRounding());
        CleanPriceUpdown cleanPriceUpdown = cleanPriceUpdown();
        if (cleanPriceUpdown == null) {
            builder.append(", cleanPriceUpdown=").append(cleanPriceUpdownRaw());
        }
        else {
            builder.append(", cleanPriceUpdown=").append(cleanPriceUpdown.name());
        }
        builder.append(", couponFrequency=").append(couponFrequency());
        builder.append(", couponInterest=").append(Long.toUnsignedString(couponInterest()));
        builder.append(", couponFromDate=").append(couponFromDate());
        builder.append(", issueDate=").append(issueDate());
        builder.append(", maturityDate=").append(maturityDate());
        DayCalculationRule dayCalculationRule = dayCalculationRule();
        if (dayCalculationRule == null) {
            builder.append(", dayCalculationRule=").append(dayCalculationRuleRaw());
        }
        else {
            builder.append(", dayCalculationRule=").append(dayCalculationRule.name());
        }
        DayCountConvention dayCountConvention = dayCountConvention();
        if (dayCountConvention == null) {
            builder.append(", dayCountConvention=").append(dayCountConventionRaw());
        }
        else {
            builder.append(", dayCountConvention=").append(dayCountConvention.name());
        }
        builder.append(", exCouponPeriod=").append(exCouponPeriod());
        builder.append(", dividend=").append(Long.toUnsignedString(dividend()));
        FixedIncomeType fixedIncomeType = fixedIncomeType();
        if (fixedIncomeType == null) {
            builder.append(", fixedIncomeType=").append(fixedIncomeTypeRaw());
        }
        else {
            builder.append(", fixedIncomeType=").append(fixedIncomeType.name());
        }
        builder.append(", rateDeterminationDays=").append(rateDeterminationDays());
        builder.append(", yieldConvention=").append(yieldConvention());
        EndOfMonthCountConvention endOfMonthCountConvention = endOfMonthCountConvention();
        if (endOfMonthCountConvention == null) {
            builder.append(", endOfMonthCountConvention=").append(endOfMonthCountConventionRaw());
        }
        else {
            builder.append(", endOfMonthCountConvention=").append(endOfMonthCountConvention.name());
        }
        builder.append(", firstSettlementDate=").append(firstSettlementDate());
        builder.append(", couponDivDate=").append(couponDivDate());
        builder.append(", dateBooksClose=").append(dateBooksClose());
        builder.append(", effectiveExpirationDate=").append(effectiveExpirationDate());
        builder.append(", proceedDate=").append(proceedDate());
        SetEndConsideration setEndConsideration = setEndConsideration();
        if (setEndConsideration == null) {
            builder.append(", setEndConsideration=").append(setEndConsiderationRaw());
        }
        else {
            builder.append(", setEndConsideration=").append(setEndConsideration.name());
        }
        SetStartConsideration setStartConsideration = setStartConsideration();
        if (setStartConsideration == null) {
            builder.append(", setStartConsideration=").append(setStartConsiderationRaw());
        }
        else {
            builder.append(", setStartConsideration=").append(setStartConsideration.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
