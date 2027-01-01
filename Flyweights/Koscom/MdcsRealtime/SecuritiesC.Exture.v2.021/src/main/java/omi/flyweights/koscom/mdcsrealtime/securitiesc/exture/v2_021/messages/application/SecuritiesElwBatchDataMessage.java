package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.ElwRightsTypeCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.OptionRightsTypeCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.PaymentMethods;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.RightsExecutionTypeCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesElwBatchDataMessage message from the SecuritiesC protocol.
 *
 * <p>
 * ELW Batch Data. Per-issue reference data for Equity Linked Warrants.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesElwBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Elw Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 925;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 20;

    /**
     * Where {@link #nameOfIssuer()} starts, from the message's start.
     */
    public static final int NAME_OF_ISSUER_OFFSET = 26;

    /**
     * Where {@link #englishNameOfIssuer()} starts, from the message's start.
     */
    public static final int ENGLISH_NAME_OF_ISSUER_OFFSET = 106;

    /**
     * Where {@link #numbersOfIssuer()} starts, from the message's start.
     */
    public static final int NUMBERS_OF_ISSUER_OFFSET = 186;

    /**
     * Where {@link #marketId1ForUnderlyingAssetsIndices()} starts, from the message's start.
     */
    public static final int MARKET_ID_1_FOR_UNDERLYING_ASSETS_INDICES_OFFSET = 191;

    /**
     * Where {@link #marketId2ForUnderlyingAssetsIndices()} starts, from the message's start.
     */
    public static final int MARKET_ID_2_FOR_UNDERLYING_ASSETS_INDICES_OFFSET = 194;

    /**
     * Where {@link #marketId3ForUnderlyingAssetsIndices()} starts, from the message's start.
     */
    public static final int MARKET_ID_3_FOR_UNDERLYING_ASSETS_INDICES_OFFSET = 197;

    /**
     * Where {@link #marketId4ForUnderlyingAssetsIndices()} starts, from the message's start.
     */
    public static final int MARKET_ID_4_FOR_UNDERLYING_ASSETS_INDICES_OFFSET = 200;

    /**
     * Where {@link #marketId5ForUnderlyingAssetsIndices()} starts, from the message's start.
     */
    public static final int MARKET_ID_5_FOR_UNDERLYING_ASSETS_INDICES_OFFSET = 203;

    /**
     * Where {@link #underlyingAssetTypeCode1()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_TYPE_CODE_1_OFFSET = 206;

    /**
     * Where {@link #underlyingAssetTypeCode2()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_TYPE_CODE_2_OFFSET = 218;

    /**
     * Where {@link #underlyingAssetTypeCode3()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_TYPE_CODE_3_OFFSET = 230;

    /**
     * Where {@link #underlyingAssetTypeCode4()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_TYPE_CODE_4_OFFSET = 242;

    /**
     * Where {@link #underlyingAssetTypeCode5()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_TYPE_CODE_5_OFFSET = 254;

    /**
     * Where {@link #underlyingAssetCompositionRatio1()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_1_OFFSET = 266;

    /**
     * The decimal places of {@link #underlyingAssetCompositionRatio1()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_1_DECIMALS = 6;

    /**
     * Where {@link #underlyingAssetCompositionRatio2()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_2_OFFSET = 279;

    /**
     * The decimal places of {@link #underlyingAssetCompositionRatio2()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_2_DECIMALS = 6;

    /**
     * Where {@link #underlyingAssetCompositionRatio3()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_3_OFFSET = 292;

    /**
     * The decimal places of {@link #underlyingAssetCompositionRatio3()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_3_DECIMALS = 6;

    /**
     * Where {@link #underlyingAssetCompositionRatio4()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_4_OFFSET = 305;

    /**
     * The decimal places of {@link #underlyingAssetCompositionRatio4()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_4_DECIMALS = 6;

    /**
     * Where {@link #underlyingAssetCompositionRatio5()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_5_OFFSET = 318;

    /**
     * The decimal places of {@link #underlyingAssetCompositionRatio5()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_ASSET_COMPOSITION_RATIO_5_DECIMALS = 6;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 331;

    /**
     * Where {@link #optionRightsTypeCode()} starts, from the message's start.
     */
    public static final int OPTION_RIGHTS_TYPE_CODE_OFFSET = 337;

    /**
     * Where {@link #rightsExecutionTypeCode()} starts, from the message's start.
     */
    public static final int RIGHTS_EXECUTION_TYPE_CODE_OFFSET = 338;

    /**
     * Where {@link #paymentMethods()} starts, from the message's start.
     */
    public static final int PAYMENT_METHODS_OFFSET = 339;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 340;

    /**
     * Where {@link #elwPaymentDate()} starts, from the message's start.
     */
    public static final int ELW_PAYMENT_DATE_OFFSET = 348;

    /**
     * Where {@link #basePriceOfUnderlyingAsset()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OF_UNDERLYING_ASSET_OFFSET = 356;

    /**
     * The decimal places of {@link #basePriceOfUnderlyingAsset()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BASE_PRICE_OF_UNDERLYING_ASSET_DECIMALS = 3;

    /**
     * Where {@link #detailsOfRights()} starts, from the message's start.
     */
    public static final int DETAILS_OF_RIGHTS_OFFSET = 369;

    /**
     * Where {@link #elwConversionRate()} starts, from the message's start.
     */
    public static final int ELW_CONVERSION_RATE_OFFSET = 569;

    /**
     * The decimal places of {@link #elwConversionRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ELW_CONVERSION_RATE_DECIMALS = 6;

    /**
     * Where {@link #elwGuaranteedRateForPriceIncreases()} starts, from the message's start.
     */
    public static final int ELW_GUARANTEED_RATE_FOR_PRICE_INCREASES_OFFSET = 582;

    /**
     * The decimal places of {@link #elwGuaranteedRateForPriceIncreases()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ELW_GUARANTEED_RATE_FOR_PRICE_INCREASES_DECIMALS = 2;

    /**
     * Where {@link #elwGuaranteedRateForPriceDecreases()} starts, from the message's start.
     */
    public static final int ELW_GUARANTEED_RATE_FOR_PRICE_DECREASES_OFFSET = 592;

    /**
     * The decimal places of {@link #elwGuaranteedRateForPriceDecreases()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ELW_GUARANTEED_RATE_FOR_PRICE_DECREASES_DECIMALS = 2;

    /**
     * Where {@link #elwFixedPayment()} starts, from the message's start.
     */
    public static final int ELW_FIXED_PAYMENT_OFFSET = 602;

    /**
     * The decimal places of {@link #elwFixedPayment()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ELW_FIXED_PAYMENT_DECIMALS = 3;

    /**
     * Where {@link #elwPaymentAgent()} starts, from the message's start.
     */
    public static final int ELW_PAYMENT_AGENT_OFFSET = 624;

    /**
     * Where {@link #calculationMethodsOfAppraisedPriceAtMaturity()} starts, from the message's start.
     */
    public static final int CALCULATION_METHODS_OF_APPRAISED_PRICE_AT_MATURITY_OFFSET = 704;

    /**
     * Where {@link #elwRightsTypeCode()} starts, from the message's start.
     */
    public static final int ELW_RIGHTS_TYPE_CODE_OFFSET = 904;

    /**
     * Where {@link #elwLpHoldingQuantity()} starts, from the message's start.
     */
    public static final int ELW_LP_HOLDING_QUANTITY_OFFSET = 905;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 924;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView nameOfIssuerView = new TextView(80, (byte) ' ', false, true);

    private final TextView englishNameOfIssuerView = new TextView(80, (byte) ' ', false, true);

    private final TextView numbersOfIssuerView = new TextView(5, (byte) ' ', false, true);

    private final TextView marketId1ForUnderlyingAssetsIndicesView = new TextView(3, (byte) ' ', false, true);

    private final TextView marketId2ForUnderlyingAssetsIndicesView = new TextView(3, (byte) ' ', false, true);

    private final TextView marketId3ForUnderlyingAssetsIndicesView = new TextView(3, (byte) ' ', false, true);

    private final TextView marketId4ForUnderlyingAssetsIndicesView = new TextView(3, (byte) ' ', false, true);

    private final TextView marketId5ForUnderlyingAssetsIndicesView = new TextView(3, (byte) ' ', false, true);

    private final TextView underlyingAssetTypeCode1View = new TextView(12, (byte) ' ', false, true);

    private final TextView underlyingAssetTypeCode2View = new TextView(12, (byte) ' ', false, true);

    private final TextView underlyingAssetTypeCode3View = new TextView(12, (byte) ' ', false, true);

    private final TextView underlyingAssetTypeCode4View = new TextView(12, (byte) ' ', false, true);

    private final TextView underlyingAssetTypeCode5View = new TextView(12, (byte) ' ', false, true);

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView detailsOfRightsView = new TextView(200, (byte) ' ', false, true);

    private final TextView elwPaymentAgentView = new TextView(80, (byte) ' ', false, true);

    private final TextView calculationMethodsOfAppraisedPriceAtMaturityView = new TextView(200, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesElwBatchDataMessage() {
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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * Name of issuer such as institutions, exchanges and members.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameOfIssuer() {
        return nameOfIssuerView.wrap(buffer, offset + NAME_OF_ISSUER_OFFSET);
    }

    /**
     * English name of issuer such as institutions, exchanges and members.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView englishNameOfIssuer() {
        return englishNameOfIssuerView.wrap(buffer, offset + ENGLISH_NAME_OF_ISSUER_OFFSET);
    }

    /**
     * Numbers of issuer such as institutions, exchanges and members.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numbersOfIssuer() {
        return numbersOfIssuerView.wrap(buffer, offset + NUMBERS_OF_ISSUER_OFFSET);
    }

    /**
     * Numbers of issuer such as institutions, exchanges and members.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numbersOfIssuerRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBERS_OF_ISSUER_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId1ForUnderlyingAssetsIndices() {
        return marketId1ForUnderlyingAssetsIndicesView.wrap(buffer, offset + MARKET_ID_1_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketId1ForUnderlyingAssetsIndicesRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_ID_1_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId2ForUnderlyingAssetsIndices() {
        return marketId2ForUnderlyingAssetsIndicesView.wrap(buffer, offset + MARKET_ID_2_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketId2ForUnderlyingAssetsIndicesRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_ID_2_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId3ForUnderlyingAssetsIndices() {
        return marketId3ForUnderlyingAssetsIndicesView.wrap(buffer, offset + MARKET_ID_3_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketId3ForUnderlyingAssetsIndicesRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_ID_3_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId4ForUnderlyingAssetsIndices() {
        return marketId4ForUnderlyingAssetsIndicesView.wrap(buffer, offset + MARKET_ID_4_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketId4ForUnderlyingAssetsIndicesRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_ID_4_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId5ForUnderlyingAssetsIndices() {
        return marketId5ForUnderlyingAssetsIndicesView.wrap(buffer, offset + MARKET_ID_5_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Market ID (KOSPI, KOSDAQ, Stock Market Index Derivatives, Equities Derivatives and Bond Derivatives).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketId5ForUnderlyingAssetsIndicesRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_ID_5_FOR_UNDERLYING_ASSETS_INDICES_OFFSET);
    }

    /**
     * Underlying Asset Type Code 1.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetTypeCode1() {
        return underlyingAssetTypeCode1View.wrap(buffer, offset + UNDERLYING_ASSET_TYPE_CODE_1_OFFSET);
    }

    /**
     * Underlying Asset Type Code 2.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetTypeCode2() {
        return underlyingAssetTypeCode2View.wrap(buffer, offset + UNDERLYING_ASSET_TYPE_CODE_2_OFFSET);
    }

    /**
     * Underlying Asset Type Code 3.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetTypeCode3() {
        return underlyingAssetTypeCode3View.wrap(buffer, offset + UNDERLYING_ASSET_TYPE_CODE_3_OFFSET);
    }

    /**
     * Underlying Asset Type Code 4.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetTypeCode4() {
        return underlyingAssetTypeCode4View.wrap(buffer, offset + UNDERLYING_ASSET_TYPE_CODE_4_OFFSET);
    }

    /**
     * Underlying Asset Type Code 5.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetTypeCode5() {
        return underlyingAssetTypeCode5View.wrap(buffer, offset + UNDERLYING_ASSET_TYPE_CODE_5_OFFSET);
    }

    /**
     * Underlying Asset Composition Ratio 1.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_ASSET_COMPOSITION_RATIO_1_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long underlyingAssetCompositionRatio1() {
        return Codec.getTextDecimal(buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_1_OFFSET, 13, 6, true);
    }

    /**
     * Underlying Asset Composition Ratio 2.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_ASSET_COMPOSITION_RATIO_2_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long underlyingAssetCompositionRatio2() {
        return Codec.getTextDecimal(buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_2_OFFSET, 13, 6, true);
    }

    /**
     * Underlying Asset Composition Ratio 3.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_ASSET_COMPOSITION_RATIO_3_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long underlyingAssetCompositionRatio3() {
        return Codec.getTextDecimal(buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_3_OFFSET, 13, 6, true);
    }

    /**
     * Underlying Asset Composition Ratio 4.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_ASSET_COMPOSITION_RATIO_4_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long underlyingAssetCompositionRatio4() {
        return Codec.getTextDecimal(buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_4_OFFSET, 13, 6, true);
    }

    /**
     * Underlying Asset Composition Ratio 5.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_ASSET_COMPOSITION_RATIO_5_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long underlyingAssetCompositionRatio5() {
        return Codec.getTextDecimal(buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_5_OFFSET, 13, 6, true);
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
     * (Option) Rights_Type Code C: Call P: Put.
     *
     * @return the value, or null when the protocol declares none for {@link #optionRightsTypeCodeRaw()}
     */
    public OptionRightsTypeCode optionRightsTypeCode() {
        return OptionRightsTypeCode.get(optionRightsTypeCodeRaw());
    }

    /**
     * (Option) Rights_Type Code C: Call P: Put.
     *
     * @return the value as it was sent
     */
    public char optionRightsTypeCodeRaw() {
        return (char) (buffer.getByte(offset + OPTION_RIGHTS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Rights Execution_Type Code A: American E: European Z: Others.
     *
     * @return the value, or null when the protocol declares none for {@link #rightsExecutionTypeCodeRaw()}
     */
    public RightsExecutionTypeCode rightsExecutionTypeCode() {
        return RightsExecutionTypeCode.get(rightsExecutionTypeCodeRaw());
    }

    /**
     * Rights Execution_Type Code A: American E: European Z: Others.
     *
     * @return the value as it was sent
     */
    public char rightsExecutionTypeCodeRaw() {
        return (char) (buffer.getByte(offset + RIGHTS_EXECUTION_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the value, or null when the protocol declares none for {@link #paymentMethodsRaw()}
     */
    public PaymentMethods paymentMethods() {
        return PaymentMethods.get(paymentMethodsRaw());
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the value as it was sent
     */
    public char paymentMethodsRaw() {
        return (char) (buffer.getByte(offset + PAYMENT_METHODS_OFFSET) & 0xFF);
    }

    /**
     * Last Trading Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lastTradingDate() {
        return Codec.getClock(buffer, offset + LAST_TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The date when a payment is being made due to the execution of ELW rights.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long elwPaymentDate() {
        return Codec.getClock(buffer, offset + ELW_PAYMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * A price of underlying asset which is a basis for exercise price and issue price.
     *
     * @return the raw integer, the value times ten to the power of BASE_PRICE_OF_UNDERLYING_ASSET_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long basePriceOfUnderlyingAsset() {
        return Codec.getTextDecimal(buffer, offset + BASE_PRICE_OF_UNDERLYING_ASSET_OFFSET, 13, 3, true);
    }

    /**
     * Details of Options/Warrants Rights.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView detailsOfRights() {
        return detailsOfRightsView.wrap(buffer, offset + DETAILS_OF_RIGHTS_OFFSET);
    }

    /**
     * A ratio of number of equities between ELW and underlying asset.
     *
     * @return the raw integer, the value times ten to the power of ELW_CONVERSION_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long elwConversionRate() {
        return Codec.getTextDecimal(buffer, offset + ELW_CONVERSION_RATE_OFFSET, 13, 6, true);
    }

    /**
     * A guaranteed minimum ratio of increase for underlying asset.
     *
     * @return the raw integer, the value times ten to the power of ELW_GUARANTEED_RATE_FOR_PRICE_INCREASES_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long elwGuaranteedRateForPriceIncreases() {
        return Codec.getTextDecimal(buffer, offset + ELW_GUARANTEED_RATE_FOR_PRICE_INCREASES_OFFSET, 10, 2, true);
    }

    /**
     * A guaranteed minimum ratio of decrease for underlying asset. In case of knock-out ELW, the ratio is being used to calculate a minimum payment.
     *
     * @return the raw integer, the value times ten to the power of ELW_GUARANTEED_RATE_FOR_PRICE_DECREASES_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long elwGuaranteedRateForPriceDecreases() {
        return Codec.getTextDecimal(buffer, offset + ELW_GUARANTEED_RATE_FOR_PRICE_DECREASES_OFFSET, 10, 2, true);
    }

    /**
     * An amount of payment due to an execution of ELW rights.
     *
     * @return the raw integer, the value times ten to the power of ELW_FIXED_PAYMENT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long elwFixedPayment() {
        return Codec.getTextDecimal(buffer, offset + ELW_FIXED_PAYMENT_OFFSET, 22, 3, true);
    }

    /**
     * The agent which makes a premium payment on a maturity date. (KB Bank, Yeoui-do Branch).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView elwPaymentAgent() {
        return elwPaymentAgentView.wrap(buffer, offset + ELW_PAYMENT_AGENT_OFFSET);
    }

    /**
     * A method to calculate an appraised price at maturity.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView calculationMethodsOfAppraisedPriceAtMaturity() {
        return calculationMethodsOfAppraisedPriceAtMaturityView.wrap(buffer, offset + CALCULATION_METHODS_OF_APPRAISED_PRICE_AT_MATURITY_OFFSET);
    }

    /**
     * ELW rights type code such as standard and digital. * Digital ELW: An ELW adopting digital option that makes a payment if a price exceeds certain level rather than a profit is being made depends on und.
     *
     * @return the value, or null when the protocol declares none for {@link #elwRightsTypeCodeRaw()}
     */
    public ElwRightsTypeCode elwRightsTypeCode() {
        return ElwRightsTypeCode.get(elwRightsTypeCodeRaw());
    }

    /**
     * ELW rights type code such as standard and digital. * Digital ELW: An ELW adopting digital option that makes a payment if a price exceeds certain level rather than a profit is being made depends on und.
     *
     * @return the value as it was sent
     */
    public char elwRightsTypeCodeRaw() {
        return (char) (buffer.getByte(offset + ELW_RIGHTS_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * An amount of ELW that LP accounts hold.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long elwLpHoldingQuantity() {
        return Codec.getDigits(buffer, offset + ELW_LP_HOLDING_QUANTITY_OFFSET, 15);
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
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", nameOfIssuer=").append(nameOfIssuer());
        builder.append(", englishNameOfIssuer=").append(englishNameOfIssuer());
        builder.append(", numbersOfIssuer=").append(numbersOfIssuer());
        builder.append(", marketId1ForUnderlyingAssetsIndices=").append(marketId1ForUnderlyingAssetsIndices());
        builder.append(", marketId2ForUnderlyingAssetsIndices=").append(marketId2ForUnderlyingAssetsIndices());
        builder.append(", marketId3ForUnderlyingAssetsIndices=").append(marketId3ForUnderlyingAssetsIndices());
        builder.append(", marketId4ForUnderlyingAssetsIndices=").append(marketId4ForUnderlyingAssetsIndices());
        builder.append(", marketId5ForUnderlyingAssetsIndices=").append(marketId5ForUnderlyingAssetsIndices());
        builder.append(", underlyingAssetTypeCode1=").append(underlyingAssetTypeCode1());
        builder.append(", underlyingAssetTypeCode2=").append(underlyingAssetTypeCode2());
        builder.append(", underlyingAssetTypeCode3=").append(underlyingAssetTypeCode3());
        builder.append(", underlyingAssetTypeCode4=").append(underlyingAssetTypeCode4());
        builder.append(", underlyingAssetTypeCode5=").append(underlyingAssetTypeCode5());
        builder.append(", underlyingAssetCompositionRatio1=");
        Codec.appendText(builder, buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_1_OFFSET, 13);
        builder.append(", underlyingAssetCompositionRatio2=");
        Codec.appendText(builder, buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_2_OFFSET, 13);
        builder.append(", underlyingAssetCompositionRatio3=");
        Codec.appendText(builder, buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_3_OFFSET, 13);
        builder.append(", underlyingAssetCompositionRatio4=");
        Codec.appendText(builder, buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_4_OFFSET, 13);
        builder.append(", underlyingAssetCompositionRatio5=");
        Codec.appendText(builder, buffer, offset + UNDERLYING_ASSET_COMPOSITION_RATIO_5_OFFSET, 13);
        builder.append(", indexId=").append(indexId());
        OptionRightsTypeCode optionRightsTypeCode = optionRightsTypeCode();
        if (optionRightsTypeCode == null) {
            builder.append(", optionRightsTypeCode=").append(optionRightsTypeCodeRaw());
        }
        else {
            builder.append(", optionRightsTypeCode=").append(optionRightsTypeCode.name());
        }
        RightsExecutionTypeCode rightsExecutionTypeCode = rightsExecutionTypeCode();
        if (rightsExecutionTypeCode == null) {
            builder.append(", rightsExecutionTypeCode=").append(rightsExecutionTypeCodeRaw());
        }
        else {
            builder.append(", rightsExecutionTypeCode=").append(rightsExecutionTypeCode.name());
        }
        PaymentMethods paymentMethods = paymentMethods();
        if (paymentMethods == null) {
            builder.append(", paymentMethods=").append(paymentMethodsRaw());
        }
        else {
            builder.append(", paymentMethods=").append(paymentMethods.name());
        }
        builder.append(", lastTradingDate=");
        Codec.appendText(builder, buffer, offset + LAST_TRADING_DATE_OFFSET, 8);
        builder.append(", elwPaymentDate=");
        Codec.appendText(builder, buffer, offset + ELW_PAYMENT_DATE_OFFSET, 8);
        builder.append(", basePriceOfUnderlyingAsset=");
        Codec.appendText(builder, buffer, offset + BASE_PRICE_OF_UNDERLYING_ASSET_OFFSET, 13);
        builder.append(", detailsOfRights=").append(detailsOfRights());
        builder.append(", elwConversionRate=");
        Codec.appendText(builder, buffer, offset + ELW_CONVERSION_RATE_OFFSET, 13);
        builder.append(", elwGuaranteedRateForPriceIncreases=");
        Codec.appendText(builder, buffer, offset + ELW_GUARANTEED_RATE_FOR_PRICE_INCREASES_OFFSET, 10);
        builder.append(", elwGuaranteedRateForPriceDecreases=");
        Codec.appendText(builder, buffer, offset + ELW_GUARANTEED_RATE_FOR_PRICE_DECREASES_OFFSET, 10);
        builder.append(", elwFixedPayment=");
        Codec.appendText(builder, buffer, offset + ELW_FIXED_PAYMENT_OFFSET, 22);
        builder.append(", elwPaymentAgent=").append(elwPaymentAgent());
        builder.append(", calculationMethodsOfAppraisedPriceAtMaturity=").append(calculationMethodsOfAppraisedPriceAtMaturity());
        ElwRightsTypeCode elwRightsTypeCode = elwRightsTypeCode();
        if (elwRightsTypeCode == null) {
            builder.append(", elwRightsTypeCode=").append(elwRightsTypeCodeRaw());
        }
        else {
            builder.append(", elwRightsTypeCode=").append(elwRightsTypeCode.name());
        }
        builder.append(", elwLpHoldingQuantity=");
        Codec.appendText(builder, buffer, offset + ELW_LP_HOLDING_QUANTITY_OFFSET, 15);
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
