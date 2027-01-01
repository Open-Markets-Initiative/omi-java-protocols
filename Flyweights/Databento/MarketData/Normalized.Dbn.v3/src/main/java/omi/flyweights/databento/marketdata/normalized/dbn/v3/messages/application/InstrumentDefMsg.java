package omi.flyweights.databento.marketdata.normalized.dbn.v3.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.InstrumentClass;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.LegInstrumentClass;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.LegSide;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.MatchAlgorithm;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.SecurityUpdateAction;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.UserDefinedInstrument;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Codec;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Message;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.TextView;

/**
 * Represents the InstrumentDefMsg message from the Normalized protocol.
 *
 * <p>
 * A definition of an instrument; the record of the definition schema
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentDefMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Def Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 504;

    /**
     * Where {@link #tsRecv()} starts, from the message's start.
     */
    public static final int TS_RECV_OFFSET = 0;

    /**
     * Where {@link #minPriceIncrement()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_OFFSET = 8;

    /**
     * The decimal places of {@link #minPriceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_DECIMALS = 9;

    /**
     * Where {@link #displayFactor()} starts, from the message's start.
     */
    public static final int DISPLAY_FACTOR_OFFSET = 16;

    /**
     * The decimal places of {@link #displayFactor()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_FACTOR_DECIMALS = 9;

    /**
     * Where {@link #expiration()} starts, from the message's start.
     */
    public static final int EXPIRATION_OFFSET = 24;

    /**
     * Where {@link #activation()} starts, from the message's start.
     */
    public static final int ACTIVATION_OFFSET = 32;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #maxPriceVariation()} starts, from the message's start.
     */
    public static final int MAX_PRICE_VARIATION_OFFSET = 56;

    /**
     * The decimal places of {@link #maxPriceVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_VARIATION_DECIMALS = 9;

    /**
     * Where {@link #unitOfMeasureQty()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_QTY_OFFSET = 64;

    /**
     * The decimal places of {@link #unitOfMeasureQty()}: its raw integer is the value times ten to this power.
     */
    public static final int UNIT_OF_MEASURE_QTY_DECIMALS = 9;

    /**
     * Where {@link #minPriceIncrementAmount()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_AMOUNT_OFFSET = 72;

    /**
     * The decimal places of {@link #minPriceIncrementAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_AMOUNT_DECIMALS = 9;

    /**
     * Where {@link #priceRatio()} starts, from the message's start.
     */
    public static final int PRICE_RATIO_OFFSET = 80;

    /**
     * The decimal places of {@link #priceRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_RATIO_DECIMALS = 9;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 88;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #rawInstrumentId()} starts, from the message's start.
     */
    public static final int RAW_INSTRUMENT_ID_OFFSET = 96;

    /**
     * Where {@link #legPrice()} starts, from the message's start.
     */
    public static final int LEG_PRICE_OFFSET = 104;

    /**
     * The decimal places of {@link #legPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_DECIMALS = 9;

    /**
     * Where {@link #legDelta()} starts, from the message's start.
     */
    public static final int LEG_DELTA_OFFSET = 112;

    /**
     * The decimal places of {@link #legDelta()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_DELTA_DECIMALS = 9;

    /**
     * Where {@link #instAttribValue()} starts, from the message's start.
     */
    public static final int INST_ATTRIB_VALUE_OFFSET = 120;

    /**
     * Where {@link #underlyingId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OFFSET = 124;

    /**
     * Where {@link #marketDepthImplied()} starts, from the message's start.
     */
    public static final int MARKET_DEPTH_IMPLIED_OFFSET = 128;

    /**
     * Where {@link #marketDepth()} starts, from the message's start.
     */
    public static final int MARKET_DEPTH_OFFSET = 132;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 136;

    /**
     * Where {@link #maxTradeVol()} starts, from the message's start.
     */
    public static final int MAX_TRADE_VOL_OFFSET = 140;

    /**
     * Where {@link #minLotSize()} starts, from the message's start.
     */
    public static final int MIN_LOT_SIZE_OFFSET = 144;

    /**
     * Where {@link #minLotSizeBlock()} starts, from the message's start.
     */
    public static final int MIN_LOT_SIZE_BLOCK_OFFSET = 148;

    /**
     * Where {@link #minLotSizeRoundLot()} starts, from the message's start.
     */
    public static final int MIN_LOT_SIZE_ROUND_LOT_OFFSET = 152;

    /**
     * Where {@link #minTradeVol()} starts, from the message's start.
     */
    public static final int MIN_TRADE_VOL_OFFSET = 156;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 160;

    /**
     * Where {@link #decayQuantity()} starts, from the message's start.
     */
    public static final int DECAY_QUANTITY_OFFSET = 164;

    /**
     * Where {@link #originalContractSize()} starts, from the message's start.
     */
    public static final int ORIGINAL_CONTRACT_SIZE_OFFSET = 168;

    /**
     * Where {@link #legInstrumentId()} starts, from the message's start.
     */
    public static final int LEG_INSTRUMENT_ID_OFFSET = 172;

    /**
     * Where {@link #legRatioPriceNumerator()} starts, from the message's start.
     */
    public static final int LEG_RATIO_PRICE_NUMERATOR_OFFSET = 176;

    /**
     * Where {@link #legRatioPriceDenominator()} starts, from the message's start.
     */
    public static final int LEG_RATIO_PRICE_DENOMINATOR_OFFSET = 180;

    /**
     * Where {@link #legRatioQtyNumerator()} starts, from the message's start.
     */
    public static final int LEG_RATIO_QTY_NUMERATOR_OFFSET = 184;

    /**
     * Where {@link #legRatioQtyDenominator()} starts, from the message's start.
     */
    public static final int LEG_RATIO_QTY_DENOMINATOR_OFFSET = 188;

    /**
     * Where {@link #legUnderlyingId()} starts, from the message's start.
     */
    public static final int LEG_UNDERLYING_ID_OFFSET = 192;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 196;

    /**
     * Where {@link #maturityYear()} starts, from the message's start.
     */
    public static final int MATURITY_YEAR_OFFSET = 198;

    /**
     * Where {@link #decayStartDate()} starts, from the message's start.
     */
    public static final int DECAY_START_DATE_OFFSET = 200;

    /**
     * Where {@link #channel()} starts, from the message's start.
     */
    public static final int CHANNEL_OFFSET = 202;

    /**
     * Where {@link #legCount()} starts, from the message's start.
     */
    public static final int LEG_COUNT_OFFSET = 204;

    /**
     * Where {@link #legIndex()} starts, from the message's start.
     */
    public static final int LEG_INDEX_OFFSET = 206;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 208;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 212;

    /**
     * Where {@link #secsubtype()} starts, from the message's start.
     */
    public static final int SECSUBTYPE_OFFSET = 216;

    /**
     * Where {@link #rawSymbol()} starts, from the message's start.
     */
    public static final int RAW_SYMBOL_OFFSET = 222;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 293;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 314;

    /**
     * Where {@link #asset()} starts, from the message's start.
     */
    public static final int ASSET_OFFSET = 319;

    /**
     * Where {@link #cfi()} starts, from the message's start.
     */
    public static final int CFI_OFFSET = 330;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 337;

    /**
     * Where {@link #unitOfMeasure()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_OFFSET = 344;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 375;

    /**
     * Where {@link #strikePriceCurrency()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_CURRENCY_OFFSET = 396;

    /**
     * Where {@link #legRawSymbol()} starts, from the message's start.
     */
    public static final int LEG_RAW_SYMBOL_OFFSET = 400;

    /**
     * Where {@link #instrumentClass()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_OFFSET = 471;

    /**
     * Where {@link #matchAlgorithm()} starts, from the message's start.
     */
    public static final int MATCH_ALGORITHM_OFFSET = 472;

    /**
     * Where {@link #mainFraction()} starts, from the message's start.
     */
    public static final int MAIN_FRACTION_OFFSET = 473;

    /**
     * Where {@link #priceDisplayFormat()} starts, from the message's start.
     */
    public static final int PRICE_DISPLAY_FORMAT_OFFSET = 474;

    /**
     * Where {@link #subFraction()} starts, from the message's start.
     */
    public static final int SUB_FRACTION_OFFSET = 475;

    /**
     * Where {@link #underlyingProduct()} starts, from the message's start.
     */
    public static final int UNDERLYING_PRODUCT_OFFSET = 476;

    /**
     * Where {@link #securityUpdateAction()} starts, from the message's start.
     */
    public static final int SECURITY_UPDATE_ACTION_OFFSET = 477;

    /**
     * Where {@link #maturityMonth()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_OFFSET = 478;

    /**
     * Where {@link #maturityDay()} starts, from the message's start.
     */
    public static final int MATURITY_DAY_OFFSET = 479;

    /**
     * Where {@link #maturityWeek()} starts, from the message's start.
     */
    public static final int MATURITY_WEEK_OFFSET = 480;

    /**
     * Where {@link #userDefinedInstrument()} starts, from the message's start.
     */
    public static final int USER_DEFINED_INSTRUMENT_OFFSET = 481;

    /**
     * Where {@link #contractMultiplierUnit()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_UNIT_OFFSET = 482;

    /**
     * Where {@link #flowScheduleType()} starts, from the message's start.
     */
    public static final int FLOW_SCHEDULE_TYPE_OFFSET = 483;

    /**
     * Where {@link #tickRule()} starts, from the message's start.
     */
    public static final int TICK_RULE_OFFSET = 484;

    /**
     * Where {@link #legInstrumentClass()} starts, from the message's start.
     */
    public static final int LEG_INSTRUMENT_CLASS_OFFSET = 485;

    /**
     * Where {@link #legSide()} starts, from the message's start.
     */
    public static final int LEG_SIDE_OFFSET = 486;

    private final TextView currencyView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView settlCurrencyView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView secsubtypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView rawSymbolView = new TextView(71, (byte) '\u0000', false, true);

    private final TextView groupView = new TextView(21, (byte) '\u0000', false, true);

    private final TextView exchangeView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView assetView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView cfiView = new TextView(7, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(7, (byte) '\u0000', false, true);

    private final TextView unitOfMeasureView = new TextView(31, (byte) '\u0000', false, true);

    private final TextView underlyingView = new TextView(21, (byte) '\u0000', false, true);

    private final TextView strikePriceCurrencyView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView legRawSymbolView = new TextView(71, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentDefMsg() {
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
     * The capture-server-received timestamp expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tsRecv() {
        return Codec.getLongLE(buffer, offset + TS_RECV_OFFSET);
    }

    /**
     * The min price increment, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_DECIMALS
     */
    public long minPriceIncrement() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_OFFSET);
    }

    /**
     * The display factor, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_FACTOR_DECIMALS
     */
    public long displayFactor() {
        return Codec.getLongLE(buffer, offset + DISPLAY_FACTOR_OFFSET);
    }

    /**
     * The last eligible trade time expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expiration() {
        return Codec.getLongLE(buffer, offset + EXPIRATION_OFFSET);
    }

    /**
     * The time of instrument activation expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long activation() {
        return Codec.getLongLE(buffer, offset + ACTIVATION_OFFSET);
    }

    /**
     * The high limit price, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * The low limit price, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * The max price variation, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_VARIATION_DECIMALS
     */
    public long maxPriceVariation() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_VARIATION_OFFSET);
    }

    /**
     * The unit of measure qty, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of UNIT_OF_MEASURE_QTY_DECIMALS
     */
    public long unitOfMeasureQty() {
        return Codec.getLongLE(buffer, offset + UNIT_OF_MEASURE_QTY_OFFSET);
    }

    /**
     * The min price increment amount, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_AMOUNT_DECIMALS
     */
    public long minPriceIncrementAmount() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_AMOUNT_OFFSET);
    }

    /**
     * The price ratio, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of PRICE_RATIO_DECIMALS
     */
    public long priceRatio() {
        return Codec.getLongLE(buffer, offset + PRICE_RATIO_OFFSET);
    }

    /**
     * The strike price, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * The instrument ID assigned by the publisher; may be the same as instrument_id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long rawInstrumentId() {
        return Codec.getLongLE(buffer, offset + RAW_INSTRUMENT_ID_OFFSET);
    }

    /**
     * The leg price, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_DECIMALS
     */
    public long legPrice() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OFFSET);
    }

    /**
     * The leg delta, where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of LEG_DELTA_DECIMALS
     */
    public long legDelta() {
        return Codec.getLongLE(buffer, offset + LEG_DELTA_OFFSET);
    }

    /**
     * A bitmap of instrument eligibility attributes; venue-specific
     *
     * @return the value
     */
    public int instAttribValue() {
        return Codec.getIntLE(buffer, offset + INST_ATTRIB_VALUE_OFFSET);
    }

    /**
     * The underlying id
     *
     * @return the value
     */
    public long underlyingId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The market depth implied
     *
     * @return the value
     */
    public int marketDepthImplied() {
        return Codec.getIntLE(buffer, offset + MARKET_DEPTH_IMPLIED_OFFSET);
    }

    /**
     * The market depth
     *
     * @return the value
     */
    public int marketDepth() {
        return Codec.getIntLE(buffer, offset + MARKET_DEPTH_OFFSET);
    }

    /**
     * The market segment id
     *
     * @return the value
     */
    public long marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The max trade vol
     *
     * @return the value
     */
    public long maxTradeVol() {
        return Codec.getIntLE(buffer, offset + MAX_TRADE_VOL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The min lot size
     *
     * @return the value
     */
    public int minLotSize() {
        return Codec.getIntLE(buffer, offset + MIN_LOT_SIZE_OFFSET);
    }

    /**
     * The min lot size block
     *
     * @return the value
     */
    public int minLotSizeBlock() {
        return Codec.getIntLE(buffer, offset + MIN_LOT_SIZE_BLOCK_OFFSET);
    }

    /**
     * The min lot size round lot
     *
     * @return the value
     */
    public int minLotSizeRoundLot() {
        return Codec.getIntLE(buffer, offset + MIN_LOT_SIZE_ROUND_LOT_OFFSET);
    }

    /**
     * The min trade vol
     *
     * @return the value
     */
    public long minTradeVol() {
        return Codec.getIntLE(buffer, offset + MIN_TRADE_VOL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The contract multiplier
     *
     * @return the value
     */
    public int contractMultiplier() {
        return Codec.getIntLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * The decay quantity
     *
     * @return the value
     */
    public int decayQuantity() {
        return Codec.getIntLE(buffer, offset + DECAY_QUANTITY_OFFSET);
    }

    /**
     * The original contract size
     *
     * @return the value
     */
    public int originalContractSize() {
        return Codec.getIntLE(buffer, offset + ORIGINAL_CONTRACT_SIZE_OFFSET);
    }

    /**
     * The leg instrument id
     *
     * @return the value
     */
    public long legInstrumentId() {
        return Codec.getIntLE(buffer, offset + LEG_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The leg ratio price numerator
     *
     * @return the value
     */
    public int legRatioPriceNumerator() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_PRICE_NUMERATOR_OFFSET);
    }

    /**
     * The leg ratio price denominator
     *
     * @return the value
     */
    public int legRatioPriceDenominator() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_PRICE_DENOMINATOR_OFFSET);
    }

    /**
     * The leg ratio qty numerator
     *
     * @return the value
     */
    public int legRatioQtyNumerator() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_NUMERATOR_OFFSET);
    }

    /**
     * The leg ratio qty denominator
     *
     * @return the value
     */
    public int legRatioQtyDenominator() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_DENOMINATOR_OFFSET);
    }

    /**
     * The leg underlying id
     *
     * @return the value
     */
    public long legUnderlyingId() {
        return Codec.getIntLE(buffer, offset + LEG_UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The appl id
     *
     * @return the value
     */
    public short applId() {
        return Codec.getShortLE(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * The maturity year
     *
     * @return the value
     */
    public int maturityYear() {
        return Codec.getShortLE(buffer, offset + MATURITY_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * The decay start date
     *
     * @return the value
     */
    public int decayStartDate() {
        return Codec.getShortLE(buffer, offset + DECAY_START_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * The channel ID assigned by Databento as an incrementing integer starting at zero
     *
     * @return the value
     */
    public int channel() {
        return Codec.getShortLE(buffer, offset + CHANNEL_OFFSET) & 0xFFFF;
    }

    /**
     * The leg count
     *
     * @return the value
     */
    public int legCount() {
        return Codec.getShortLE(buffer, offset + LEG_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * The leg index
     *
     * @return the value
     */
    public int legIndex() {
        return Codec.getShortLE(buffer, offset + LEG_INDEX_OFFSET) & 0xFFFF;
    }

    /**
     * The currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * The currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return (Codec.getIntBE(buffer, offset + CURRENCY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The settl currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlCurrency() {
        return settlCurrencyView.wrap(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * The settl currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlCurrencyRaw() {
        return (Codec.getIntBE(buffer, offset + SETTL_CURRENCY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The secsubtype
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secsubtype() {
        return secsubtypeView.wrap(buffer, offset + SECSUBTYPE_OFFSET);
    }

    /**
     * The secsubtype
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long secsubtypeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECSUBTYPE_OFFSET);
    }

    /**
     * The raw symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rawSymbol() {
        return rawSymbolView.wrap(buffer, offset + RAW_SYMBOL_OFFSET);
    }

    /**
     * The group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * The exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchange() {
        return exchangeView.wrap(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * The exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + EXCHANGE_OFFSET);
    }

    /**
     * The asset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView asset() {
        return assetView.wrap(buffer, offset + ASSET_OFFSET);
    }

    /**
     * The cfi
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfi() {
        return cfiView.wrap(buffer, offset + CFI_OFFSET);
    }

    /**
     * The cfi
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiRaw() {
        return Codec.getUnsigned7BE(buffer, offset + CFI_OFFSET);
    }

    /**
     * The security type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * The security type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return Codec.getUnsigned7BE(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * The unit of measure
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView unitOfMeasure() {
        return unitOfMeasureView.wrap(buffer, offset + UNIT_OF_MEASURE_OFFSET);
    }

    /**
     * The underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * The strike price currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strikePriceCurrency() {
        return strikePriceCurrencyView.wrap(buffer, offset + STRIKE_PRICE_CURRENCY_OFFSET);
    }

    /**
     * The strike price currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strikePriceCurrencyRaw() {
        return (Codec.getIntBE(buffer, offset + STRIKE_PRICE_CURRENCY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The leg raw symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legRawSymbol() {
        return legRawSymbolView.wrap(buffer, offset + LEG_RAW_SYMBOL_OFFSET);
    }

    /**
     * The classification of the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentClassRaw()}
     */
    public InstrumentClass instrumentClass() {
        return InstrumentClass.get(instrumentClassRaw());
    }

    /**
     * The classification of the instrument
     *
     * @return the value as it was sent
     */
    public char instrumentClassRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_CLASS_OFFSET) & 0xFF);
    }

    /**
     * The matching algorithm used for the instrument, typically FIFO
     *
     * @return the value, or null when the protocol declares none for {@link #matchAlgorithmRaw()}
     */
    public MatchAlgorithm matchAlgorithm() {
        return MatchAlgorithm.get(matchAlgorithmRaw());
    }

    /**
     * The matching algorithm used for the instrument, typically FIFO
     *
     * @return the value as it was sent
     */
    public char matchAlgorithmRaw() {
        return (char) (buffer.getByte(offset + MATCH_ALGORITHM_OFFSET) & 0xFF);
    }

    /**
     * The main fraction
     *
     * @return the value
     */
    public short mainFraction() {
        return (short) (buffer.getByte(offset + MAIN_FRACTION_OFFSET) & 0xFF);
    }

    /**
     * The price display format
     *
     * @return the value
     */
    public short priceDisplayFormat() {
        return (short) (buffer.getByte(offset + PRICE_DISPLAY_FORMAT_OFFSET) & 0xFF);
    }

    /**
     * The sub fraction
     *
     * @return the value
     */
    public short subFraction() {
        return (short) (buffer.getByte(offset + SUB_FRACTION_OFFSET) & 0xFF);
    }

    /**
     * The underlying product
     *
     * @return the value
     */
    public short underlyingProduct() {
        return (short) (buffer.getByte(offset + UNDERLYING_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the instrument definition has been added, modified, or deleted
     *
     * @return the value, or null when the protocol declares none for {@link #securityUpdateActionRaw()}
     */
    public SecurityUpdateAction securityUpdateAction() {
        return SecurityUpdateAction.get(securityUpdateActionRaw());
    }

    /**
     * Indicates if the instrument definition has been added, modified, or deleted
     *
     * @return the value as it was sent
     */
    public char securityUpdateActionRaw() {
        return (char) (buffer.getByte(offset + SECURITY_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * The maturity month
     *
     * @return the value
     */
    public short maturityMonth() {
        return (short) (buffer.getByte(offset + MATURITY_MONTH_OFFSET) & 0xFF);
    }

    /**
     * The maturity day
     *
     * @return the value
     */
    public short maturityDay() {
        return (short) (buffer.getByte(offset + MATURITY_DAY_OFFSET) & 0xFF);
    }

    /**
     * The maturity week
     *
     * @return the value
     */
    public short maturityWeek() {
        return (short) (buffer.getByte(offset + MATURITY_WEEK_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the instrument is user defined
     *
     * @return the value, or null when the protocol declares none for {@link #userDefinedInstrumentRaw()}
     */
    public UserDefinedInstrument userDefinedInstrument() {
        return UserDefinedInstrument.get(userDefinedInstrumentRaw());
    }

    /**
     * Indicates if the instrument is user defined
     *
     * @return the value as it was sent
     */
    public char userDefinedInstrumentRaw() {
        return (char) (buffer.getByte(offset + USER_DEFINED_INSTRUMENT_OFFSET) & 0xFF);
    }

    /**
     * The contract multiplier unit
     *
     * @return the value
     */
    public byte contractMultiplierUnit() {
        return buffer.getByte(offset + CONTRACT_MULTIPLIER_UNIT_OFFSET);
    }

    /**
     * The flow schedule type
     *
     * @return the value
     */
    public byte flowScheduleType() {
        return buffer.getByte(offset + FLOW_SCHEDULE_TYPE_OFFSET);
    }

    /**
     * The tick rule
     *
     * @return the value
     */
    public short tickRule() {
        return (short) (buffer.getByte(offset + TICK_RULE_OFFSET) & 0xFF);
    }

    /**
     * The classification of the leg instrument
     *
     * @return the value, or null when the protocol declares none for {@link #legInstrumentClassRaw()}
     */
    public LegInstrumentClass legInstrumentClass() {
        return LegInstrumentClass.get(legInstrumentClassRaw());
    }

    /**
     * The classification of the leg instrument
     *
     * @return the value as it was sent
     */
    public char legInstrumentClassRaw() {
        return (char) (buffer.getByte(offset + LEG_INSTRUMENT_CLASS_OFFSET) & 0xFF);
    }

    /**
     * The side taken for the leg when purchasing the spread
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * The side taken for the leg when purchasing the spread
     *
     * @return the value as it was sent
     */
    public char legSideRaw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tsRecv=").append(tsRecv());
        builder.append(", minPriceIncrement=").append(minPriceIncrement());
        builder.append(", displayFactor=").append(displayFactor());
        builder.append(", expiration=").append(expiration());
        builder.append(", activation=").append(activation());
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        builder.append(", maxPriceVariation=").append(maxPriceVariation());
        builder.append(", unitOfMeasureQty=").append(unitOfMeasureQty());
        builder.append(", minPriceIncrementAmount=").append(minPriceIncrementAmount());
        builder.append(", priceRatio=").append(priceRatio());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", rawInstrumentId=").append(Long.toUnsignedString(rawInstrumentId()));
        builder.append(", legPrice=").append(legPrice());
        builder.append(", legDelta=").append(legDelta());
        builder.append(", instAttribValue=").append(instAttribValue());
        builder.append(", underlyingId=").append(underlyingId());
        builder.append(", marketDepthImplied=").append(marketDepthImplied());
        builder.append(", marketDepth=").append(marketDepth());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", maxTradeVol=").append(maxTradeVol());
        builder.append(", minLotSize=").append(minLotSize());
        builder.append(", minLotSizeBlock=").append(minLotSizeBlock());
        builder.append(", minLotSizeRoundLot=").append(minLotSizeRoundLot());
        builder.append(", minTradeVol=").append(minTradeVol());
        builder.append(", contractMultiplier=").append(contractMultiplier());
        builder.append(", decayQuantity=").append(decayQuantity());
        builder.append(", originalContractSize=").append(originalContractSize());
        builder.append(", legInstrumentId=").append(legInstrumentId());
        builder.append(", legRatioPriceNumerator=").append(legRatioPriceNumerator());
        builder.append(", legRatioPriceDenominator=").append(legRatioPriceDenominator());
        builder.append(", legRatioQtyNumerator=").append(legRatioQtyNumerator());
        builder.append(", legRatioQtyDenominator=").append(legRatioQtyDenominator());
        builder.append(", legUnderlyingId=").append(legUnderlyingId());
        builder.append(", applId=").append(applId());
        builder.append(", maturityYear=").append(maturityYear());
        builder.append(", decayStartDate=").append(decayStartDate());
        builder.append(", channel=").append(channel());
        builder.append(", legCount=").append(legCount());
        builder.append(", legIndex=").append(legIndex());
        builder.append(", currency=").append(currency());
        builder.append(", settlCurrency=").append(settlCurrency());
        builder.append(", secsubtype=").append(secsubtype());
        builder.append(", rawSymbol=").append(rawSymbol());
        builder.append(", group=").append(group());
        builder.append(", exchange=").append(exchange());
        builder.append(", asset=").append(asset());
        builder.append(", cfi=").append(cfi());
        builder.append(", securityType=").append(securityType());
        builder.append(", unitOfMeasure=").append(unitOfMeasure());
        builder.append(", underlying=").append(underlying());
        builder.append(", strikePriceCurrency=").append(strikePriceCurrency());
        builder.append(", legRawSymbol=").append(legRawSymbol());
        InstrumentClass instrumentClass = instrumentClass();
        if (instrumentClass == null) {
            builder.append(", instrumentClass=").append(instrumentClassRaw());
        }
        else {
            builder.append(", instrumentClass=").append(instrumentClass.name());
        }
        MatchAlgorithm matchAlgorithm = matchAlgorithm();
        if (matchAlgorithm == null) {
            builder.append(", matchAlgorithm=").append(matchAlgorithmRaw());
        }
        else {
            builder.append(", matchAlgorithm=").append(matchAlgorithm.name());
        }
        builder.append(", mainFraction=").append(mainFraction());
        builder.append(", priceDisplayFormat=").append(priceDisplayFormat());
        builder.append(", subFraction=").append(subFraction());
        builder.append(", underlyingProduct=").append(underlyingProduct());
        SecurityUpdateAction securityUpdateAction = securityUpdateAction();
        if (securityUpdateAction == null) {
            builder.append(", securityUpdateAction=").append(securityUpdateActionRaw());
        }
        else {
            builder.append(", securityUpdateAction=").append(securityUpdateAction.name());
        }
        builder.append(", maturityMonth=").append(maturityMonth());
        builder.append(", maturityDay=").append(maturityDay());
        builder.append(", maturityWeek=").append(maturityWeek());
        UserDefinedInstrument userDefinedInstrument = userDefinedInstrument();
        if (userDefinedInstrument == null) {
            builder.append(", userDefinedInstrument=").append(userDefinedInstrumentRaw());
        }
        else {
            builder.append(", userDefinedInstrument=").append(userDefinedInstrument.name());
        }
        builder.append(", contractMultiplierUnit=").append(contractMultiplierUnit());
        builder.append(", flowScheduleType=").append(flowScheduleType());
        builder.append(", tickRule=").append(tickRule());
        LegInstrumentClass legInstrumentClass = legInstrumentClass();
        if (legInstrumentClass == null) {
            builder.append(", legInstrumentClass=").append(legInstrumentClassRaw());
        }
        else {
            builder.append(", legInstrumentClass=").append(legInstrumentClass.name());
        }
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
