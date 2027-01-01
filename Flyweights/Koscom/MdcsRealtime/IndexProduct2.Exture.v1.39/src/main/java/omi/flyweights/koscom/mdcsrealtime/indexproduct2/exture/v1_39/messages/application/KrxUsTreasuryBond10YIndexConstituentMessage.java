package omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.messages.application;

import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.Message;
import omi.flyweights.koscom.mdcsrealtime.indexproduct2.exture.v1_39.types.TextView;

/**
 * Represents the KrxUsTreasuryBond10YIndexConstituentMessage message from the IndexProduct2 protocol.
 *
 * <p>
 * A constituent of the KRX U.S. Treasury Bond 10Y Index, end of day: the issue, and its valuation on the valuation base date and on the one before. Batch data sent at 19:00:00.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KrxUsTreasuryBond10YIndexConstituentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Krx Us Treasury Bond 10 Y Index Constituent Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 685;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 11;

    /**
     * Where {@link #indexCode()} starts, from the message's start.
     */
    public static final int INDEX_CODE_OFFSET = 19;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 31;

    /**
     * Where {@link #indexName()} starts, from the message's start.
     */
    public static final int INDEX_NAME_OFFSET = 37;

    /**
     * Where {@link #indexNameInEn()} starts, from the message's start.
     */
    public static final int INDEX_NAME_IN_EN_OFFSET = 117;

    /**
     * Where {@link #issueIsin()} starts, from the message's start.
     */
    public static final int ISSUE_ISIN_OFFSET = 197;

    /**
     * Where {@link #issueName()} starts, from the message's start.
     */
    public static final int ISSUE_NAME_OFFSET = 209;

    /**
     * Where {@link #issuerName()} starts, from the message's start.
     */
    public static final int ISSUER_NAME_OFFSET = 249;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 329;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 337;

    /**
     * Where {@link #remainingExpiration()} starts, from the message's start.
     */
    public static final int REMAINING_EXPIRATION_OFFSET = 345;

    /**
     * The decimal places of {@link #remainingExpiration()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int REMAINING_EXPIRATION_DECIMALS = 8;

    /**
     * Where {@link #faceYield()} starts, from the message's start.
     */
    public static final int FACE_YIELD_OFFSET = 367;

    /**
     * The decimal places of {@link #faceYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int FACE_YIELD_DECIMALS = 5;

    /**
     * Where {@link #interestCalculationCycle()} starts, from the message's start.
     */
    public static final int INTEREST_CALCULATION_CYCLE_OFFSET = 381;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 385;

    /**
     * Where {@link #creditGrade()} starts, from the message's start.
     */
    public static final int CREDIT_GRADE_OFFSET = 388;

    /**
     * Where {@link #sectorClass()} starts, from the message's start.
     */
    public static final int SECTOR_CLASS_OFFSET = 392;

    /**
     * Where {@link #valuationBaseDate()} starts, from the message's start.
     */
    public static final int VALUATION_BASE_DATE_OFFSET = 400;

    /**
     * Where {@link #todayCleanPrice()} starts, from the message's start.
     */
    public static final int TODAY_CLEAN_PRICE_OFFSET = 408;

    /**
     * The decimal places of {@link #todayCleanPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TODAY_CLEAN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #todayPrice()} starts, from the message's start.
     */
    public static final int TODAY_PRICE_OFFSET = 424;

    /**
     * The decimal places of {@link #todayPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TODAY_PRICE_DECIMALS = 6;

    /**
     * Where {@link #todayWeight()} starts, from the message's start.
     */
    public static final int TODAY_WEIGHT_OFFSET = 440;

    /**
     * The decimal places of {@link #todayWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TODAY_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #todayYtmMarketValue()} starts, from the message's start.
     */
    public static final int TODAY_YTM_MARKET_VALUE_OFFSET = 453;

    /**
     * The decimal places of {@link #todayYtmMarketValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TODAY_YTM_MARKET_VALUE_DECIMALS = 6;

    /**
     * Where {@link #todayBondAccruedInterest()} starts, from the message's start.
     */
    public static final int TODAY_BOND_ACCRUED_INTEREST_OFFSET = 466;

    /**
     * The decimal places of {@link #todayBondAccruedInterest()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TODAY_BOND_ACCRUED_INTEREST_DECIMALS = 6;

    /**
     * Where {@link #todayOccurrenceCash()} starts, from the message's start.
     */
    public static final int TODAY_OCCURRENCE_CASH_OFFSET = 482;

    /**
     * The decimal places of {@link #todayOccurrenceCash()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TODAY_OCCURRENCE_CASH_DECIMALS = 6;

    /**
     * Where {@link #todayDuration()} starts, from the message's start.
     */
    public static final int TODAY_DURATION_OFFSET = 508;

    /**
     * The decimal places of {@link #todayDuration()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TODAY_DURATION_DECIMALS = 6;

    /**
     * Where {@link #todayConvexity()} starts, from the message's start.
     */
    public static final int TODAY_CONVEXITY_OFFSET = 525;

    /**
     * The decimal places of {@link #todayConvexity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TODAY_CONVEXITY_DECIMALS = 6;

    /**
     * Where {@link #lastValuationBaseDate()} starts, from the message's start.
     */
    public static final int LAST_VALUATION_BASE_DATE_OFFSET = 542;

    /**
     * Where {@link #previousDayCleanPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_CLEAN_PRICE_OFFSET = 550;

    /**
     * The decimal places of {@link #previousDayCleanPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAY_CLEAN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #previousDayPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_PRICE_OFFSET = 566;

    /**
     * The decimal places of {@link #previousDayPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAY_PRICE_DECIMALS = 6;

    /**
     * Where {@link #previousDayWeight()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_WEIGHT_OFFSET = 582;

    /**
     * The decimal places of {@link #previousDayWeight()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAY_WEIGHT_DECIMALS = 6;

    /**
     * Where {@link #previousDayYtmMarketValue()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_YTM_MARKET_VALUE_OFFSET = 595;

    /**
     * The decimal places of {@link #previousDayYtmMarketValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAY_YTM_MARKET_VALUE_DECIMALS = 6;

    /**
     * Where {@link #previousDayBondAccruedInterest()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_BOND_ACCRUED_INTEREST_OFFSET = 608;

    /**
     * The decimal places of {@link #previousDayBondAccruedInterest()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAY_BOND_ACCRUED_INTEREST_DECIMALS = 6;

    /**
     * Where {@link #previousDayOccurrenceCash()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_OCCURRENCE_CASH_OFFSET = 624;

    /**
     * The decimal places of {@link #previousDayOccurrenceCash()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAY_OCCURRENCE_CASH_DECIMALS = 6;

    /**
     * Where {@link #previousDayDuration()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_DURATION_OFFSET = 650;

    /**
     * The decimal places of {@link #previousDayDuration()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAY_DURATION_DECIMALS = 6;

    /**
     * Where {@link #previousDayConvexity()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_CONVEXITY_OFFSET = 667;

    /**
     * The decimal places of {@link #previousDayConvexity()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAY_CONVEXITY_DECIMALS = 6;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 684;

    private final TextView indexCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView indexNameView = new TextView(80, (byte) ' ', false, true);

    private final TextView indexNameInEnView = new TextView(80, (byte) ' ', false, true);

    private final TextView issueIsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView issueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView issuerNameView = new TextView(80, (byte) ' ', false, true);

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView creditGradeView = new TextView(4, (byte) ' ', false, true);

    private final TextView sectorClassView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KrxUsTreasuryBond10YIndexConstituentMessage() {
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
     * Sequence Number.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sequenceNumber() {
        return Codec.getDigits(buffer, offset + SEQUENCE_NUMBER_OFFSET, 11);
    }

    /**
     * Date. YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long date() {
        return Codec.getClock(buffer, offset + DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * ISIN code of the index: KRD020020JY7.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexCode() {
        return indexCodeView.wrap(buffer, offset + INDEX_CODE_OFFSET);
    }

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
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
     * Index Name: KRX U.S. Treasury Bond 10Y Index.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexName() {
        return indexNameView.wrap(buffer, offset + INDEX_NAME_OFFSET);
    }

    /**
     * Index Name in EN: KRX U.S. Treasury Bond 10Y Index.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexNameInEn() {
        return indexNameInEnView.wrap(buffer, offset + INDEX_NAME_IN_EN_OFFSET);
    }

    /**
     * Issue ISIN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueIsin() {
        return issueIsinView.wrap(buffer, offset + ISSUE_ISIN_OFFSET);
    }

    /**
     * Issue Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueName() {
        return issueNameView.wrap(buffer, offset + ISSUE_NAME_OFFSET);
    }

    /**
     * Issuer Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuerName() {
        return issuerNameView.wrap(buffer, offset + ISSUER_NAME_OFFSET);
    }

    /**
     * Issue Date. YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long issueDate() {
        return Codec.getClock(buffer, offset + ISSUE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Maturity Date. YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long maturityDate() {
        return Codec.getClock(buffer, offset + MATURITY_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Remaining Expiration. Unit: year.
     *
     * @return the raw integer, the value times ten to the power of REMAINING_EXPIRATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long remainingExpiration() {
        return Codec.getTextDecimal(buffer, offset + REMAINING_EXPIRATION_OFFSET, 22, 8, true);
    }

    /**
     * Face Yield. Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of FACE_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long faceYield() {
        return Codec.getTextDecimal(buffer, offset + FACE_YIELD_OFFSET, 14, 5, true);
    }

    /**
     * Interest Calculation Cycle.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long interestCalculationCycle() {
        return Codec.getDigits(buffer, offset + INTEREST_CALCULATION_CYCLE_OFFSET, 4);
    }

    /**
     * Currency Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyCode() {
        return currencyCodeView.wrap(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Currency Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Credit Grade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditGrade() {
        return creditGradeView.wrap(buffer, offset + CREDIT_GRADE_OFFSET);
    }

    /**
     * Credit Grade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditGradeRaw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_GRADE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Sector Class.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sectorClass() {
        return sectorClassView.wrap(buffer, offset + SECTOR_CLASS_OFFSET);
    }

    /**
     * Sector Class.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sectorClassRaw() {
        return Codec.getLongBE(buffer, offset + SECTOR_CLASS_OFFSET);
    }

    /**
     * Valuation Base Date. YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long valuationBaseDate() {
        return Codec.getClock(buffer, offset + VALUATION_BASE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Today Clean Price.
     *
     * @return the raw integer, the value times ten to the power of TODAY_CLEAN_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long todayCleanPrice() {
        return Codec.getTextDecimal(buffer, offset + TODAY_CLEAN_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Today Price.
     *
     * @return the raw integer, the value times ten to the power of TODAY_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long todayPrice() {
        return Codec.getTextDecimal(buffer, offset + TODAY_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Today Weight.
     *
     * @return the raw integer, the value times ten to the power of TODAY_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long todayWeight() {
        return Codec.getTextDecimal(buffer, offset + TODAY_WEIGHT_OFFSET, 13, 6, true);
    }

    /**
     * Today YTM Market Value. Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of TODAY_YTM_MARKET_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long todayYtmMarketValue() {
        return Codec.getTextDecimal(buffer, offset + TODAY_YTM_MARKET_VALUE_OFFSET, 13, 6, true);
    }

    /**
     * Today Bond Accrued Interest.
     *
     * @return the raw integer, the value times ten to the power of TODAY_BOND_ACCRUED_INTEREST_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long todayBondAccruedInterest() {
        return Codec.getTextDecimal(buffer, offset + TODAY_BOND_ACCRUED_INTEREST_OFFSET, 16, 6, true);
    }

    /**
     * Today Occurrence Cash.
     *
     * @return the raw integer, the value times ten to the power of TODAY_OCCURRENCE_CASH_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long todayOccurrenceCash() {
        return Codec.getTextDecimal(buffer, offset + TODAY_OCCURRENCE_CASH_OFFSET, 26, 6, true);
    }

    /**
     * Today Duration.
     *
     * @return the raw integer, the value times ten to the power of TODAY_DURATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long todayDuration() {
        return Codec.getTextDecimal(buffer, offset + TODAY_DURATION_OFFSET, 17, 6, true);
    }

    /**
     * Today Convexity.
     *
     * @return the raw integer, the value times ten to the power of TODAY_CONVEXITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long todayConvexity() {
        return Codec.getTextDecimal(buffer, offset + TODAY_CONVEXITY_OFFSET, 17, 6, true);
    }

    /**
     * Last Valuation Base Date. YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lastValuationBaseDate() {
        return Codec.getClock(buffer, offset + LAST_VALUATION_BASE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Previous Day Clean Price.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAY_CLEAN_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDayCleanPrice() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAY_CLEAN_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Previous Day Price.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAY_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDayPrice() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAY_PRICE_OFFSET, 16, 6, true);
    }

    /**
     * Previous Day Weight.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAY_WEIGHT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDayWeight() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAY_WEIGHT_OFFSET, 13, 6, true);
    }

    /**
     * Previous Day YTM Market Value. Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAY_YTM_MARKET_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDayYtmMarketValue() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAY_YTM_MARKET_VALUE_OFFSET, 13, 6, true);
    }

    /**
     * Previous Day Bond Accrued Interest.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAY_BOND_ACCRUED_INTEREST_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDayBondAccruedInterest() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAY_BOND_ACCRUED_INTEREST_OFFSET, 16, 6, true);
    }

    /**
     * Previous Day Occurrence Cash.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAY_OCCURRENCE_CASH_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDayOccurrenceCash() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAY_OCCURRENCE_CASH_OFFSET, 26, 6, true);
    }

    /**
     * Previous Day Duration.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAY_DURATION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDayDuration() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAY_DURATION_OFFSET, 17, 6, true);
    }

    /**
     * Previous Day Convexity.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAY_CONVEXITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long previousDayConvexity() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAY_CONVEXITY_OFFSET, 17, 6, true);
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=");
        Codec.appendText(builder, buffer, offset + SEQUENCE_NUMBER_OFFSET, 11);
        builder.append(", date=");
        Codec.appendText(builder, buffer, offset + DATE_OFFSET, 8);
        builder.append(", indexCode=").append(indexCode());
        builder.append(", indexId=").append(indexId());
        builder.append(", indexName=").append(indexName());
        builder.append(", indexNameInEn=").append(indexNameInEn());
        builder.append(", issueIsin=").append(issueIsin());
        builder.append(", issueName=").append(issueName());
        builder.append(", issuerName=").append(issuerName());
        builder.append(", issueDate=");
        Codec.appendText(builder, buffer, offset + ISSUE_DATE_OFFSET, 8);
        builder.append(", maturityDate=");
        Codec.appendText(builder, buffer, offset + MATURITY_DATE_OFFSET, 8);
        builder.append(", remainingExpiration=");
        Codec.appendText(builder, buffer, offset + REMAINING_EXPIRATION_OFFSET, 22);
        builder.append(", faceYield=");
        Codec.appendText(builder, buffer, offset + FACE_YIELD_OFFSET, 14);
        builder.append(", interestCalculationCycle=");
        Codec.appendText(builder, buffer, offset + INTEREST_CALCULATION_CYCLE_OFFSET, 4);
        builder.append(", currencyCode=").append(currencyCode());
        builder.append(", creditGrade=").append(creditGrade());
        builder.append(", sectorClass=").append(sectorClass());
        builder.append(", valuationBaseDate=");
        Codec.appendText(builder, buffer, offset + VALUATION_BASE_DATE_OFFSET, 8);
        builder.append(", todayCleanPrice=");
        Codec.appendText(builder, buffer, offset + TODAY_CLEAN_PRICE_OFFSET, 16);
        builder.append(", todayPrice=");
        Codec.appendText(builder, buffer, offset + TODAY_PRICE_OFFSET, 16);
        builder.append(", todayWeight=");
        Codec.appendText(builder, buffer, offset + TODAY_WEIGHT_OFFSET, 13);
        builder.append(", todayYtmMarketValue=");
        Codec.appendText(builder, buffer, offset + TODAY_YTM_MARKET_VALUE_OFFSET, 13);
        builder.append(", todayBondAccruedInterest=");
        Codec.appendText(builder, buffer, offset + TODAY_BOND_ACCRUED_INTEREST_OFFSET, 16);
        builder.append(", todayOccurrenceCash=");
        Codec.appendText(builder, buffer, offset + TODAY_OCCURRENCE_CASH_OFFSET, 26);
        builder.append(", todayDuration=");
        Codec.appendText(builder, buffer, offset + TODAY_DURATION_OFFSET, 17);
        builder.append(", todayConvexity=");
        Codec.appendText(builder, buffer, offset + TODAY_CONVEXITY_OFFSET, 17);
        builder.append(", lastValuationBaseDate=");
        Codec.appendText(builder, buffer, offset + LAST_VALUATION_BASE_DATE_OFFSET, 8);
        builder.append(", previousDayCleanPrice=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAY_CLEAN_PRICE_OFFSET, 16);
        builder.append(", previousDayPrice=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAY_PRICE_OFFSET, 16);
        builder.append(", previousDayWeight=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAY_WEIGHT_OFFSET, 13);
        builder.append(", previousDayYtmMarketValue=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAY_YTM_MARKET_VALUE_OFFSET, 13);
        builder.append(", previousDayBondAccruedInterest=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAY_BOND_ACCRUED_INTEREST_OFFSET, 16);
        builder.append(", previousDayOccurrenceCash=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAY_OCCURRENCE_CASH_OFFSET, 26);
        builder.append(", previousDayDuration=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAY_DURATION_OFFSET, 17);
        builder.append(", previousDayConvexity=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAY_CONVEXITY_OFFSET, 17);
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
