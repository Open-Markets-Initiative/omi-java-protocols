package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.enums.AverageSpreadSign;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.TextView;

/**
 * Represents the BondIndexKrxMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * KRX Aggregate Bond Index (AA- or higher) end-of-day index data. Reports clean-price, total-earnings, market-price, and re-investment indices, their weighted variants, integrity-index weights, average duration, convexity, yield, coupon, remaining maturity, spread, market capitalization, and accumulated cash flows for one Bond Index ID.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondIndexKrxMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bond Index Krx Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 518;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #calculatingDate()} starts, from the message's start.
     */
    public static final int CALCULATING_DATE_OFFSET = 8;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 16;

    /**
     * Where {@link #cleanPriceIndexKrx()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_INDEX_KRX_OFFSET = 22;

    /**
     * The decimal places of {@link #cleanPriceIndexKrx()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLEAN_PRICE_INDEX_KRX_DECIMALS = 6;

    /**
     * Where {@link #totalEarningsIndex()} starts, from the message's start.
     */
    public static final int TOTAL_EARNINGS_INDEX_OFFSET = 38;

    /**
     * The decimal places of {@link #totalEarningsIndex()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_EARNINGS_INDEX_DECIMALS = 6;

    /**
     * Where {@link #marketPriceIndexKrx()} starts, from the message's start.
     */
    public static final int MARKET_PRICE_INDEX_KRX_OFFSET = 54;

    /**
     * The decimal places of {@link #marketPriceIndexKrx()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PRICE_INDEX_KRX_DECIMALS = 6;

    /**
     * Where {@link #zeroReinvestmentIndexKrx()} starts, from the message's start.
     */
    public static final int ZERO_REINVESTMENT_INDEX_KRX_OFFSET = 70;

    /**
     * The decimal places of {@link #zeroReinvestmentIndexKrx()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ZERO_REINVESTMENT_INDEX_KRX_DECIMALS = 6;

    /**
     * Where {@link #callReinvestmentIndexKrx()} starts, from the message's start.
     */
    public static final int CALL_REINVESTMENT_INDEX_KRX_OFFSET = 86;

    /**
     * The decimal places of {@link #callReinvestmentIndexKrx()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CALL_REINVESTMENT_INDEX_KRX_DECIMALS = 6;

    /**
     * Where {@link #cleanPriceIndexWeight()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_INDEX_WEIGHT_OFFSET = 102;

    /**
     * The decimal places of {@link #cleanPriceIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLEAN_PRICE_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #totalEarningsIndexWeight()} starts, from the message's start.
     */
    public static final int TOTAL_EARNINGS_INDEX_WEIGHT_OFFSET = 118;

    /**
     * The decimal places of {@link #totalEarningsIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_EARNINGS_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #marketPriceIndexWeight()} starts, from the message's start.
     */
    public static final int MARKET_PRICE_INDEX_WEIGHT_OFFSET = 134;

    /**
     * The decimal places of {@link #marketPriceIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MARKET_PRICE_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #zeroReInvestmentIndexWeight()} starts, from the message's start.
     */
    public static final int ZERO_RE_INVESTMENT_INDEX_WEIGHT_OFFSET = 150;

    /**
     * The decimal places of {@link #zeroReInvestmentIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ZERO_RE_INVESTMENT_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #callReInvestmentIndexWeight()} starts, from the message's start.
     */
    public static final int CALL_RE_INVESTMENT_INDEX_WEIGHT_OFFSET = 166;

    /**
     * The decimal places of {@link #callReInvestmentIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CALL_RE_INVESTMENT_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #weightOfCleanIndexValueForIntegrityIndexWeight()} starts, from the message's start.
     */
    public static final int WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET = 182;

    /**
     * The decimal places of {@link #weightOfCleanIndexValueForIntegrityIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #weightOfSumIndexValueForIntegrityIndexWeight()} starts, from the message's start.
     */
    public static final int WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET = 198;

    /**
     * The decimal places of {@link #weightOfSumIndexValueForIntegrityIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight()} starts, from the message's start.
     */
    public static final int WEIGHT_OF_ZERO_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET = 214;

    /**
     * The decimal places of {@link #weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int WEIGHT_OF_ZERO_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #weightOfCallReInvestmentIndexValueForIntegrityIndexWeight()} starts, from the message's start.
     */
    public static final int WEIGHT_OF_CALL_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET = 230;

    /**
     * The decimal places of {@link #weightOfCallReInvestmentIndexValueForIntegrityIndexWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int WEIGHT_OF_CALL_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #averageDuration()} starts, from the message's start.
     */
    public static final int AVERAGE_DURATION_OFFSET = 246;

    /**
     * The decimal places of {@link #averageDuration()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_DURATION_DECIMALS = 6;

    /**
     * Where {@link #averageConvexity()} starts, from the message's start.
     */
    public static final int AVERAGE_CONVEXITY_OFFSET = 262;

    /**
     * The decimal places of {@link #averageConvexity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_CONVEXITY_DECIMALS = 6;

    /**
     * Where {@link #averageYld()} starts, from the message's start.
     */
    public static final int AVERAGE_YLD_OFFSET = 278;

    /**
     * The decimal places of {@link #averageYld()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_YLD_DECIMALS = 6;

    /**
     * Where {@link #averageCouponPrice()} starts, from the message's start.
     */
    public static final int AVERAGE_COUPON_PRICE_OFFSET = 294;

    /**
     * The decimal places of {@link #averageCouponPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_COUPON_PRICE_DECIMALS = 6;

    /**
     * Where {@link #averageRemainingMaturityPrice()} starts, from the message's start.
     */
    public static final int AVERAGE_REMAINING_MATURITY_PRICE_OFFSET = 310;

    /**
     * The decimal places of {@link #averageRemainingMaturityPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_REMAINING_MATURITY_PRICE_DECIMALS = 6;

    /**
     * Where {@link #averageCurrentYield()} starts, from the message's start.
     */
    public static final int AVERAGE_CURRENT_YIELD_OFFSET = 326;

    /**
     * The decimal places of {@link #averageCurrentYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_CURRENT_YIELD_DECIMALS = 6;

    /**
     * Where {@link #averageSpreadSign()} starts, from the message's start.
     */
    public static final int AVERAGE_SPREAD_SIGN_OFFSET = 342;

    /**
     * Where {@link #averageSpread()} starts, from the message's start.
     */
    public static final int AVERAGE_SPREAD_OFFSET = 343;

    /**
     * The decimal places of {@link #averageSpread()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_SPREAD_DECIMALS = 6;

    /**
     * Where {@link #indexNumberOfSecurities()} starts, from the message's start.
     */
    public static final int INDEX_NUMBER_OF_SECURITIES_OFFSET = 359;

    /**
     * Where {@link #issuedAmount()} starts, from the message's start.
     */
    public static final int ISSUED_AMOUNT_OFFSET = 367;

    /**
     * Where {@link #issuedAmountWeight()} starts, from the message's start.
     */
    public static final int ISSUED_AMOUNT_WEIGHT_OFFSET = 387;

    /**
     * The decimal places of {@link #issuedAmountWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ISSUED_AMOUNT_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #indexMarketCapitalization()} starts, from the message's start.
     */
    public static final int INDEX_MARKET_CAPITALIZATION_OFFSET = 403;

    /**
     * Where {@link #marketCapitalizationWeight()} starts, from the message's start.
     */
    public static final int MARKET_CAPITALIZATION_WEIGHT_OFFSET = 423;

    /**
     * The decimal places of {@link #marketCapitalizationWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MARKET_CAPITALIZATION_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #accumulatedCash()} starts, from the message's start.
     */
    public static final int ACCUMULATED_CASH_OFFSET = 439;

    /**
     * The decimal places of {@link #accumulatedCash()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_CASH_DECIMALS = 6;

    /**
     * Where {@link #cashInflow()} starts, from the message's start.
     */
    public static final int CASH_INFLOW_OFFSET = 465;

    /**
     * The decimal places of {@link #cashInflow()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CASH_INFLOW_DECIMALS = 6;

    /**
     * Where {@link #reinvestCallCash()} starts, from the message's start.
     */
    public static final int REINVEST_CALL_CASH_OFFSET = 491;

    /**
     * The decimal places of {@link #reinvestCallCash()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int REINVEST_CALL_CASH_DECIMALS = 6;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 517;

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondIndexKrxMessage() {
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
     * Calculation date in YYYYMMDD format.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long calculatingDate() {
        return Codec.getClock(buffer, offset + CALCULATING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Clean price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CLEAN_PRICE_INDEX_KRX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long cleanPriceIndexKrx() {
        return Codec.getTextDecimal(buffer, offset + CLEAN_PRICE_INDEX_KRX_OFFSET, 16, 6, true);
    }

    /**
     * Total earnings index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of TOTAL_EARNINGS_INDEX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalEarningsIndex() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_EARNINGS_INDEX_OFFSET, 16, 6, true);
    }

    /**
     * Market price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of MARKET_PRICE_INDEX_KRX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long marketPriceIndexKrx() {
        return Codec.getTextDecimal(buffer, offset + MARKET_PRICE_INDEX_KRX_OFFSET, 16, 6, true);
    }

    /**
     * Zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of ZERO_REINVESTMENT_INDEX_KRX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long zeroReinvestmentIndexKrx() {
        return Codec.getTextDecimal(buffer, offset + ZERO_REINVESTMENT_INDEX_KRX_OFFSET, 16, 6, true);
    }

    /**
     * Call re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CALL_REINVESTMENT_INDEX_KRX_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long callReinvestmentIndexKrx() {
        return Codec.getTextDecimal(buffer, offset + CALL_REINVESTMENT_INDEX_KRX_OFFSET, 16, 6, true);
    }

    /**
     * Weighted clean price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CLEAN_PRICE_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long cleanPriceIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + CLEAN_PRICE_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Weighted total earnings index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of TOTAL_EARNINGS_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalEarningsIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_EARNINGS_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Weighted market price index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of MARKET_PRICE_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long marketPriceIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + MARKET_PRICE_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Weighted zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of ZERO_RE_INVESTMENT_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long zeroReInvestmentIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + ZERO_RE_INVESTMENT_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Weighted call re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CALL_RE_INVESTMENT_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long callReInvestmentIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + CALL_RE_INVESTMENT_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Integrity-index weight for the clean index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long weightOfCleanIndexValueForIntegrityIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Integrity-index weight for the sum index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long weightOfSumIndexValueForIntegrityIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Integrity-index weight for the zero re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of WEIGHT_OF_ZERO_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + WEIGHT_OF_ZERO_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Integrity-index weight for the call re-investment index value (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of WEIGHT_OF_CALL_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long weightOfCallReInvestmentIndexValueForIntegrityIndexWeight() {
        return Codec.getTextDecimal(buffer, offset + WEIGHT_OF_CALL_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Average duration across the index constituents (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_DURATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageDuration() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_DURATION_OFFSET, 16, 6, true);
    }

    /**
     * Average convexity across the index constituents (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_CONVEXITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageConvexity() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_CONVEXITY_OFFSET, 16, 6, true);
    }

    /**
     * Average yield across the index constituents (16 ASCII digits with 6 implied decimal places). Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_YLD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageYld() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_YLD_OFFSET, 16, 6, true);
    }

    /**
     * Average coupon price (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_COUPON_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageCouponPrice() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_COUPON_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Average remaining maturity (16 ASCII digits with 6 implied decimal places). Unit: year.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_REMAINING_MATURITY_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageRemainingMaturityPrice() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_REMAINING_MATURITY_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Average current yield (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_CURRENT_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageCurrentYield() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_CURRENT_YIELD_OFFSET, 16, 6, true);
    }

    /**
     * Sign of the average spread. '+' ascended, ' ' unchanged, '-' declined.
     *
     * @return the value, or null when the protocol declares none for {@link #averageSpreadSignRaw()}
     */
    public AverageSpreadSign averageSpreadSign() {
        return AverageSpreadSign.get(averageSpreadSignRaw());
    }

    /**
     * Sign of the average spread. '+' ascended, ' ' unchanged, '-' declined.
     *
     * @return the value as it was sent
     */
    public char averageSpreadSignRaw() {
        return (char) (buffer.getByte(offset + AVERAGE_SPREAD_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Magnitude of the average spread (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_SPREAD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageSpread() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_SPREAD_OFFSET, 16, 6, true);
    }

    /**
     * Number of constituent securities included in the index (8 ASCII digits).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long indexNumberOfSecurities() {
        return Codec.getDigits(buffer, offset + INDEX_NUMBER_OF_SECURITIES_OFFSET, 8);
    }

    /**
     * Total issued amount across constituents (20 ASCII digits). Unit: KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long issuedAmount() {
        return Codec.getDigits(buffer, offset + ISSUED_AMOUNT_OFFSET, 20);
    }

    /**
     * Weighted issued amount (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of ISSUED_AMOUNT_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long issuedAmountWeight() {
        return Codec.getTextDecimal(buffer, offset + ISSUED_AMOUNT_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Total market capitalization of the index constituents (20 ASCII digits). Unit: KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long indexMarketCapitalization() {
        return Codec.getDigits(buffer, offset + INDEX_MARKET_CAPITALIZATION_OFFSET, 20);
    }

    /**
     * Weighted market capitalization (16 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of MARKET_CAPITALIZATION_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long marketCapitalizationWeight() {
        return Codec.getTextDecimal(buffer, offset + MARKET_CAPITALIZATION_WEIGHT_OFFSET, 16, 6, true);
    }

    /**
     * Accumulated cash position (26 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_CASH_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedCash() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_CASH_OFFSET, 26, 6, true);
    }

    /**
     * Cash inflow during the calculation period (26 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CASH_INFLOW_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long cashInflow() {
        return Codec.getTextDecimal(buffer, offset + CASH_INFLOW_OFFSET, 26, 6, true);
    }

    /**
     * Reinvested call cash during the calculation period (26 ASCII digits with 6 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of REINVEST_CALL_CASH_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long reinvestCallCash() {
        return Codec.getTextDecimal(buffer, offset + REINVEST_CALL_CASH_OFFSET, 26, 6, true);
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
        builder.append(", calculatingDate=");
        Codec.appendText(builder, buffer, offset + CALCULATING_DATE_OFFSET, 8);
        builder.append(", indexId=").append(indexId());
        builder.append(", cleanPriceIndexKrx=");
        Codec.appendText(builder, buffer, offset + CLEAN_PRICE_INDEX_KRX_OFFSET, 16);
        builder.append(", totalEarningsIndex=");
        Codec.appendText(builder, buffer, offset + TOTAL_EARNINGS_INDEX_OFFSET, 16);
        builder.append(", marketPriceIndexKrx=");
        Codec.appendText(builder, buffer, offset + MARKET_PRICE_INDEX_KRX_OFFSET, 16);
        builder.append(", zeroReinvestmentIndexKrx=");
        Codec.appendText(builder, buffer, offset + ZERO_REINVESTMENT_INDEX_KRX_OFFSET, 16);
        builder.append(", callReinvestmentIndexKrx=");
        Codec.appendText(builder, buffer, offset + CALL_REINVESTMENT_INDEX_KRX_OFFSET, 16);
        builder.append(", cleanPriceIndexWeight=");
        Codec.appendText(builder, buffer, offset + CLEAN_PRICE_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", totalEarningsIndexWeight=");
        Codec.appendText(builder, buffer, offset + TOTAL_EARNINGS_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", marketPriceIndexWeight=");
        Codec.appendText(builder, buffer, offset + MARKET_PRICE_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", zeroReInvestmentIndexWeight=");
        Codec.appendText(builder, buffer, offset + ZERO_RE_INVESTMENT_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", callReInvestmentIndexWeight=");
        Codec.appendText(builder, buffer, offset + CALL_RE_INVESTMENT_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", weightOfCleanIndexValueForIntegrityIndexWeight=");
        Codec.appendText(builder, buffer, offset + WEIGHT_OF_CLEAN_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", weightOfSumIndexValueForIntegrityIndexWeight=");
        Codec.appendText(builder, buffer, offset + WEIGHT_OF_SUM_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", weightOfZeroReInvestmentIndexValueForIntegrityIndexWeight=");
        Codec.appendText(builder, buffer, offset + WEIGHT_OF_ZERO_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", weightOfCallReInvestmentIndexValueForIntegrityIndexWeight=");
        Codec.appendText(builder, buffer, offset + WEIGHT_OF_CALL_RE_INVESTMENT_INDEX_VALUE_FOR_INTEGRITY_INDEX_WEIGHT_OFFSET, 16);
        builder.append(", averageDuration=");
        Codec.appendText(builder, buffer, offset + AVERAGE_DURATION_OFFSET, 16);
        builder.append(", averageConvexity=");
        Codec.appendText(builder, buffer, offset + AVERAGE_CONVEXITY_OFFSET, 16);
        builder.append(", averageYld=");
        Codec.appendText(builder, buffer, offset + AVERAGE_YLD_OFFSET, 16);
        builder.append(", averageCouponPrice=");
        Codec.appendText(builder, buffer, offset + AVERAGE_COUPON_PRICE_OFFSET, 16);
        builder.append(", averageRemainingMaturityPrice=");
        Codec.appendText(builder, buffer, offset + AVERAGE_REMAINING_MATURITY_PRICE_OFFSET, 16);
        builder.append(", averageCurrentYield=");
        Codec.appendText(builder, buffer, offset + AVERAGE_CURRENT_YIELD_OFFSET, 16);
        AverageSpreadSign averageSpreadSign = averageSpreadSign();
        if (averageSpreadSign == null) {
            builder.append(", averageSpreadSign=").append(averageSpreadSignRaw());
        }
        else {
            builder.append(", averageSpreadSign=").append(averageSpreadSign.name());
        }
        builder.append(", averageSpread=");
        Codec.appendText(builder, buffer, offset + AVERAGE_SPREAD_OFFSET, 16);
        builder.append(", indexNumberOfSecurities=");
        Codec.appendText(builder, buffer, offset + INDEX_NUMBER_OF_SECURITIES_OFFSET, 8);
        builder.append(", issuedAmount=");
        Codec.appendText(builder, buffer, offset + ISSUED_AMOUNT_OFFSET, 20);
        builder.append(", issuedAmountWeight=");
        Codec.appendText(builder, buffer, offset + ISSUED_AMOUNT_WEIGHT_OFFSET, 16);
        builder.append(", indexMarketCapitalization=");
        Codec.appendText(builder, buffer, offset + INDEX_MARKET_CAPITALIZATION_OFFSET, 20);
        builder.append(", marketCapitalizationWeight=");
        Codec.appendText(builder, buffer, offset + MARKET_CAPITALIZATION_WEIGHT_OFFSET, 16);
        builder.append(", accumulatedCash=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_CASH_OFFSET, 26);
        builder.append(", cashInflow=");
        Codec.appendText(builder, buffer, offset + CASH_INFLOW_OFFSET, 26);
        builder.append(", reinvestCallCash=");
        Codec.appendText(builder, buffer, offset + REINVEST_CALL_CASH_OFFSET, 26);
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
