package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.Algo;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.InstrumentCategory;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.MarketIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.PeriodIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.RepoIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TaxCode;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TypeOfDerivatives;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TypeOfUnitExp;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.TextView;

/**
 * Represents the ReferentialMessage message from the MarketData protocol.
 *
 * <p>
 * A Referential message carries the characteristics of an instrument, including its standard identifiers, trading parameters and reference prices.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferentialMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Referential Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 492;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 8;

    /**
     * Where {@link #lastAdjPrice()} starts, from the message's start.
     */
    public static final int LAST_ADJ_PRICE_OFFSET = 12;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 16;

    /**
     * Where {@link #prevVolumeTraded()} starts, from the message's start.
     */
    public static final int PREV_VOLUME_TRADED_OFFSET = 20;

    /**
     * Where {@link #fixPriceTick()} starts, from the message's start.
     */
    public static final int FIX_PRICE_TICK_OFFSET = 24;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 28;

    /**
     * Where {@link #stockExchangeCode()} starts, from the message's start.
     */
    public static final int STOCK_EXCHANGE_CODE_OFFSET = 30;

    /**
     * Where {@link #typeOfInstrument()} starts, from the message's start.
     */
    public static final int TYPE_OF_INSTRUMENT_OFFSET = 32;

    /**
     * Where {@link #eventDate()} starts, from the message's start.
     */
    public static final int EVENT_DATE_OFFSET = 34;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 42;

    /**
     * Where {@link #periodIndicator()} starts, from the message's start.
     */
    public static final int PERIOD_INDICATOR_OFFSET = 60;

    /**
     * Where {@link #typeOfMarketAdmission()} starts, from the message's start.
     */
    public static final int TYPE_OF_MARKET_ADMISSION_OFFSET = 61;

    /**
     * Where {@link #issuingCountryCode()} starts, from the message's start.
     */
    public static final int ISSUING_COUNTRY_CODE_OFFSET = 62;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 65;

    /**
     * Where {@link #instrumentGroupCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_CODE_OFFSET = 68;

    /**
     * Where {@link #instrumentCategory()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CATEGORY_OFFSET = 71;

    /**
     * Where {@link #instrumentCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CODE_OFFSET = 72;

    /**
     * Where {@link #dateOfLastTrade()} starts, from the message's start.
     */
    public static final int DATE_OF_LAST_TRADE_OFFSET = 84;

    /**
     * Where {@link #underlyingRepoIsinCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_REPO_ISIN_CODE_OFFSET = 92;

    /**
     * Where {@link #repoExpiryDate()} starts, from the message's start.
     */
    public static final int REPO_EXPIRY_DATE_OFFSET = 104;

    /**
     * Where {@link #firstSettlementDate()} starts, from the message's start.
     */
    public static final int FIRST_SETTLEMENT_DATE_OFFSET = 112;

    /**
     * Where {@link #typeOfDerivatives()} starts, from the message's start.
     */
    public static final int TYPE_OF_DERIVATIVES_OFFSET = 120;

    /**
     * Where {@link #bicDepositary()} starts, from the message's start.
     */
    public static final int BIC_DEPOSITARY_OFFSET = 121;

    /**
     * Where {@link #icb()} starts, from the message's start.
     */
    public static final int ICB_OFFSET = 132;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 136;

    /**
     * Where {@link #underlyingWisinCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_WISIN_CODE_OFFSET = 140;

    /**
     * Where {@link #depositaryList()} starts, from the message's start.
     */
    public static final int DEPOSITARY_LIST_OFFSET = 152;

    /**
     * Where {@link #mainDepositary()} starts, from the message's start.
     */
    public static final int MAIN_DEPOSITARY_OFFSET = 177;

    /**
     * Where {@link #typeOfCorporateEvent()} starts, from the message's start.
     */
    public static final int TYPE_OF_CORPORATE_EVENT_OFFSET = 182;

    /**
     * Where {@link #timeLagEuronextUtc()} starts, from the message's start.
     */
    public static final int TIME_LAG_EURONEXT_UTC_OFFSET = 184;

    /**
     * Where {@link #timeLagMiFidRegUtc()} starts, from the message's start.
     */
    public static final int TIME_LAG_MI_FID_REG_UTC_OFFSET = 189;

    /**
     * Where {@link #cfi()} starts, from the message's start.
     */
    public static final int CFI_OFFSET = 194;

    /**
     * Where {@link #quantityNotation()} starts, from the message's start.
     */
    public static final int QUANTITY_NOTATION_OFFSET = 200;

    /**
     * Where {@link #indexSetOfVarPriceTick()} starts, from the message's start.
     */
    public static final int INDEX_SET_OF_VAR_PRICE_TICK_OFFSET = 204;

    /**
     * Where {@link #marketFeedCode()} starts, from the message's start.
     */
    public static final int MARKET_FEED_CODE_OFFSET = 206;

    /**
     * Where {@link #micList()} starts, from the message's start.
     */
    public static final int MIC_LIST_OFFSET = 208;

    /**
     * Where {@link #industryCode()} starts, from the message's start.
     */
    public static final int INDUSTRY_CODE_OFFSET = 232;

    /**
     * Where {@link #industryText()} starts, from the message's start.
     */
    public static final int INDUSTRY_TEXT_OFFSET = 236;

    /**
     * Where {@link #financialMarketCode()} starts, from the message's start.
     */
    public static final int FINANCIAL_MARKET_CODE_OFFSET = 336;

    /**
     * Where {@link #usIndicators()} starts, from the message's start.
     */
    public static final int US_INDICATORS_OFFSET = 339;

    /**
     * Where {@link #prevDayCapitalTraded()} starts, from the message's start.
     */
    public static final int PREV_DAY_CAPITAL_TRADED_OFFSET = 348;

    /**
     * Where {@link #nomMktPrice()} starts, from the message's start.
     */
    public static final int NOM_MKT_PRICE_OFFSET = 356;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 364;

    /**
     * Where {@link #numberInstrumentCirc()} starts, from the message's start.
     */
    public static final int NUMBER_INSTRUMENT_CIRC_OFFSET = 372;

    /**
     * Where {@link #sharesOut()} starts, from the message's start.
     */
    public static final int SHARES_OUT_OFFSET = 380;

    /**
     * Where {@link #authShares()} starts, from the message's start.
     */
    public static final int AUTH_SHARES_OFFSET = 388;

    /**
     * Where {@link #headingNumber()} starts, from the message's start.
     */
    public static final int HEADING_NUMBER_OFFSET = 396;

    /**
     * Where {@link #sectionNumber()} starts, from the message's start.
     */
    public static final int SECTION_NUMBER_OFFSET = 398;

    /**
     * Where {@link #repoIndicator()} starts, from the message's start.
     */
    public static final int REPO_INDICATOR_OFFSET = 399;

    /**
     * Where {@link #lastAdjPriceScaleCode()} starts, from the message's start.
     */
    public static final int LAST_ADJ_PRICE_SCALE_CODE_OFFSET = 400;

    /**
     * Where {@link #typeOfUnitExp()} starts, from the message's start.
     */
    public static final int TYPE_OF_UNIT_EXP_OFFSET = 401;

    /**
     * Where {@link #marketIndicator()} starts, from the message's start.
     */
    public static final int MARKET_INDICATOR_OFFSET = 402;

    /**
     * Where {@link #prevDayCapitalTradedScaleCode()} starts, from the message's start.
     */
    public static final int PREV_DAY_CAPITAL_TRADED_SCALE_CODE_OFFSET = 403;

    /**
     * Where {@link #taxCode()} starts, from the message's start.
     */
    public static final int TAX_CODE_OFFSET = 404;

    /**
     * Where {@link #nomMkdtPriceScaleCode()} starts, from the message's start.
     */
    public static final int NOM_MKDT_PRICE_SCALE_CODE_OFFSET = 405;

    /**
     * Where {@link #lotSizeScaleCode()} starts, from the message's start.
     */
    public static final int LOT_SIZE_SCALE_CODE_OFFSET = 406;

    /**
     * Where {@link #fixPriceTickScaleCode()} starts, from the message's start.
     */
    public static final int FIX_PRICE_TICK_SCALE_CODE_OFFSET = 407;

    /**
     * Where {@link #mnemo()} starts, from the message's start.
     */
    public static final int MNEMO_OFFSET = 408;

    /**
     * Where {@link #tradingCode()} starts, from the message's start.
     */
    public static final int TRADING_CODE_OFFSET = 413;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 428;

    /**
     * Where {@link #strikeCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_CURRENCY_OFFSET = 432;

    /**
     * Where {@link #strikeScaleCode()} starts, from the message's start.
     */
    public static final int STRIKE_SCALE_CODE_OFFSET = 435;

    /**
     * Where {@link #currencyCoef()} starts, from the message's start.
     */
    public static final int CURRENCY_COEF_OFFSET = 436;

    /**
     * Where {@link #currencyCoefScaleCode()} starts, from the message's start.
     */
    public static final int CURRENCY_COEF_SCALE_CODE_OFFSET = 440;

    /**
     * Where {@link #tradingCurrencyIndicator()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_INDICATOR_OFFSET = 441;

    /**
     * Where {@link #strikeCurrencyIndicator()} starts, from the message's start.
     */
    public static final int STRIKE_CURRENCY_INDICATOR_OFFSET = 442;

    /**
     * Where {@link #marketSegment()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_OFFSET = 443;

    /**
     * Where {@link #algo()} starts, from the message's start.
     */
    public static final int ALGO_OFFSET = 445;

    /**
     * Where {@link #localName()} starts, from the message's start.
     */
    public static final int LOCAL_NAME_OFFSET = 446;

    /**
     * Where {@link #smallTrade()} starts, from the message's start.
     */
    public static final int SMALL_TRADE_OFFSET = 476;

    private final TextView eventDateView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView instrumentNameView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView issuingCountryCodeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView instrumentGroupCodeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView instrumentCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView underlyingRepoIsinCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView repoExpiryDateView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView bicDepositaryView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView icbView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView underlyingWisinCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView depositaryListView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView mainDepositaryView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView typeOfCorporateEventView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView timeLagEuronextUtcView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView timeLagMiFidRegUtcView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView cfiView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView quantityNotationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView indexSetOfVarPriceTickView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView marketFeedCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView micListView = new TextView(24, (byte) '\u0000', false, true);

    private final TextView industryCodeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView industryTextView = new TextView(100, (byte) '\u0000', false, true);

    private final TextView financialMarketCodeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView usIndicatorsView = new TextView(7, (byte) '\u0000', false, true);

    private final TextView mnemoView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView tradingCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView strikeCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView marketSegmentView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView localNameView = new TextView(30, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferentialMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last traded price of the previous trading day after application of the adjustment coefficient (To be calculated with the LastAdjPriceScaleCode)
     *
     * @return the value
     */
    public long lastAdjPrice() {
        return Codec.getIntBE(buffer, offset + LAST_ADJ_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares traded on this security during trading day identified by 'DateOfLastTrade'
     *
     * @return the value
     */
    public long prevVolumeTraded() {
        return Codec.getIntBE(buffer, offset + PREV_VOLUME_TRADED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the amount of the fixed tick size, if it has been defined at the instrument level
     *
     * @return the value
     */
    public long fixPriceTick() {
        return Codec.getIntBE(buffer, offset + FIX_PRICE_TICK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the Market Place
     *
     * @return the value
     */
    public int stockExchangeCode() {
        return Codec.getShortBE(buffer, offset + STOCK_EXCHANGE_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Type of instrument
     *
     * @return the value
     */
    public int typeOfInstrument() {
        return Codec.getShortBE(buffer, offset + TYPE_OF_INSTRUMENT_OFFSET) & 0xFFFF;
    }

    /**
     * Date of the last modification of the characteristics of the instrument except the following ones (which are modified every day): - Previous day’s adjusted closing price (LastAdjPrice) - Previous day capital traded (PrevDayCapitalTraded) - Number of shares for this security traded on previous day (PrevVolumeTraded) - Date when the security last traded (DateOfLastTrade)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView eventDate() {
        return eventDateView.wrap(buffer, offset + EVENT_DATE_OFFSET);
    }

    /**
     * Date of the last modification of the characteristics of the instrument except the following ones (which are modified every day): - Previous day’s adjusted closing price (LastAdjPrice) - Previous day capital traded (PrevDayCapitalTraded) - Number of shares for this security traded on previous day (PrevVolumeTraded) - Date when the security last traded (DateOfLastTrade)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long eventDateRaw() {
        return Codec.getLongBE(buffer, offset + EVENT_DATE_OFFSET);
    }

    /**
     * Instrument Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Indicates for which day the characteristics of the instrument will be effective
     *
     * @return the value, or null when the protocol declares none for {@link #periodIndicatorRaw()}
     */
    public PeriodIndicator periodIndicator() {
        return PeriodIndicator.get(periodIndicatorRaw());
    }

    /**
     * Indicates for which day the characteristics of the instrument will be effective
     *
     * @return the value as it was sent
     */
    public char periodIndicatorRaw() {
        return (char) (buffer.getByte(offset + PERIOD_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates the type of market to which a security has been listed
     *
     * @return the character
     */
    public char typeOfMarketAdmission() {
        return (char) (buffer.getByte(offset + TYPE_OF_MARKET_ADMISSION_OFFSET) & 0xFF);
    }

    /**
     * Country code of location for the corporate headquarters of the company that issued the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuingCountryCode() {
        return issuingCountryCodeView.wrap(buffer, offset + ISSUING_COUNTRY_CODE_OFFSET);
    }

    /**
     * Country code of location for the corporate headquarters of the company that issued the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuingCountryCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ISSUING_COUNTRY_CODE_OFFSET);
    }

    /**
     * Code of the currency in which the instrument is traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Code of the currency in which the instrument is traded
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Instrument Group / Class Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentGroupCode() {
        return instrumentGroupCodeView.wrap(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * Instrument Group / Class Identification
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentGroupCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * Indicates to which category, the security belongs
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentCategoryRaw()}
     */
    public InstrumentCategory instrumentCategory() {
        return InstrumentCategory.get(instrumentCategoryRaw());
    }

    /**
     * Indicates to which category, the security belongs
     *
     * @return the value as it was sent
     */
    public char instrumentCategoryRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Isin Code, International Securities Identification Number, according to the ISO-6166
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentCode() {
        return instrumentCodeView.wrap(buffer, offset + INSTRUMENT_CODE_OFFSET);
    }

    /**
     * Date of the last trading day during which a trade was executed for the instrument
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long dateOfLastTrade() {
        return Codec.getClock(buffer, offset + DATE_OF_LAST_TRADE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Underlying security (security used in the loan quotation system) for loan contracts at given value on centralized lending market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingRepoIsinCode() {
        return underlyingRepoIsinCodeView.wrap(buffer, offset + UNDERLYING_REPO_ISIN_CODE_OFFSET);
    }

    /**
     * Represents the inclusive date until which a lending/borrowing contract can be traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView repoExpiryDate() {
        return repoExpiryDateView.wrap(buffer, offset + REPO_EXPIRY_DATE_OFFSET);
    }

    /**
     * Represents the inclusive date until which a lending/borrowing contract can be traded
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long repoExpiryDateRaw() {
        return Codec.getLongBE(buffer, offset + REPO_EXPIRY_DATE_OFFSET);
    }

    /**
     * Represents the first possible settlement date for a given instrument with the instrument's depository
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long firstSettlementDate() {
        return Codec.getClock(buffer, offset + FIRST_SETTLEMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Type of derivative instrument associated to the security
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfDerivativesRaw()}
     */
    public TypeOfDerivatives typeOfDerivatives() {
        return TypeOfDerivatives.get(typeOfDerivativesRaw());
    }

    /**
     * Type of derivative instrument associated to the security
     *
     * @return the value as it was sent
     */
    public char typeOfDerivativesRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_DERIVATIVES_OFFSET) & 0xFF);
    }

    /**
     * Identifies the depository organization for the shares of an instrument, or when the same organization manages several systems, this item identifies the relevant settlement system for settling trades on a given listed security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bicDepositary() {
        return bicDepositaryView.wrap(buffer, offset + BIC_DEPOSITARY_OFFSET);
    }

    /**
     * Identifies for a listed instrument, the economic subsector of the issuing company in the ICB (Industry Classification Benchmark) classification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView icb() {
        return icbView.wrap(buffer, offset + ICB_OFFSET);
    }

    /**
     * Identifies for a listed instrument, the economic subsector of the issuing company in the ICB (Industry Classification Benchmark) classification
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long icbRaw() {
        return (Codec.getIntBE(buffer, offset + ICB_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies the market to which an instrument y belongs by its MIC (Market Identification code), according to ISO 10383
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Identifies the market to which an instrument y belongs by its MIC (Market Identification code), according to ISO 10383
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
     * Gives the trading code of the underlying listed security of a warrant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingWisinCode() {
        return underlyingWisinCodeView.wrap(buffer, offset + UNDERLYING_WISIN_CODE_OFFSET);
    }

    /**
     * Identifies the possible main depository organizations (max 5) for the shares or bonds for an instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView depositaryList() {
        return depositaryListView.wrap(buffer, offset + DEPOSITARY_LIST_OFFSET);
    }

    /**
     * Identifies the default (or main) depository organisation of the instrument (for Euronext, between the possible 5 depositaries registered for Euronext markets) used by priority for the settlement (e.g.: multi-listed instruments which have several depositories)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mainDepositary() {
        return mainDepositaryView.wrap(buffer, offset + MAIN_DEPOSITARY_OFFSET);
    }

    /**
     * Identifies the default (or main) depository organisation of the instrument (for Euronext, between the possible 5 depositaries registered for Euronext markets) used by priority for the settlement (e.g.: multi-listed instruments which have several depositories)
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
     * Indicates the last type of corporate event that has occurred on an instrument, such as detachment of rights, or of coupons
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView typeOfCorporateEvent() {
        return typeOfCorporateEventView.wrap(buffer, offset + TYPE_OF_CORPORATE_EVENT_OFFSET);
    }

    /**
     * Indicates the last type of corporate event that has occurred on an instrument, such as detachment of rights, or of coupons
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
     * Used for Euronext/MiFID: Effective difference time between CET (Euronext time) and UTC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeLagEuronextUtc() {
        return timeLagEuronextUtcView.wrap(buffer, offset + TIME_LAG_EURONEXT_UTC_OFFSET);
    }

    /**
     * Used for Euronext/MiFID: Effective difference time between CET (Euronext time) and UTC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeLagEuronextUtcRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TIME_LAG_EURONEXT_UTC_OFFSET);
    }

    /**
     * Used for Euronext/MiFID: Effective time difference between MiFID regulators and UTC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView timeLagMiFidRegUtc() {
        return timeLagMiFidRegUtcView.wrap(buffer, offset + TIME_LAG_MI_FID_REG_UTC_OFFSET);
    }

    /**
     * Used for Euronext/MiFID: Effective time difference between MiFID regulators and UTC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long timeLagMiFidRegUtcRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TIME_LAG_MI_FID_REG_UTC_OFFSET);
    }

    /**
     * Classification code of a financial instrument defined by the ISO-10962 standard
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfi() {
        return cfiView.wrap(buffer, offset + CFI_OFFSET);
    }

    /**
     * Classification code of a financial instrument defined by the ISO-10962 standard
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
     * Specifies the nature of the amount expression used for negotiating the instrument on the market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityNotation() {
        return quantityNotationView.wrap(buffer, offset + QUANTITY_NOTATION_OFFSET);
    }

    /**
     * Specifies the nature of the amount expression used for negotiating the instrument on the market
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quantityNotationRaw() {
        return (Codec.getIntBE(buffer, offset + QUANTITY_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * When the instrument's tick is defined via a Variable Tick Table: The key for the variable price tick table consists of two data items [the index for a set of variable price ticks, the lowest value in a range of prices]
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexSetOfVarPriceTick() {
        return indexSetOfVarPriceTickView.wrap(buffer, offset + INDEX_SET_OF_VAR_PRICE_TICK_OFFSET);
    }

    /**
     * When the instrument's tick is defined via a Variable Tick Table: The key for the variable price tick table consists of two data items [the index for a set of variable price ticks, the lowest value in a range of prices]
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexSetOfVarPriceTickRaw() {
        return (Codec.getShortBE(buffer, offset + INDEX_SET_OF_VAR_PRICE_TICK_OFFSET) & 0xFFFFL);
    }

    /**
     * "Market data flow" to which the instrument belongs
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketFeedCode() {
        return marketFeedCodeView.wrap(buffer, offset + MARKET_FEED_CODE_OFFSET);
    }

    /**
     * "Market data flow" to which the instrument belongs
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketFeedCodeRaw() {
        return (Codec.getShortBE(buffer, offset + MARKET_FEED_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Identifies the markets on which a security is listed by its MIC (Market Identification Code)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView micList() {
        return micListView.wrap(buffer, offset + MIC_LIST_OFFSET);
    }

    /**
     * Not used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView industryCode() {
        return industryCodeView.wrap(buffer, offset + INDUSTRY_CODE_OFFSET);
    }

    /**
     * Not used
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long industryCodeRaw() {
        return (Codec.getIntBE(buffer, offset + INDUSTRY_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Not used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView industryText() {
        return industryTextView.wrap(buffer, offset + INDUSTRY_TEXT_OFFSET);
    }

    /**
     * Refer to appendix B
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView financialMarketCode() {
        return financialMarketCodeView.wrap(buffer, offset + FINANCIAL_MARKET_CODE_OFFSET);
    }

    /**
     * Refer to appendix B
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long financialMarketCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FINANCIAL_MARKET_CODE_OFFSET);
    }

    /**
     * Not used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView usIndicators() {
        return usIndicatorsView.wrap(buffer, offset + US_INDICATORS_OFFSET);
    }

    /**
     * Not used
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usIndicatorsRaw() {
        return Codec.getUnsigned7BE(buffer, offset + US_INDICATORS_OFFSET);
    }

    /**
     * Cumulative capital traded for all previous day trades on a security (To be calculated with the PrevDayCapitalTradedScaleCode)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long prevDayCapitalTraded() {
        return Codec.getLongBE(buffer, offset + PREV_DAY_CAPITAL_TRADED_OFFSET);
    }

    /**
     * Amount of the nominal value of the security (To be calculated with the NomMktPriceScaleCode)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nomMktPrice() {
        return Codec.getLongBE(buffer, offset + NOM_MKT_PRICE_OFFSET);
    }

    /**
     * Expressed in number of shares or in an amount or a volume of the capital, of the lot size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSize() {
        return Codec.getLongBE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * Number of shares issued/bonds outstanding after payments
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long numberInstrumentCirc() {
        return Codec.getLongBE(buffer, offset + NUMBER_INSTRUMENT_CIRC_OFFSET);
    }

    /**
     * Not used
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sharesOut() {
        return Codec.getLongBE(buffer, offset + SHARES_OUT_OFFSET);
    }

    /**
     * Not used OfficialQuotationList 416 Gives the section, heading and sub-headings in which the security is in HeadingNumber 2 Binary Int
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long authShares() {
        return Codec.getLongBE(buffer, offset + AUTH_SHARES_OFFSET);
    }

    /**
     * Gives the heading in which the security is in the Bulletin de la Cote Officielle. Used in Euronext only
     *
     * @return the value
     */
    public int headingNumber() {
        return Codec.getShortBE(buffer, offset + HEADING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Gives the section in which the security is in the Bulletin de la Cote Officielle. Used in Euronext only
     *
     * @return the value
     */
    public short sectionNumber() {
        return (short) (buffer.getByte(offset + SECTION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the security listed underlies any loan contracts, meaning it has been admitted to the Deferred Settlement system and/or to the lending market
     *
     * @return the value, or null when the protocol declares none for {@link #repoIndicatorRaw()}
     */
    public RepoIndicator repoIndicator() {
        return RepoIndicator.get(repoIndicatorRaw());
    }

    /**
     * Indicates whether the security listed underlies any loan contracts, meaning it has been admitted to the Deferred Settlement system and/or to the lending market
     *
     * @return the value as it was sent
     */
    public char repoIndicatorRaw() {
        return (char) (buffer.getByte(offset + REPO_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * To be combined with LastAdjPrice
     *
     * @return the value
     */
    public short lastAdjPriceScaleCode() {
        return (short) (buffer.getByte(offset + LAST_ADJ_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Unit in which the security is quoted
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfUnitExpRaw()}
     */
    public TypeOfUnitExp typeOfUnitExp() {
        return TypeOfUnitExp.get(typeOfUnitExpRaw());
    }

    /**
     * Unit in which the security is quoted
     *
     * @return the value as it was sent
     */
    public short typeOfUnitExpRaw() {
        return (short) (buffer.getByte(offset + TYPE_OF_UNIT_EXP_OFFSET) & 0xFF);
    }

    /**
     * Indicates the market regulations governing the market on which the security is traded
     *
     * @return the value, or null when the protocol declares none for {@link #marketIndicatorRaw()}
     */
    public MarketIndicator marketIndicator() {
        return MarketIndicator.get(marketIndicatorRaw());
    }

    /**
     * Indicates the market regulations governing the market on which the security is traded
     *
     * @return the value as it was sent
     */
    public short marketIndicatorRaw() {
        return (short) (buffer.getByte(offset + MARKET_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * To be combined with PrevDayCapitalTraded
     *
     * @return the value
     */
    public short prevDayCapitalTradedScaleCode() {
        return (short) (buffer.getByte(offset + PREV_DAY_CAPITAL_TRADED_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Tax deduction code to which the security belongs
     *
     * @return the value, or null when the protocol declares none for {@link #taxCodeRaw()}
     */
    public TaxCode taxCode() {
        return TaxCode.get(taxCodeRaw());
    }

    /**
     * Tax deduction code to which the security belongs
     *
     * @return the value as it was sent
     */
    public short taxCodeRaw() {
        return (short) (buffer.getByte(offset + TAX_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with NomMkdtPrice
     *
     * @return the value
     */
    public short nomMkdtPriceScaleCode() {
        return (short) (buffer.getByte(offset + NOM_MKDT_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with LotSize
     *
     * @return the value
     */
    public short lotSizeScaleCode() {
        return (short) (buffer.getByte(offset + LOT_SIZE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with FixPriceTick
     *
     * @return the value
     */
    public short fixPriceTickScaleCode() {
        return (short) (buffer.getByte(offset + FIX_PRICE_TICK_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Mnemonic code of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mnemo() {
        return mnemoView.wrap(buffer, offset + MNEMO_OFFSET);
    }

    /**
     * Mnemonic code of the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mnemoRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MNEMO_OFFSET);
    }

    /**
     * Trading code of the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCode() {
        return tradingCodeView.wrap(buffer, offset + TRADING_CODE_OFFSET);
    }

    /**
     * The specified price of an option contract at which the contract may be exercised, whereby a call option buyer can buy the underlying or a put option buyer can sell the underlying
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Code for the currency of the strike price applied for an instrument whose maturity is reached (ISO 4217-3A)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikeCurrency() {
        return strikeCurrencyView.wrap(buffer, offset + STRIKE_CURRENCY_OFFSET);
    }

    /**
     * Code for the currency of the strike price applied for an instrument whose maturity is reached (ISO 4217-3A)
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
     * To be combined with StrikePrice
     *
     * @return the value
     */
    public short strikeScaleCode() {
        return (short) (buffer.getByte(offset + STRIKE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Change ratio coefficient of currency applied to instrument: Used in conjunction with one of the change rate indicators in order to apply this coefficient to a currency among two available currencies defined for the instrument: - Trading currency - Currency code of strike price for Derivative Instrument The currency to which this coefficient will be applied depends on just one of the two values set to the related indicators (defined below in the integrity constraints)
     *
     * @return the value
     */
    public long currencyCoef() {
        return Codec.getIntBE(buffer, offset + CURRENCY_COEF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * To be combined with CurrencyCoef
     *
     * @return the value
     */
    public short currencyCoefScaleCode() {
        return (short) (buffer.getByte(offset + CURRENCY_COEF_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Change rate indicator for currency of Instrument Traded Price: Indicates if the change rate will be applied to the currency defined for traded prices of the instrument
     *
     * @return the value
     */
    public short tradingCurrencyIndicator() {
        return (short) (buffer.getByte(offset + TRADING_CURRENCY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Change rate indicator for currency of the strike price Indicates if the change rate will be applied to the currency defined for strike prices of the instrument
     *
     * @return the value
     */
    public short strikeCurrencyIndicator() {
        return (short) (buffer.getByte(offset + STRIKE_CURRENCY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Qatar Exchange only: Market segment
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegment() {
        return marketSegmentView.wrap(buffer, offset + MARKET_SEGMENT_OFFSET);
    }

    /**
     * Qatar Exchange only: Market segment
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketSegmentRaw() {
        return (Codec.getShortBE(buffer, offset + MARKET_SEGMENT_OFFSET) & 0xFFFFL);
    }

    /**
     * Qatar Exchange only: Indicates which trading algorithm is used
     *
     * @return the value, or null when the protocol declares none for {@link #algoRaw()}
     */
    public Algo algo() {
        return Algo.get(algoRaw());
    }

    /**
     * Qatar Exchange only: Indicates which trading algorithm is used
     *
     * @return the value as it was sent
     */
    public char algoRaw() {
        return (char) (buffer.getByte(offset + ALGO_OFFSET) & 0xFF);
    }

    /**
     * Qatar Exchange only: Instrument name in local language (Arabic character set ISO-8859-6 for QE)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView localName() {
        return localNameView.wrap(buffer, offset + LOCAL_NAME_OFFSET);
    }

    /**
     * Qatar Exchange only: Instrument trade amount under which a trade is considered as small
     *
     * @return the value
     */
    public long smallTrade() {
        return Codec.getIntBE(buffer, offset + SMALL_TRADE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", lastAdjPrice=").append(lastAdjPrice());
        builder.append(", systemId=").append(systemId());
        builder.append(", prevVolumeTraded=").append(prevVolumeTraded());
        builder.append(", fixPriceTick=").append(fixPriceTick());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", stockExchangeCode=").append(stockExchangeCode());
        builder.append(", typeOfInstrument=").append(typeOfInstrument());
        builder.append(", eventDate=").append(eventDate());
        builder.append(", instrumentName=").append(instrumentName());
        PeriodIndicator periodIndicator = periodIndicator();
        if (periodIndicator == null) {
            builder.append(", periodIndicator=").append(periodIndicatorRaw());
        }
        else {
            builder.append(", periodIndicator=").append(periodIndicator.name());
        }
        builder.append(", typeOfMarketAdmission=").append(typeOfMarketAdmission());
        builder.append(", issuingCountryCode=").append(issuingCountryCode());
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", instrumentGroupCode=").append(instrumentGroupCode());
        InstrumentCategory instrumentCategory = instrumentCategory();
        if (instrumentCategory == null) {
            builder.append(", instrumentCategory=").append(instrumentCategoryRaw());
        }
        else {
            builder.append(", instrumentCategory=").append(instrumentCategory.name());
        }
        builder.append(", instrumentCode=").append(instrumentCode());
        builder.append(", dateOfLastTrade=");
        Codec.appendText(builder, buffer, offset + DATE_OF_LAST_TRADE_OFFSET, 8);
        builder.append(", underlyingRepoIsinCode=").append(underlyingRepoIsinCode());
        builder.append(", repoExpiryDate=").append(repoExpiryDate());
        builder.append(", firstSettlementDate=");
        Codec.appendText(builder, buffer, offset + FIRST_SETTLEMENT_DATE_OFFSET, 8);
        TypeOfDerivatives typeOfDerivatives = typeOfDerivatives();
        if (typeOfDerivatives == null) {
            builder.append(", typeOfDerivatives=").append(typeOfDerivativesRaw());
        }
        else {
            builder.append(", typeOfDerivatives=").append(typeOfDerivatives.name());
        }
        builder.append(", bicDepositary=").append(bicDepositary());
        builder.append(", icb=").append(icb());
        builder.append(", mic=").append(mic());
        builder.append(", underlyingWisinCode=").append(underlyingWisinCode());
        builder.append(", depositaryList=").append(depositaryList());
        builder.append(", mainDepositary=").append(mainDepositary());
        builder.append(", typeOfCorporateEvent=").append(typeOfCorporateEvent());
        builder.append(", timeLagEuronextUtc=").append(timeLagEuronextUtc());
        builder.append(", timeLagMiFidRegUtc=").append(timeLagMiFidRegUtc());
        builder.append(", cfi=").append(cfi());
        builder.append(", quantityNotation=").append(quantityNotation());
        builder.append(", indexSetOfVarPriceTick=").append(indexSetOfVarPriceTick());
        builder.append(", marketFeedCode=").append(marketFeedCode());
        builder.append(", micList=").append(micList());
        builder.append(", industryCode=").append(industryCode());
        builder.append(", industryText=").append(industryText());
        builder.append(", financialMarketCode=").append(financialMarketCode());
        builder.append(", usIndicators=").append(usIndicators());
        builder.append(", prevDayCapitalTraded=").append(Long.toUnsignedString(prevDayCapitalTraded()));
        builder.append(", nomMktPrice=").append(Long.toUnsignedString(nomMktPrice()));
        builder.append(", lotSize=").append(Long.toUnsignedString(lotSize()));
        builder.append(", numberInstrumentCirc=").append(Long.toUnsignedString(numberInstrumentCirc()));
        builder.append(", sharesOut=").append(Long.toUnsignedString(sharesOut()));
        builder.append(", authShares=").append(Long.toUnsignedString(authShares()));
        builder.append(", headingNumber=").append(headingNumber());
        builder.append(", sectionNumber=").append(sectionNumber());
        RepoIndicator repoIndicator = repoIndicator();
        if (repoIndicator == null) {
            builder.append(", repoIndicator=").append(repoIndicatorRaw());
        }
        else {
            builder.append(", repoIndicator=").append(repoIndicator.name());
        }
        builder.append(", lastAdjPriceScaleCode=").append(lastAdjPriceScaleCode());
        TypeOfUnitExp typeOfUnitExp = typeOfUnitExp();
        if (typeOfUnitExp == null) {
            builder.append(", typeOfUnitExp=").append(typeOfUnitExpRaw());
        }
        else {
            builder.append(", typeOfUnitExp=").append(typeOfUnitExp.name());
        }
        MarketIndicator marketIndicator = marketIndicator();
        if (marketIndicator == null) {
            builder.append(", marketIndicator=").append(marketIndicatorRaw());
        }
        else {
            builder.append(", marketIndicator=").append(marketIndicator.name());
        }
        builder.append(", prevDayCapitalTradedScaleCode=").append(prevDayCapitalTradedScaleCode());
        TaxCode taxCode = taxCode();
        if (taxCode == null) {
            builder.append(", taxCode=").append(taxCodeRaw());
        }
        else {
            builder.append(", taxCode=").append(taxCode.name());
        }
        builder.append(", nomMkdtPriceScaleCode=").append(nomMkdtPriceScaleCode());
        builder.append(", lotSizeScaleCode=").append(lotSizeScaleCode());
        builder.append(", fixPriceTickScaleCode=").append(fixPriceTickScaleCode());
        builder.append(", mnemo=").append(mnemo());
        builder.append(", tradingCode=").append(tradingCode());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", strikeCurrency=").append(strikeCurrency());
        builder.append(", strikeScaleCode=").append(strikeScaleCode());
        builder.append(", currencyCoef=").append(currencyCoef());
        builder.append(", currencyCoefScaleCode=").append(currencyCoefScaleCode());
        builder.append(", tradingCurrencyIndicator=").append(tradingCurrencyIndicator());
        builder.append(", strikeCurrencyIndicator=").append(strikeCurrencyIndicator());
        builder.append(", marketSegment=").append(marketSegment());
        Algo algo = algo();
        if (algo == null) {
            builder.append(", algo=").append(algoRaw());
        }
        else {
            builder.append(", algo=").append(algo.name());
        }
        builder.append(", localName=").append(localName());
        builder.append(", smallTrade=").append(smallTrade());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
