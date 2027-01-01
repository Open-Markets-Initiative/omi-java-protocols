package omi.flyweights.euronext.optiq.streampro.sbe.v6_65.messages.application;

import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.GuaranteeIndicator;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.InstUnitExp;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.OptiqSegment;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.RepoIndicator;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.StrikeCurrencyIndicator;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.TaxCode;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.TradingCurrencyIndicator;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.TypeOfMarketAdmission;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.groups.EmmPatternRepGroupEntry;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.groups.EmmPatternRepGroupList;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Codec;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.DecodeException;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Flyweight;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Message;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.TextView;

/**
 * Represents the StandingDataMessage message from the StreamPro protocol.
 *
 * <p>
 * StandingDataMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StandingDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Standing Data Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 453;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #optiqSegment()} starts, from the message's start.
     */
    public static final int OPTIQ_SEGMENT_OFFSET = 13;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 14;

    /**
     * Where {@link #fullInstrumentName()} starts, from the message's start.
     */
    public static final int FULL_INSTRUMENT_NAME_OFFSET = 16;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 118;

    /**
     * Where {@link #instrumentTradingCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TRADING_CODE_OFFSET = 136;

    /**
     * Where {@link #instrumentGroupCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_CODE_OFFSET = 151;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 153;

    /**
     * Where {@link #priceDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OFFSET = 165;

    /**
     * Where {@link #quantityDecimals()} starts, from the message's start.
     */
    public static final int QUANTITY_DECIMALS_OFFSET = 166;

    /**
     * Where {@link #amountDecimals()} starts, from the message's start.
     */
    public static final int AMOUNT_DECIMALS_OFFSET = 167;

    /**
     * Where {@link #ratioDecimals()} starts, from the message's start.
     */
    public static final int RATIO_DECIMALS_OFFSET = 168;

    /**
     * Where {@link #cfi()} starts, from the message's start.
     */
    public static final int CFI_OFFSET = 169;

    /**
     * Where {@link #instrumentEventDate()} starts, from the message's start.
     */
    public static final int INSTRUMENT_EVENT_DATE_OFFSET = 175;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 177;

    /**
     * Where {@link #darkEligibility()} starts, from the message's start.
     */
    public static final int DARK_ELIGIBILITY_OFFSET = 185;

    /**
     * Where {@link #darkLisThreshold()} starts, from the message's start.
     */
    public static final int DARK_LIS_THRESHOLD_OFFSET = 186;

    /**
     * Where {@link #darkMinQuantity()} starts, from the message's start.
     */
    public static final int DARK_MIN_QUANTITY_OFFSET = 194;

    /**
     * Where {@link #dateOfLastTrade()} starts, from the message's start.
     */
    public static final int DATE_OF_LAST_TRADE_OFFSET = 198;

    /**
     * Where {@link #depositaryList()} starts, from the message's start.
     */
    public static final int DEPOSITARY_LIST_OFFSET = 200;

    /**
     * Where {@link #mainDepositary()} starts, from the message's start.
     */
    public static final int MAIN_DEPOSITARY_OFFSET = 220;

    /**
     * Where {@link #firstSettlementDate()} starts, from the message's start.
     */
    public static final int FIRST_SETTLEMENT_DATE_OFFSET = 225;

    /**
     * Where {@link #guaranteeIndicator()} starts, from the message's start.
     */
    public static final int GUARANTEE_INDICATOR_OFFSET = 227;

    /**
     * Where {@link #icb()} starts, from the message's start.
     */
    public static final int ICB_OFFSET = 228;

    /**
     * Where {@link #issuingCountry()} starts, from the message's start.
     */
    public static final int ISSUING_COUNTRY_OFFSET = 244;

    /**
     * Where {@link #lastAdjustedClosingPrice()} starts, from the message's start.
     */
    public static final int LAST_ADJUSTED_CLOSING_PRICE_OFFSET = 247;

    /**
     * Where {@link #lotSizeOptional()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OPTIONAL_OFFSET = 255;

    /**
     * Where {@link #maturityDateOptional()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OPTIONAL_OFFSET = 263;

    /**
     * Where {@link #maximumDecimalsInQuantity()} starts, from the message's start.
     */
    public static final int MAXIMUM_DECIMALS_IN_QUANTITY_OFFSET = 271;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 272;

    /**
     * Where {@link #micList()} starts, from the message's start.
     */
    public static final int MIC_LIST_OFFSET = 276;

    /**
     * Where {@link #countryOfExchangeOptional()} starts, from the message's start.
     */
    public static final int COUNTRY_OF_EXCHANGE_OPTIONAL_OFFSET = 296;

    /**
     * Where {@link #mnemonic()} starts, from the message's start.
     */
    public static final int MNEMONIC_OFFSET = 299;

    /**
     * Where {@link #underlyingMic()} starts, from the message's start.
     */
    public static final int UNDERLYING_MIC_OFFSET = 304;

    /**
     * Where {@link #underlyingIsinCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISIN_CODE_OFFSET = 308;

    /**
     * Where {@link #tradingCurrencyOptional()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OPTIONAL_OFFSET = 320;

    /**
     * Where {@link #currencyCoefficient()} starts, from the message's start.
     */
    public static final int CURRENCY_COEFFICIENT_OFFSET = 323;

    /**
     * Where {@link #tradingCurrencyIndicator()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_INDICATOR_OFFSET = 327;

    /**
     * Where {@link #strikeCurrencyIndicator()} starts, from the message's start.
     */
    public static final int STRIKE_CURRENCY_INDICATOR_OFFSET = 328;

    /**
     * Where {@link #numberInstrumentCirculating()} starts, from the message's start.
     */
    public static final int NUMBER_INSTRUMENT_CIRCULATING_OFFSET = 329;

    /**
     * Where {@link #parValue()} starts, from the message's start.
     */
    public static final int PAR_VALUE_OFFSET = 337;

    /**
     * Where {@link #quantityNotation()} starts, from the message's start.
     */
    public static final int QUANTITY_NOTATION_OFFSET = 345;

    /**
     * Where {@link #instUnitExp()} starts, from the message's start.
     */
    public static final int INST_UNIT_EXP_OFFSET = 348;

    /**
     * Where {@link #settlementDelay()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DELAY_OFFSET = 349;

    /**
     * Where {@link #strikeCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_CURRENCY_OFFSET = 351;

    /**
     * Where {@link #taxCode()} starts, from the message's start.
     */
    public static final int TAX_CODE_OFFSET = 354;

    /**
     * Where {@link #typeOfCorporateEvent()} starts, from the message's start.
     */
    public static final int TYPE_OF_CORPORATE_EVENT_OFFSET = 355;

    /**
     * Where {@link #typeOfMarketAdmission()} starts, from the message's start.
     */
    public static final int TYPE_OF_MARKET_ADMISSION_OFFSET = 357;

    /**
     * Where {@link #repoIndicator()} starts, from the message's start.
     */
    public static final int REPO_INDICATOR_OFFSET = 358;

    /**
     * Where {@link #issuePrice()} starts, from the message's start.
     */
    public static final int ISSUE_PRICE_OFFSET = 359;

    /**
     * Where {@link #nominalCurrency()} starts, from the message's start.
     */
    public static final int NOMINAL_CURRENCY_OFFSET = 367;

    /**
     * Where {@link #issuePriceDecimals()} starts, from the message's start.
     */
    public static final int ISSUE_PRICE_DECIMALS_OFFSET = 370;

    /**
     * Where {@link #strikePriceDecimals()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_DECIMALS_OFFSET = 371;

    /**
     * Where {@link #liquidInstrumentIndicator()} starts, from the message's start.
     */
    public static final int LIQUID_INSTRUMENT_INDICATOR_OFFSET = 372;

    /**
     * Where {@link #marketOfReferenceMic()} starts, from the message's start.
     */
    public static final int MARKET_OF_REFERENCE_MIC_OFFSET = 373;

    /**
     * Where {@link #icbCode()} starts, from the message's start.
     */
    public static final int ICB_CODE_OFFSET = 377;

    /**
     * Where {@link #thresholdLisPostTrade60Mn()} starts, from the message's start.
     */
    public static final int THRESHOLD_LIS_POST_TRADE_60_MN_OFFSET = 385;

    /**
     * Where {@link #thresholdLisPostTrade120Mn()} starts, from the message's start.
     */
    public static final int THRESHOLD_LIS_POST_TRADE_120_MN_OFFSET = 393;

    /**
     * Where {@link #thresholdLisPostTradeEod()} starts, from the message's start.
     */
    public static final int THRESHOLD_LIS_POST_TRADE_EOD_OFFSET = 401;

    /**
     * Where {@link #longMnemonic()} starts, from the message's start.
     */
    public static final int LONG_MNEMONIC_OFFSET = 409;

    /**
     * Where {@link #maxOrderAmountCall()} starts, from the message's start.
     */
    public static final int MAX_ORDER_AMOUNT_CALL_OFFSET = 415;

    /**
     * Where {@link #maxOrderAmountContinuous()} starts, from the message's start.
     */
    public static final int MAX_ORDER_AMOUNT_CONTINUOUS_OFFSET = 423;

    /**
     * Where {@link #maxOrderQuantityCall()} starts, from the message's start.
     */
    public static final int MAX_ORDER_QUANTITY_CALL_OFFSET = 431;

    /**
     * Where {@link #maxOrderQuantityContinuous()} starts, from the message's start.
     */
    public static final int MAX_ORDER_QUANTITY_CONTINUOUS_OFFSET = 439;

    /**
     * Where {@link #poolFactor()} starts, from the message's start.
     */
    public static final int POOL_FACTOR_OFFSET = 447;

    /**
     * Where {@link #emmPatternRepGroupsBlockLengthUint()} starts, from the message's start.
     */
    public static final int EMM_PATTERN_REP_GROUPS_BLOCK_LENGTH_UINT_OFFSET = 451;

    /**
     * Where {@link #emmPatternRepGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int EMM_PATTERN_REP_GROUPS_NUM_IN_GROUP_OFFSET = 452;

    /**
     * Where {@link #emmPatternRepGroup()} starts, from the message's start.
     */
    public static final int EMM_PATTERN_REP_GROUP_OFFSET = 453;

    private final TextView fullInstrumentNameView = new TextView(102, (byte) '\u0000', false, true);

    private final TextView instrumentNameView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView instrumentTradingCodeView = new TextView(15, (byte) '\u0000', false, true);

    private final TextView instrumentGroupCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView cfiView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView depositaryListView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mainDepositaryView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView icbView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView issuingCountryView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView maturityDateOptionalView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView micListView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView countryOfExchangeOptionalView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView mnemonicView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView underlyingMicView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView underlyingIsinCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView tradingCurrencyOptionalView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView quantityNotationView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView settlementDelayView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView strikeCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView typeOfCorporateEventView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView nominalCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView marketOfReferenceMicView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView icbCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView longMnemonicView = new TextView(6, (byte) '\u0000', false, true);

    private final EmmPatternRepGroupList emmPatternRepGroupList = new EmmPatternRepGroupList();

    private int emmPatternRepGroupStart;

    private int emmPatternRepGroupCount;

    private int emmPatternRepGroupStride;

    private int emmPatternRepGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StandingDataMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = EMM_PATTERN_REP_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = emmPatternRepGroupsNumInGroup();
        stride = emmPatternRepGroupsBlockLengthUint();
        if (stride < EmmPatternRepGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Standing Data Message states its Emm Pattern Rep Group entries are " + stride + " bytes, fewer than the " + EmmPatternRepGroupEntry.BYTE_LENGTH + " this library reads");
        }
        emmPatternRepGroupStart = (int) at;
        emmPatternRepGroupCount = (int) count;
        emmPatternRepGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        emmPatternRepGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * optiqSegment
     *
     * @return the value, or null when the protocol declares none for {@link #optiqSegmentRaw()}
     */
    public OptiqSegment optiqSegment() {
        return OptiqSegment.get(optiqSegmentRaw());
    }

    /**
     * optiqSegment
     *
     * @return the value as it was sent
     */
    public short optiqSegmentRaw() {
        return (short) (buffer.getByte(offset + OPTIQ_SEGMENT_OFFSET) & 0xFF);
    }

    /**
     * partitionID
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * fullInstrumentName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fullInstrumentName() {
        return fullInstrumentNameView.wrap(buffer, offset + FULL_INSTRUMENT_NAME_OFFSET);
    }

    /**
     * instrumentName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * instrumentTradingCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentTradingCode() {
        return instrumentTradingCodeView.wrap(buffer, offset + INSTRUMENT_TRADING_CODE_OFFSET);
    }

    /**
     * instrumentGroupCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentGroupCode() {
        return instrumentGroupCodeView.wrap(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * instrumentGroupCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentGroupCodeRaw() {
        return (Codec.getShortBE(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * iSINCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * priceDecimals
     *
     * @return the value
     */
    public short priceDecimals() {
        return (short) (buffer.getByte(offset + PRICE_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * quantityDecimals
     *
     * @return the value
     */
    public short quantityDecimals() {
        return (short) (buffer.getByte(offset + QUANTITY_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * amountDecimals
     *
     * @return the value
     */
    public short amountDecimals() {
        return (short) (buffer.getByte(offset + AMOUNT_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * ratioDecimals
     *
     * @return the value
     */
    public short ratioDecimals() {
        return (short) (buffer.getByte(offset + RATIO_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * cFI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfi() {
        return cfiView.wrap(buffer, offset + CFI_OFFSET);
    }

    /**
     * cFI
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_OFFSET);
    }

    /**
     * instrumentEventDate
     *
     * @return the value
     */
    public int instrumentEventDate() {
        return Codec.getShortLE(buffer, offset + INSTRUMENT_EVENT_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * strikePrice
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * darkEligibility
     *
     * @return the value
     */
    public short darkEligibility() {
        return (short) (buffer.getByte(offset + DARK_ELIGIBILITY_OFFSET) & 0xFF);
    }

    /**
     * darkLISThreshold
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long darkLisThreshold() {
        return Codec.getLongLE(buffer, offset + DARK_LIS_THRESHOLD_OFFSET);
    }

    /**
     * darkMinQuantity
     *
     * @return the value
     */
    public long darkMinQuantity() {
        return Codec.getIntLE(buffer, offset + DARK_MIN_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * dateOfLastTrade
     *
     * @return the value
     */
    public int dateOfLastTrade() {
        return Codec.getShortLE(buffer, offset + DATE_OF_LAST_TRADE_OFFSET) & 0xFFFF;
    }

    /**
     * depositaryList
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView depositaryList() {
        return depositaryListView.wrap(buffer, offset + DEPOSITARY_LIST_OFFSET);
    }

    /**
     * mainDepositary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mainDepositary() {
        return mainDepositaryView.wrap(buffer, offset + MAIN_DEPOSITARY_OFFSET);
    }

    /**
     * mainDepositary
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mainDepositaryRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MAIN_DEPOSITARY_OFFSET);
    }

    /**
     * firstSettlementDate
     *
     * @return the value
     */
    public int firstSettlementDate() {
        return Codec.getShortLE(buffer, offset + FIRST_SETTLEMENT_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * guaranteeIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #guaranteeIndicatorRaw()}
     */
    public GuaranteeIndicator guaranteeIndicator() {
        return GuaranteeIndicator.get(guaranteeIndicatorRaw());
    }

    /**
     * guaranteeIndicator
     *
     * @return the value as it was sent
     */
    public short guaranteeIndicatorRaw() {
        return (short) (buffer.getByte(offset + GUARANTEE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * iCB
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView icb() {
        return icbView.wrap(buffer, offset + ICB_OFFSET);
    }

    /**
     * issuingCountry
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuingCountry() {
        return issuingCountryView.wrap(buffer, offset + ISSUING_COUNTRY_OFFSET);
    }

    /**
     * issuingCountry
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuingCountryRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ISSUING_COUNTRY_OFFSET);
    }

    /**
     * lastAdjustedClosingPrice
     *
     * @return the value
     */
    public long lastAdjustedClosingPrice() {
        return Codec.getLongLE(buffer, offset + LAST_ADJUSTED_CLOSING_PRICE_OFFSET);
    }

    /**
     * lotSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSizeOptional() {
        return Codec.getLongLE(buffer, offset + LOT_SIZE_OPTIONAL_OFFSET);
    }

    /**
     * maturityDate
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturityDateOptional() {
        return maturityDateOptionalView.wrap(buffer, offset + MATURITY_DATE_OPTIONAL_OFFSET);
    }

    /**
     * maturityDate
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityDateOptionalRaw() {
        return Codec.getLongBE(buffer, offset + MATURITY_DATE_OPTIONAL_OFFSET);
    }

    /**
     * maximumDecimalsInQuantity
     *
     * @return the value
     */
    public short maximumDecimalsInQuantity() {
        return (short) (buffer.getByte(offset + MAXIMUM_DECIMALS_IN_QUANTITY_OFFSET) & 0xFF);
    }

    /**
     * mIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * mIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mICList
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView micList() {
        return micListView.wrap(buffer, offset + MIC_LIST_OFFSET);
    }

    /**
     * countryOfExchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView countryOfExchangeOptional() {
        return countryOfExchangeOptionalView.wrap(buffer, offset + COUNTRY_OF_EXCHANGE_OPTIONAL_OFFSET);
    }

    /**
     * countryOfExchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long countryOfExchangeOptionalRaw() {
        return Codec.getUnsigned3BE(buffer, offset + COUNTRY_OF_EXCHANGE_OPTIONAL_OFFSET);
    }

    /**
     * mnemonic
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mnemonic() {
        return mnemonicView.wrap(buffer, offset + MNEMONIC_OFFSET);
    }

    /**
     * mnemonic
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mnemonicRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MNEMONIC_OFFSET);
    }

    /**
     * underlyingMIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingMic() {
        return underlyingMicView.wrap(buffer, offset + UNDERLYING_MIC_OFFSET);
    }

    /**
     * underlyingMIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingMicRaw() {
        return (Codec.getIntBE(buffer, offset + UNDERLYING_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * underlyingISINCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIsinCode() {
        return underlyingIsinCodeView.wrap(buffer, offset + UNDERLYING_ISIN_CODE_OFFSET);
    }

    /**
     * tradingCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrencyOptional() {
        return tradingCurrencyOptionalView.wrap(buffer, offset + TRADING_CURRENCY_OPTIONAL_OFFSET);
    }

    /**
     * tradingCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyOptionalRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OPTIONAL_OFFSET);
    }

    /**
     * currencyCoefficient
     *
     * @return the value
     */
    public long currencyCoefficient() {
        return Codec.getIntLE(buffer, offset + CURRENCY_COEFFICIENT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradingCurrencyIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCurrencyIndicatorRaw()}
     */
    public TradingCurrencyIndicator tradingCurrencyIndicator() {
        return TradingCurrencyIndicator.get(tradingCurrencyIndicatorRaw());
    }

    /**
     * tradingCurrencyIndicator
     *
     * @return the value as it was sent
     */
    public short tradingCurrencyIndicatorRaw() {
        return (short) (buffer.getByte(offset + TRADING_CURRENCY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * strikeCurrencyIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #strikeCurrencyIndicatorRaw()}
     */
    public StrikeCurrencyIndicator strikeCurrencyIndicator() {
        return StrikeCurrencyIndicator.get(strikeCurrencyIndicatorRaw());
    }

    /**
     * strikeCurrencyIndicator
     *
     * @return the value as it was sent
     */
    public short strikeCurrencyIndicatorRaw() {
        return (short) (buffer.getByte(offset + STRIKE_CURRENCY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * numberInstrumentCirculating
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long numberInstrumentCirculating() {
        return Codec.getLongLE(buffer, offset + NUMBER_INSTRUMENT_CIRCULATING_OFFSET);
    }

    /**
     * parValue
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long parValue() {
        return Codec.getLongLE(buffer, offset + PAR_VALUE_OFFSET);
    }

    /**
     * quantityNotation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityNotation() {
        return quantityNotationView.wrap(buffer, offset + QUANTITY_NOTATION_OFFSET);
    }

    /**
     * quantityNotation
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quantityNotationRaw() {
        return Codec.getUnsigned3BE(buffer, offset + QUANTITY_NOTATION_OFFSET);
    }

    /**
     * instUnitExp
     *
     * @return the value, or null when the protocol declares none for {@link #instUnitExpRaw()}
     */
    public InstUnitExp instUnitExp() {
        return InstUnitExp.get(instUnitExpRaw());
    }

    /**
     * instUnitExp
     *
     * @return the value as it was sent
     */
    public short instUnitExpRaw() {
        return (short) (buffer.getByte(offset + INST_UNIT_EXP_OFFSET) & 0xFF);
    }

    /**
     * settlementDelay
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementDelay() {
        return settlementDelayView.wrap(buffer, offset + SETTLEMENT_DELAY_OFFSET);
    }

    /**
     * settlementDelay
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementDelayRaw() {
        return (Codec.getShortBE(buffer, offset + SETTLEMENT_DELAY_OFFSET) & 0xFFFFL);
    }

    /**
     * strikeCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikeCurrency() {
        return strikeCurrencyView.wrap(buffer, offset + STRIKE_CURRENCY_OFFSET);
    }

    /**
     * strikeCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strikeCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + STRIKE_CURRENCY_OFFSET);
    }

    /**
     * taxCode
     *
     * @return the value, or null when the protocol declares none for {@link #taxCodeRaw()}
     */
    public TaxCode taxCode() {
        return TaxCode.get(taxCodeRaw());
    }

    /**
     * taxCode
     *
     * @return the value as it was sent
     */
    public short taxCodeRaw() {
        return (short) (buffer.getByte(offset + TAX_CODE_OFFSET) & 0xFF);
    }

    /**
     * typeOfCorporateEvent
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView typeOfCorporateEvent() {
        return typeOfCorporateEventView.wrap(buffer, offset + TYPE_OF_CORPORATE_EVENT_OFFSET);
    }

    /**
     * typeOfCorporateEvent
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long typeOfCorporateEventRaw() {
        return (Codec.getShortBE(buffer, offset + TYPE_OF_CORPORATE_EVENT_OFFSET) & 0xFFFFL);
    }

    /**
     * typeOfMarketAdmission
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfMarketAdmissionRaw()}
     */
    public TypeOfMarketAdmission typeOfMarketAdmission() {
        return TypeOfMarketAdmission.get(typeOfMarketAdmissionRaw());
    }

    /**
     * typeOfMarketAdmission
     *
     * @return the value as it was sent
     */
    public char typeOfMarketAdmissionRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_MARKET_ADMISSION_OFFSET) & 0xFF);
    }

    /**
     * repoIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #repoIndicatorRaw()}
     */
    public RepoIndicator repoIndicator() {
        return RepoIndicator.get(repoIndicatorRaw());
    }

    /**
     * repoIndicator
     *
     * @return the value as it was sent
     */
    public short repoIndicatorRaw() {
        return (short) (buffer.getByte(offset + REPO_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * issuePrice
     *
     * @return the value
     */
    public long issuePrice() {
        return Codec.getLongLE(buffer, offset + ISSUE_PRICE_OFFSET);
    }

    /**
     * nominalCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nominalCurrency() {
        return nominalCurrencyView.wrap(buffer, offset + NOMINAL_CURRENCY_OFFSET);
    }

    /**
     * nominalCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long nominalCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + NOMINAL_CURRENCY_OFFSET);
    }

    /**
     * issuePriceDecimals
     *
     * @return the value
     */
    public short issuePriceDecimals() {
        return (short) (buffer.getByte(offset + ISSUE_PRICE_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * strikePriceDecimals
     *
     * @return the value
     */
    public short strikePriceDecimals() {
        return (short) (buffer.getByte(offset + STRIKE_PRICE_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * liquidInstrumentIndicator
     *
     * @return the value
     */
    public short liquidInstrumentIndicator() {
        return (short) (buffer.getByte(offset + LIQUID_INSTRUMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * marketOfReferenceMIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketOfReferenceMic() {
        return marketOfReferenceMicView.wrap(buffer, offset + MARKET_OF_REFERENCE_MIC_OFFSET);
    }

    /**
     * marketOfReferenceMIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketOfReferenceMicRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_OF_REFERENCE_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * iCBCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView icbCode() {
        return icbCodeView.wrap(buffer, offset + ICB_CODE_OFFSET);
    }

    /**
     * iCBCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long icbCodeRaw() {
        return Codec.getLongBE(buffer, offset + ICB_CODE_OFFSET);
    }

    /**
     * thresholdLISPostTrade60mn
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long thresholdLisPostTrade60Mn() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_LIS_POST_TRADE_60_MN_OFFSET);
    }

    /**
     * thresholdLISPostTrade120mn
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long thresholdLisPostTrade120Mn() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_LIS_POST_TRADE_120_MN_OFFSET);
    }

    /**
     * thresholdLISPostTradeEOD
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long thresholdLisPostTradeEod() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_LIS_POST_TRADE_EOD_OFFSET);
    }

    /**
     * longMnemonic
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longMnemonic() {
        return longMnemonicView.wrap(buffer, offset + LONG_MNEMONIC_OFFSET);
    }

    /**
     * longMnemonic
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long longMnemonicRaw() {
        return Codec.getUnsigned6BE(buffer, offset + LONG_MNEMONIC_OFFSET);
    }

    /**
     * maxOrderAmountCall
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxOrderAmountCall() {
        return Codec.getLongLE(buffer, offset + MAX_ORDER_AMOUNT_CALL_OFFSET);
    }

    /**
     * maxOrderAmountContinuous
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxOrderAmountContinuous() {
        return Codec.getLongLE(buffer, offset + MAX_ORDER_AMOUNT_CONTINUOUS_OFFSET);
    }

    /**
     * maxOrderQuantityCall
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxOrderQuantityCall() {
        return Codec.getLongLE(buffer, offset + MAX_ORDER_QUANTITY_CALL_OFFSET);
    }

    /**
     * maxOrderQuantityContinuous
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxOrderQuantityContinuous() {
        return Codec.getLongLE(buffer, offset + MAX_ORDER_QUANTITY_CONTINUOUS_OFFSET);
    }

    /**
     * poolFactor
     *
     * @return the value
     */
    public long poolFactor() {
        return Codec.getIntLE(buffer, offset + POOL_FACTOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short emmPatternRepGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + EMM_PATTERN_REP_GROUPS_BLOCK_LENGTH_UINT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short emmPatternRepGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + EMM_PATTERN_REP_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * EMMPatternRep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #emmPatternRepGroupsNumInGroup()} counts
     */
    public EmmPatternRepGroupList emmPatternRepGroup() {
        return emmPatternRepGroupList.wrap(buffer, offset + emmPatternRepGroupStart, emmPatternRepGroupCount, emmPatternRepGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", symbolIndex=").append(symbolIndex());
        OptiqSegment optiqSegment = optiqSegment();
        if (optiqSegment == null) {
            builder.append(", optiqSegment=").append(optiqSegmentRaw());
        }
        else {
            builder.append(", optiqSegment=").append(optiqSegment.name());
        }
        builder.append(", partitionId=").append(partitionId());
        builder.append(", fullInstrumentName=").append(fullInstrumentName());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", instrumentTradingCode=").append(instrumentTradingCode());
        builder.append(", instrumentGroupCode=").append(instrumentGroupCode());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", priceDecimals=").append(priceDecimals());
        builder.append(", quantityDecimals=").append(quantityDecimals());
        builder.append(", amountDecimals=").append(amountDecimals());
        builder.append(", ratioDecimals=").append(ratioDecimals());
        builder.append(", cfi=").append(cfi());
        builder.append(", instrumentEventDate=").append(instrumentEventDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", darkEligibility=").append(darkEligibility());
        builder.append(", darkLisThreshold=").append(Long.toUnsignedString(darkLisThreshold()));
        builder.append(", darkMinQuantity=").append(darkMinQuantity());
        builder.append(", dateOfLastTrade=").append(dateOfLastTrade());
        builder.append(", depositaryList=").append(depositaryList());
        builder.append(", mainDepositary=").append(mainDepositary());
        builder.append(", firstSettlementDate=").append(firstSettlementDate());
        GuaranteeIndicator guaranteeIndicator = guaranteeIndicator();
        if (guaranteeIndicator == null) {
            builder.append(", guaranteeIndicator=").append(guaranteeIndicatorRaw());
        }
        else {
            builder.append(", guaranteeIndicator=").append(guaranteeIndicator.name());
        }
        builder.append(", icb=").append(icb());
        builder.append(", issuingCountry=").append(issuingCountry());
        builder.append(", lastAdjustedClosingPrice=").append(lastAdjustedClosingPrice());
        builder.append(", lotSizeOptional=").append(Long.toUnsignedString(lotSizeOptional()));
        builder.append(", maturityDateOptional=").append(maturityDateOptional());
        builder.append(", maximumDecimalsInQuantity=").append(maximumDecimalsInQuantity());
        builder.append(", mic=").append(mic());
        builder.append(", micList=").append(micList());
        builder.append(", countryOfExchangeOptional=").append(countryOfExchangeOptional());
        builder.append(", mnemonic=").append(mnemonic());
        builder.append(", underlyingMic=").append(underlyingMic());
        builder.append(", underlyingIsinCode=").append(underlyingIsinCode());
        builder.append(", tradingCurrencyOptional=").append(tradingCurrencyOptional());
        builder.append(", currencyCoefficient=").append(currencyCoefficient());
        TradingCurrencyIndicator tradingCurrencyIndicator = tradingCurrencyIndicator();
        if (tradingCurrencyIndicator == null) {
            builder.append(", tradingCurrencyIndicator=").append(tradingCurrencyIndicatorRaw());
        }
        else {
            builder.append(", tradingCurrencyIndicator=").append(tradingCurrencyIndicator.name());
        }
        StrikeCurrencyIndicator strikeCurrencyIndicator = strikeCurrencyIndicator();
        if (strikeCurrencyIndicator == null) {
            builder.append(", strikeCurrencyIndicator=").append(strikeCurrencyIndicatorRaw());
        }
        else {
            builder.append(", strikeCurrencyIndicator=").append(strikeCurrencyIndicator.name());
        }
        builder.append(", numberInstrumentCirculating=").append(Long.toUnsignedString(numberInstrumentCirculating()));
        builder.append(", parValue=").append(Long.toUnsignedString(parValue()));
        builder.append(", quantityNotation=").append(quantityNotation());
        InstUnitExp instUnitExp = instUnitExp();
        if (instUnitExp == null) {
            builder.append(", instUnitExp=").append(instUnitExpRaw());
        }
        else {
            builder.append(", instUnitExp=").append(instUnitExp.name());
        }
        builder.append(", settlementDelay=").append(settlementDelay());
        builder.append(", strikeCurrency=").append(strikeCurrency());
        TaxCode taxCode = taxCode();
        if (taxCode == null) {
            builder.append(", taxCode=").append(taxCodeRaw());
        }
        else {
            builder.append(", taxCode=").append(taxCode.name());
        }
        builder.append(", typeOfCorporateEvent=").append(typeOfCorporateEvent());
        TypeOfMarketAdmission typeOfMarketAdmission = typeOfMarketAdmission();
        if (typeOfMarketAdmission == null) {
            builder.append(", typeOfMarketAdmission=").append(typeOfMarketAdmissionRaw());
        }
        else {
            builder.append(", typeOfMarketAdmission=").append(typeOfMarketAdmission.name());
        }
        RepoIndicator repoIndicator = repoIndicator();
        if (repoIndicator == null) {
            builder.append(", repoIndicator=").append(repoIndicatorRaw());
        }
        else {
            builder.append(", repoIndicator=").append(repoIndicator.name());
        }
        builder.append(", issuePrice=").append(issuePrice());
        builder.append(", nominalCurrency=").append(nominalCurrency());
        builder.append(", issuePriceDecimals=").append(issuePriceDecimals());
        builder.append(", strikePriceDecimals=").append(strikePriceDecimals());
        builder.append(", liquidInstrumentIndicator=").append(liquidInstrumentIndicator());
        builder.append(", marketOfReferenceMic=").append(marketOfReferenceMic());
        builder.append(", icbCode=").append(icbCode());
        builder.append(", thresholdLisPostTrade60Mn=").append(Long.toUnsignedString(thresholdLisPostTrade60Mn()));
        builder.append(", thresholdLisPostTrade120Mn=").append(Long.toUnsignedString(thresholdLisPostTrade120Mn()));
        builder.append(", thresholdLisPostTradeEod=").append(Long.toUnsignedString(thresholdLisPostTradeEod()));
        builder.append(", longMnemonic=").append(longMnemonic());
        builder.append(", maxOrderAmountCall=").append(Long.toUnsignedString(maxOrderAmountCall()));
        builder.append(", maxOrderAmountContinuous=").append(Long.toUnsignedString(maxOrderAmountContinuous()));
        builder.append(", maxOrderQuantityCall=").append(Long.toUnsignedString(maxOrderQuantityCall()));
        builder.append(", maxOrderQuantityContinuous=").append(Long.toUnsignedString(maxOrderQuantityContinuous()));
        builder.append(", poolFactor=").append(poolFactor());
        builder.append(", emmPatternRepGroupsBlockLengthUint=").append(emmPatternRepGroupsBlockLengthUint());
        builder.append(", emmPatternRepGroupsNumInGroup=").append(emmPatternRepGroupsNumInGroup());
        builder.append(", emmPatternRepGroup=[");
        EmmPatternRepGroupList entries = emmPatternRepGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
