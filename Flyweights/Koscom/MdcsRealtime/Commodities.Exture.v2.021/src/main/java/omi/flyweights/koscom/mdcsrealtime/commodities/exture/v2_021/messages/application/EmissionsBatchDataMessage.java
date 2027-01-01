package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.RandomEndTriggerCode;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.TradingHalt;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.YesterdaysClosingPriceTypeCode;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.TextView;

/**
 * Represents the EmissionsBatchDataMessage message from the Commodities protocol.
 *
 * <p>
 * Emissions Batch Data. Per-issue reference data dumped at start-of-day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EmissionsBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Emissions Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 410;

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
     * Where {@link #abbreviatedIssueCode()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_CODE_OFFSET = 40;

    /**
     * Where {@link #issueName()} starts, from the message's start.
     */
    public static final int ISSUE_NAME_OFFSET = 49;

    /**
     * Where {@link #abbreviatedIssueName()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_OFFSET = 129;

    /**
     * Where {@link #englishIssueName()} starts, from the message's start.
     */
    public static final int ENGLISH_ISSUE_NAME_OFFSET = 169;

    /**
     * Where {@link #abbreviatedIssueNameInEn()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_IN_EN_OFFSET = 249;

    /**
     * Where {@link #marketOperationProductId()} starts, from the message's start.
     */
    public static final int MARKET_OPERATION_PRODUCT_ID_OFFSET = 289;

    /**
     * Where {@link #securityGroupId()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_ID_OFFSET = 292;

    /**
     * Where {@link #listingDate()} starts, from the message's start.
     */
    public static final int LISTING_DATE_OFFSET = 294;

    /**
     * Where {@link #delistingDate()} starts, from the message's start.
     */
    public static final int DELISTING_DATE_OFFSET = 302;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 310;

    /**
     * Where {@link #upperLimitPrice()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_PRICE_OFFSET = 313;

    /**
     * Where {@link #lowerLimitPrice()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_PRICE_OFFSET = 324;

    /**
     * Where {@link #basePrice()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OFFSET = 335;

    /**
     * Where {@link #randomEndTriggerCode()} starts, from the message's start.
     */
    public static final int RANDOM_END_TRIGGER_CODE_OFFSET = 346;

    /**
     * Where {@link #tradingHalt()} starts, from the message's start.
     */
    public static final int TRADING_HALT_OFFSET = 347;

    /**
     * Where {@link #unitOfVolumeInMainBoard()} starts, from the message's start.
     */
    public static final int UNIT_OF_VOLUME_IN_MAIN_BOARD_OFFSET = 348;

    /**
     * Where {@link #yesterdaysClosingPrice()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_OFFSET = 359;

    /**
     * Where {@link #yesterdaysClosingPriceTypeCode()} starts, from the message's start.
     */
    public static final int YESTERDAYS_CLOSING_PRICE_TYPE_CODE_OFFSET = 370;

    /**
     * Where {@link #substitutePriceOfSecurities()} starts, from the message's start.
     */
    public static final int SUBSTITUTE_PRICE_OF_SECURITIES_OFFSET = 371;

    /**
     * Where {@link #appraisalRatioOfSubstitutePrice()} starts, from the message's start.
     */
    public static final int APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_OFFSET = 382;

    /**
     * The decimal places of {@link #appraisalRatioOfSubstitutePrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #aRepresentativeIssueToCalculateBasePrice()} starts, from the message's start.
     */
    public static final int A_REPRESENTATIVE_ISSUE_TO_CALCULATE_BASE_PRICE_OFFSET = 395;

    /**
     * Where {@link #allowanceOffsetTypeCode()} starts, from the message's start.
     */
    public static final int ALLOWANCE_OFFSET_TYPE_CODE_OFFSET = 407;

    /**
     * Where {@link #anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice()} starts, from the message's start.
     */
    public static final int AN_ISSUE_OF_WHICH_BASE_PRICE_IS_SETTLED_WITH_A_TODAYS_SINGLE_PRICE_OFFSET = 408;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 409;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView abbreviatedIssueCodeView = new TextView(9, (byte) ' ', false, true);

    private final TextView issueNameView = new TextView(80, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView englishIssueNameView = new TextView(80, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameInEnView = new TextView(40, (byte) ' ', false, true);

    private final TextView marketOperationProductIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView securityGroupIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView upperLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView lowerLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView basePriceView = new TextView(11, (byte) '0', true, false);

    private final TextView yesterdaysClosingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView substitutePriceOfSecuritiesView = new TextView(11, (byte) '0', true, false);

    private final TextView aRepresentativeIssueToCalculateBasePriceView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EmissionsBatchDataMessage() {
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
     * English Issue Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView englishIssueName() {
        return englishIssueNameView.wrap(buffer, offset + ENGLISH_ISSUE_NAME_OFFSET);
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
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroupId() {
        return securityGroupIdView.wrap(buffer, offset + SECURITY_GROUP_ID_OFFSET);
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupIdRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_ID_OFFSET) & 0xFFFFL);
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
     * Delisting date for Issues (Spot: the next of a last trading date, Derv: the last payment date).
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long delistingDate() {
        return Codec.getClock(buffer, offset + DELISTING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Index Derivatives, Equities Derivatives, Bonds Derivatives etc.).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId() {
        return marketIdView.wrap(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Index Derivatives, Equities Derivatives, Bonds Derivatives etc.).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * A price adding up the price limit to the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperLimitPrice() {
        return upperLimitPriceView.wrap(buffer, offset + UPPER_LIMIT_PRICE_OFFSET);
    }

    /**
     * A price subtracting the price limit from the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerLimitPrice() {
        return lowerLimitPriceView.wrap(buffer, offset + LOWER_LIMIT_PRICE_OFFSET);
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
     * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
     *
     * @return the value, or null when the protocol declares none for {@link #randomEndTriggerCodeRaw()}
     */
    public RandomEndTriggerCode randomEndTriggerCode() {
        return RandomEndTriggerCode.get(randomEndTriggerCodeRaw());
    }

    /**
     * In case of trigger and conditional trigger(2) of random end in single price session, random end will be triggered if price requirements defined in the random end rules are met. ##Code Values## 0: No t.
     *
     * @return the value as it was sent
     */
    public char randomEndTriggerCodeRaw() {
        return (char) (buffer.getByte(offset + RANDOM_END_TRIGGER_CODE_OFFSET) & 0xFF);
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
     * Unit of Volume in Main Board.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long unitOfVolumeInMainBoard() {
        return Codec.getDigits(buffer, offset + UNIT_OF_VOLUME_IN_MAIN_BOARD_OFFSET, 11);
    }

    /**
     * Yesterday's Closing Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView yesterdaysClosingPrice() {
        return yesterdaysClosingPriceView.wrap(buffer, offset + YESTERDAYS_CLOSING_PRICE_OFFSET);
    }

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the value, or null when the protocol declares none for {@link #yesterdaysClosingPriceTypeCodeRaw()}
     */
    public YesterdaysClosingPriceTypeCode yesterdaysClosingPriceTypeCode() {
        return YesterdaysClosingPriceTypeCode.get(yesterdaysClosingPriceTypeCodeRaw());
    }

    /**
     * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the value as it was sent
     */
    public char yesterdaysClosingPriceTypeCodeRaw() {
        return (char) (buffer.getByte(offset + YESTERDAYS_CLOSING_PRICE_TYPE_CODE_OFFSET) & 0xFF);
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
     * Appraisal ratio of substitute price.
     *
     * @return the raw integer, the value times ten to the power of APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long appraisalRatioOfSubstitutePrice() {
        return Codec.getTextDecimal(buffer, offset + APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_OFFSET, 13, 6, true);
    }

    /**
     * A Representative Issue to Calculate Base Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aRepresentativeIssueToCalculateBasePrice() {
        return aRepresentativeIssueToCalculateBasePriceView.wrap(buffer, offset + A_REPRESENTATIVE_ISSUE_TO_CALCULATE_BASE_PRICE_OFFSET);
    }

    /**
     * Allowance Offset Type Code.
     *
     * @return the character
     */
    public char allowanceOffsetTypeCode() {
        return (char) (buffer.getByte(offset + ALLOWANCE_OFFSET_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Y/N to an Issue of which base price is settled with a today's single price.
     *
     * @return the value, or null when the protocol declares none for {@link #anIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw()}
     */
    public AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice() {
        return AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.get(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw());
    }

    /**
     * Y/N to an Issue of which base price is settled with a today's single price.
     *
     * @return the value as it was sent
     */
    public char anIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw() {
        return (char) (buffer.getByte(offset + AN_ISSUE_OF_WHICH_BASE_PRICE_IS_SETTLED_WITH_A_TODAYS_SINGLE_PRICE_OFFSET) & 0xFF);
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
        builder.append(", abbreviatedIssueCode=").append(abbreviatedIssueCode());
        builder.append(", issueName=").append(issueName());
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        builder.append(", englishIssueName=").append(englishIssueName());
        builder.append(", abbreviatedIssueNameInEn=").append(abbreviatedIssueNameInEn());
        builder.append(", marketOperationProductId=").append(marketOperationProductId());
        builder.append(", securityGroupId=").append(securityGroupId());
        builder.append(", listingDate=");
        Codec.appendText(builder, buffer, offset + LISTING_DATE_OFFSET, 8);
        builder.append(", delistingDate=");
        Codec.appendText(builder, buffer, offset + DELISTING_DATE_OFFSET, 8);
        builder.append(", marketId=").append(marketId());
        builder.append(", upperLimitPrice=").append(upperLimitPrice());
        builder.append(", lowerLimitPrice=").append(lowerLimitPrice());
        builder.append(", basePrice=").append(basePrice());
        RandomEndTriggerCode randomEndTriggerCode = randomEndTriggerCode();
        if (randomEndTriggerCode == null) {
            builder.append(", randomEndTriggerCode=").append(randomEndTriggerCodeRaw());
        }
        else {
            builder.append(", randomEndTriggerCode=").append(randomEndTriggerCode.name());
        }
        TradingHalt tradingHalt = tradingHalt();
        if (tradingHalt == null) {
            builder.append(", tradingHalt=").append(tradingHaltRaw());
        }
        else {
            builder.append(", tradingHalt=").append(tradingHalt.name());
        }
        builder.append(", unitOfVolumeInMainBoard=");
        Codec.appendText(builder, buffer, offset + UNIT_OF_VOLUME_IN_MAIN_BOARD_OFFSET, 11);
        builder.append(", yesterdaysClosingPrice=").append(yesterdaysClosingPrice());
        YesterdaysClosingPriceTypeCode yesterdaysClosingPriceTypeCode = yesterdaysClosingPriceTypeCode();
        if (yesterdaysClosingPriceTypeCode == null) {
            builder.append(", yesterdaysClosingPriceTypeCode=").append(yesterdaysClosingPriceTypeCodeRaw());
        }
        else {
            builder.append(", yesterdaysClosingPriceTypeCode=").append(yesterdaysClosingPriceTypeCode.name());
        }
        builder.append(", substitutePriceOfSecurities=").append(substitutePriceOfSecurities());
        builder.append(", appraisalRatioOfSubstitutePrice=");
        Codec.appendText(builder, buffer, offset + APPRAISAL_RATIO_OF_SUBSTITUTE_PRICE_OFFSET, 13);
        builder.append(", aRepresentativeIssueToCalculateBasePrice=").append(aRepresentativeIssueToCalculateBasePrice());
        builder.append(", allowanceOffsetTypeCode=").append(allowanceOffsetTypeCode());
        AnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice = anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice();
        if (anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice == null) {
            builder.append(", anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice=").append(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw());
        }
        else {
            builder.append(", anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice=").append(anIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.name());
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
