package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.MarkerPctChangePrice;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.Market;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.StatusIndicator;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SymbolDelta;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SymbolGamma;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SymbolRho;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SymbolTheta;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SymbolVega;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Message;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.TextView;

/**
 * Represents the SessionSummaryMessage message from the MarketInformation protocol.
 *
 * <p>
 * This message contains statistical data
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SessionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Session Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 260;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 12;

    /**
     * Where {@link #multiplier()} starts, from the message's start.
     */
    public static final int MULTIPLIER_OFFSET = 16;

    /**
     * Where {@link #accumulatedInterest()} starts, from the message's start.
     */
    public static final int ACCUMULATED_INTEREST_OFFSET = 20;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 24;

    /**
     * Where {@link #maximumPrice()} starts, from the message's start.
     */
    public static final int MAXIMUM_PRICE_OFFSET = 28;

    /**
     * Where {@link #minimumPrice()} starts, from the message's start.
     */
    public static final int MINIMUM_PRICE_OFFSET = 32;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 36;

    /**
     * Where {@link #impliedVolatility()} starts, from the message's start.
     */
    public static final int IMPLIED_VOLATILITY_OFFSET = 40;

    /**
     * Where {@link #averageWeightedPrice()} starts, from the message's start.
     */
    public static final int AVERAGE_WEIGHTED_PRICE_OFFSET = 44;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 48;

    /**
     * Where {@link #pctChangePrice()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_PRICE_OFFSET = 52;

    /**
     * Where {@link #dividendRate()} starts, from the message's start.
     */
    public static final int DIVIDEND_RATE_OFFSET = 56;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 60;

    /**
     * Where {@link #settlementValue()} starts, from the message's start.
     */
    public static final int SETTLEMENT_VALUE_OFFSET = 64;

    /**
     * Where {@link #openPositions()} starts, from the message's start.
     */
    public static final int OPEN_POSITIONS_OFFSET = 72;

    /**
     * Where {@link #tradingVolume()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_OFFSET = 76;

    /**
     * Where {@link #transactionsNumber()} starts, from the message's start.
     */
    public static final int TRANSACTIONS_NUMBER_OFFSET = 80;

    /**
     * Where {@link #tradingValue()} starts, from the message's start.
     */
    public static final int TRADING_VALUE_OFFSET = 84;

    /**
     * Where {@link #currencyPrice()} starts, from the message's start.
     */
    public static final int CURRENCY_PRICE_OFFSET = 92;

    /**
     * Where {@link #delta()} starts, from the message's start.
     */
    public static final int DELTA_OFFSET = 96;

    /**
     * Where {@link #gamma()} starts, from the message's start.
     */
    public static final int GAMMA_OFFSET = 100;

    /**
     * Where {@link #rho()} starts, from the message's start.
     */
    public static final int RHO_OFFSET = 104;

    /**
     * Where {@link #theta()} starts, from the message's start.
     */
    public static final int THETA_OFFSET = 108;

    /**
     * Where {@link #vega()} starts, from the message's start.
     */
    public static final int VEGA_OFFSET = 112;

    /**
     * Where {@link #endTrading()} starts, from the message's start.
     */
    public static final int END_TRADING_OFFSET = 116;

    /**
     * Where {@link #numberOfInstruments()} starts, from the message's start.
     */
    public static final int NUMBER_OF_INSTRUMENTS_OFFSET = 120;

    /**
     * Where {@link #tradingValueCurrency()} starts, from the message's start.
     */
    public static final int TRADING_VALUE_CURRENCY_OFFSET = 124;

    /**
     * Where {@link #interestRate()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_OFFSET = 132;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 136;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 140;

    /**
     * Where {@link #shortSellingTradesNumber()} starts, from the message's start.
     */
    public static final int SHORT_SELLING_TRADES_NUMBER_OFFSET = 144;

    /**
     * Where {@link #volumeShortSellingTrades()} starts, from the message's start.
     */
    public static final int VOLUME_SHORT_SELLING_TRADES_OFFSET = 148;

    /**
     * Where {@link #valueShortSellingTrades()} starts, from the message's start.
     */
    public static final int VALUE_SHORT_SELLING_TRADES_OFFSET = 152;

    /**
     * Where {@link #lastTradeDate()} starts, from the message's start.
     */
    public static final int LAST_TRADE_DATE_OFFSET = 156;

    /**
     * Where {@link #lastTradePrice()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_OFFSET = 160;

    /**
     * Where {@link #blockTradesNumber()} starts, from the message's start.
     */
    public static final int BLOCK_TRADES_NUMBER_OFFSET = 164;

    /**
     * Where {@link #volumeBlockTrades()} starts, from the message's start.
     */
    public static final int VOLUME_BLOCK_TRADES_OFFSET = 168;

    /**
     * Where {@link #valueBlockTrades()} starts, from the message's start.
     */
    public static final int VALUE_BLOCK_TRADES_OFFSET = 172;

    /**
     * Where {@link #vwapBlocktrade()} starts, from the message's start.
     */
    public static final int VWAP_BLOCKTRADE_OFFSET = 176;

    /**
     * Where {@link #maximumBlockPrice()} starts, from the message's start.
     */
    public static final int MAXIMUM_BLOCK_PRICE_OFFSET = 180;

    /**
     * Where {@link #minimumBlockPrice()} starts, from the message's start.
     */
    public static final int MINIMUM_BLOCK_PRICE_OFFSET = 184;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 188;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 192;

    /**
     * Where {@link #multiplierScaleCode()} starts, from the message's start.
     */
    public static final int MULTIPLIER_SCALE_CODE_OFFSET = 194;

    /**
     * Where {@link #accumulatedInterestScaleCode()} starts, from the message's start.
     */
    public static final int ACCUMULATED_INTEREST_SCALE_CODE_OFFSET = 195;

    /**
     * Where {@link #openingPriceScaleCode()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_SCALE_CODE_OFFSET = 196;

    /**
     * Where {@link #maximumPriceScaleCode()} starts, from the message's start.
     */
    public static final int MAXIMUM_PRICE_SCALE_CODE_OFFSET = 197;

    /**
     * Where {@link #minimumPriceScaleCode()} starts, from the message's start.
     */
    public static final int MINIMUM_PRICE_SCALE_CODE_OFFSET = 198;

    /**
     * Where {@link #closingPriceScaleCode()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_SCALE_CODE_OFFSET = 199;

    /**
     * Where {@link #impliedVolatilityScaleCode()} starts, from the message's start.
     */
    public static final int IMPLIED_VOLATILITY_SCALE_CODE_OFFSET = 200;

    /**
     * Where {@link #averageWeightedPriceScaleCode()} starts, from the message's start.
     */
    public static final int AVERAGE_WEIGHTED_PRICE_SCALE_CODE_OFFSET = 201;

    /**
     * Where {@link #referencePriceScaleCode()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_SCALE_CODE_OFFSET = 202;

    /**
     * Where {@link #pctChangePriceScaleCode()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_PRICE_SCALE_CODE_OFFSET = 203;

    /**
     * Where {@link #dividendRateScaleCode()} starts, from the message's start.
     */
    public static final int DIVIDEND_RATE_SCALE_CODE_OFFSET = 204;

    /**
     * Where {@link #settlementPriceScaleCode()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_SCALE_CODE_OFFSET = 205;

    /**
     * Where {@link #settlementValueScaleCode()} starts, from the message's start.
     */
    public static final int SETTLEMENT_VALUE_SCALE_CODE_OFFSET = 206;

    /**
     * Where {@link #tradingValueScaleCode()} starts, from the message's start.
     */
    public static final int TRADING_VALUE_SCALE_CODE_OFFSET = 208;

    /**
     * Where {@link #currencyPriceScaleCode()} starts, from the message's start.
     */
    public static final int CURRENCY_PRICE_SCALE_CODE_OFFSET = 209;

    /**
     * Where {@link #deltaScaleCode()} starts, from the message's start.
     */
    public static final int DELTA_SCALE_CODE_OFFSET = 210;

    /**
     * Where {@link #gammaScaleCode()} starts, from the message's start.
     */
    public static final int GAMMA_SCALE_CODE_OFFSET = 211;

    /**
     * Where {@link #rhoScaleCode()} starts, from the message's start.
     */
    public static final int RHO_SCALE_CODE_OFFSET = 212;

    /**
     * Where {@link #thetaScaleCode()} starts, from the message's start.
     */
    public static final int THETA_SCALE_CODE_OFFSET = 213;

    /**
     * Where {@link #vegaScaleCode()} starts, from the message's start.
     */
    public static final int VEGA_SCALE_CODE_OFFSET = 214;

    /**
     * Where {@link #tradingValueCurrencyScaleCode()} starts, from the message's start.
     */
    public static final int TRADING_VALUE_CURRENCY_SCALE_CODE_OFFSET = 215;

    /**
     * Where {@link #interestRateScaleCode()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_SCALE_CODE_OFFSET = 216;

    /**
     * Where {@link #volatilityScaleCode()} starts, from the message's start.
     */
    public static final int VOLATILITY_SCALE_CODE_OFFSET = 217;

    /**
     * Where {@link #strikePriceScaleCode()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_SCALE_CODE_OFFSET = 218;

    /**
     * Where {@link #valueShortSellingTradesScaleCode()} starts, from the message's start.
     */
    public static final int VALUE_SHORT_SELLING_TRADES_SCALE_CODE_OFFSET = 219;

    /**
     * Where {@link #lastTradePriceScaleCode()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_SCALE_CODE_OFFSET = 220;

    /**
     * Where {@link #valueBlockTradesScaleCode()} starts, from the message's start.
     */
    public static final int VALUE_BLOCK_TRADES_SCALE_CODE_OFFSET = 221;

    /**
     * Where {@link #vwapBlocktradeScaleCode()} starts, from the message's start.
     */
    public static final int VWAP_BLOCKTRADE_SCALE_CODE_OFFSET = 222;

    /**
     * Where {@link #maximumBlockPriceScaleCode()} starts, from the message's start.
     */
    public static final int MAXIMUM_BLOCK_PRICE_SCALE_CODE_OFFSET = 223;

    /**
     * Where {@link #minimumBlockPriceScaleCode()} starts, from the message's start.
     */
    public static final int MINIMUM_BLOCK_PRICE_SCALE_CODE_OFFSET = 224;

    /**
     * Where {@link #statusIndicator()} starts, from the message's start.
     */
    public static final int STATUS_INDICATOR_OFFSET = 225;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 226;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 229;

    /**
     * Where {@link #shortSale()} starts, from the message's start.
     */
    public static final int SHORT_SALE_OFFSET = 231;

    /**
     * Where {@link #markerPctChangePrice()} starts, from the message's start.
     */
    public static final int MARKER_PCT_CHANGE_PRICE_OFFSET = 232;

    /**
     * Where {@link #symbolDelta()} starts, from the message's start.
     */
    public static final int SYMBOL_DELTA_OFFSET = 233;

    /**
     * Where {@link #symbolGamma()} starts, from the message's start.
     */
    public static final int SYMBOL_GAMMA_OFFSET = 234;

    /**
     * Where {@link #symbolRho()} starts, from the message's start.
     */
    public static final int SYMBOL_RHO_OFFSET = 235;

    /**
     * Where {@link #symbolTheta()} starts, from the message's start.
     */
    public static final int SYMBOL_THETA_OFFSET = 236;

    /**
     * Where {@link #symbolVega()} starts, from the message's start.
     */
    public static final int SYMBOL_VEGA_OFFSET = 237;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 244;

    /**
     * Where {@link #lowerLiquidity()} starts, from the message's start.
     */
    public static final int LOWER_LIQUIDITY_OFFSET = 246;

    /**
     * Where {@link #dividend()} starts, from the message's start.
     */
    public static final int DIVIDEND_OFFSET = 247;

    /**
     * Where {@link #subscriptionRight()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_RIGHT_OFFSET = 249;

    /**
     * Where {@link #split()} starts, from the message's start.
     */
    public static final int SPLIT_OFFSET = 251;

    /**
     * Where {@link #interimDividendRight()} starts, from the message's start.
     */
    public static final int INTERIM_DIVIDEND_RIGHT_OFFSET = 253;

    /**
     * Where {@link #quotationSystem()} starts, from the message's start.
     */
    public static final int QUOTATION_SYSTEM_OFFSET = 255;

    /**
     * Where {@link #liquiditySupportPge()} starts, from the message's start.
     */
    public static final int LIQUIDITY_SUPPORT_PGE_OFFSET = 257;

    private final TextView sectorView = new TextView(3, (byte) ' ', false, true);

    private final TextView segmentView = new TextView(2, (byte) ' ', false, true);

    private final TextView dividendView = new TextView(2, (byte) ' ', false, true);

    private final TextView subscriptionRightView = new TextView(2, (byte) ' ', false, true);

    private final TextView splitView = new TextView(2, (byte) ' ', false, true);

    private final TextView interimDividendRightView = new TextView(2, (byte) ' ', false, true);

    private final TextView quotationSystemView = new TextView(2, (byte) ' ', false, true);

    private final TextView liquiditySupportPgeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SessionSummaryMessage() {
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
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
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
     * Stock Exchange date (YYYYMMDD)
     *
     * @return the value
     */
    public long date() {
        return Codec.getIntBE(buffer, offset + DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Multiplier
     *
     * @return the value
     */
    public long multiplier() {
        return Codec.getIntBE(buffer, offset + MULTIPLIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accumulated interest on the bonds or for mortgage-backed bonds on the day of settling the transaction
     *
     * @return the value
     */
    public long accumulatedInterest() {
        return Codec.getIntBE(buffer, offset + ACCUMULATED_INTEREST_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Single-price quotation: The first single-price defined at the fixing during a particular stock exchange session
     *
     * @return the value
     */
    public long openingPrice() {
        return Codec.getIntBE(buffer, offset + OPENING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Single-price quotation: The maximum single-price during the current stock exchange session
     *
     * @return the value
     */
    public long maximumPrice() {
        return Codec.getIntBE(buffer, offset + MAXIMUM_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Single-price quotation: The minimum single-price during the current session
     *
     * @return the value
     */
    public long minimumPrice() {
        return Codec.getIntBE(buffer, offset + MINIMUM_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Single-price quotation: Single-price determined at the last fixing during a particular session
     *
     * @return the value
     */
    public long closingPrice() {
        return Codec.getIntBE(buffer, offset + CLOSING_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Implied volatility of WIG 20 index calculated on the basis of the price of the last transaction at the session for options on WIG 20 index with the use of Black-Scholes option pricing model according to algorithm worked out by the WSE, which is available on the website: www.opcje.gpw.pl
     *
     * @return the value
     */
    public long impliedVolatility() {
        return Codec.getIntBE(buffer, offset + IMPLIED_VOLATILITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The average weighted by the trading volume price of concluding the transaction for a particular instrument during a particular stock exchange session
     *
     * @return the value
     */
    public long averageWeightedPrice() {
        return Codec.getIntBE(buffer, offset + AVERAGE_WEIGHTED_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The reference price valid for the current session
     *
     * @return the value
     */
    public long referencePrice() {
        return Codec.getIntBE(buffer, offset + REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage change of the instrument closing price at the current session in relation to the reference price
     *
     * @return the value
     */
    public long pctChangePrice() {
        return Codec.getIntBE(buffer, offset + PCT_CHANGE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Dividend rate for the company is given on the basis of dividends paid by companies being the base instrument for futures and options
     *
     * @return the value
     */
    public long dividendRate() {
        return Codec.getIntBE(buffer, offset + DIVIDEND_RATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price defined according to the trading conditions depending on the type of instrument
     *
     * @return the value
     */
    public long settlementPrice() {
        return Codec.getIntBE(buffer, offset + SETTLEMENT_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price defined depending on the type of instrument
     *
     * @return the value
     */
    public long settlementValue() {
        return Codec.getIntBE(buffer, offset + SETTLEMENT_VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of open positions after the end of the session
     *
     * @return the value
     */
    public long openPositions() {
        return Codec.getIntBE(buffer, offset + OPEN_POSITIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accumulated trading volume of all transactions concluded on a particular instrument during the current session
     *
     * @return the value
     */
    public long tradingVolume() {
        return Codec.getIntBE(buffer, offset + TRADING_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total number of transactions concluded on a particular instrument during the current market session
     *
     * @return the value
     */
    public long transactionsNumber() {
        return Codec.getIntBE(buffer, offset + TRANSACTIONS_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accumulated value of all transactions concluded on a particular instrument during the current stock exchange session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradingValue() {
        return Codec.getLongBE(buffer, offset + TRADING_VALUE_OFFSET);
    }

    /**
     * The field contains the currency price from the Stock Exchange trading session day
     *
     * @return the value
     */
    public long currencyPrice() {
        return Codec.getIntBE(buffer, offset + CURRENCY_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value of Delta indicator from the current session
     *
     * @return the value
     */
    public long delta() {
        return Codec.getIntBE(buffer, offset + DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value of gamma indicator from the current session
     *
     * @return the value
     */
    public long gamma() {
        return Codec.getIntBE(buffer, offset + GAMMA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value of rho indicator from the current session
     *
     * @return the value
     */
    public long rho() {
        return Codec.getIntBE(buffer, offset + RHO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value of theta indicator from the current session
     *
     * @return the value
     */
    public long theta() {
        return Codec.getIntBE(buffer, offset + THETA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value of vega indicator from the current session
     *
     * @return the value
     */
    public long vega() {
        return Codec.getIntBE(buffer, offset + VEGA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * End of trading date (YYYYMMDD)
     *
     * @return the value
     */
    public long endTrading() {
        return Codec.getIntBE(buffer, offset + END_TRADING_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of instruments admitted to trading For European type of warrants, the number of warrants in trade is equal to the number of issued warrants, while for the American type of warrants, the number of warrants in trade is equal to the number of issued warrants reduced by the number of executed warrants
     *
     * @return the value
     */
    public long numberOfInstruments() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_INSTRUMENTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The field comprises the trading value expressed in trading currency
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradingValueCurrency() {
        return Codec.getLongBE(buffer, offset + TRADING_VALUE_CURRENCY_OFFSET);
    }

    /**
     * Interest rate is determined on the basis of WIBOR/WIBID rates for each expiration date of options and futures
     *
     * @return the value
     */
    public long interestRate() {
        return Codec.getIntBE(buffer, offset + INTEREST_RATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Volatility to be calculated is based on the implied volatility (provided in field ImpliedVolatility) according to algorithm worked out by the WSE, which is available on the website: www.opcje.gpw.pl
     *
     * @return the value
     */
    public long volatility() {
        return Codec.getIntBE(buffer, offset + VOLATILITY_OFFSET) & 0xFFFFFFFFL;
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
     * Field should be ignored
     *
     * @return the value
     */
    public long shortSellingTradesNumber() {
        return Codec.getIntBE(buffer, offset + SHORT_SELLING_TRADES_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Field should be ignored
     *
     * @return the value
     */
    public long volumeShortSellingTrades() {
        return Codec.getIntBE(buffer, offset + VOLUME_SHORT_SELLING_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Field should be ignored
     *
     * @return the value
     */
    public long valueShortSellingTrades() {
        return Codec.getIntBE(buffer, offset + VALUE_SHORT_SELLING_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The date of execution of the last trade for the given instrument (YYYYMMDD)
     *
     * @return the value
     */
    public long lastTradeDate() {
        return Codec.getIntBE(buffer, offset + LAST_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the last trade for given instrument
     *
     * @return the value
     */
    public long lastTradePrice() {
        return Codec.getIntBE(buffer, offset + LAST_TRADE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total number of block trades concluded on a particular instrument during the current trading session
     *
     * @return the value
     */
    public long blockTradesNumber() {
        return Codec.getIntBE(buffer, offset + BLOCK_TRADES_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total turnover volume of block trades concluded on a particular instrument during the current trading session
     *
     * @return the value
     */
    public long volumeBlockTrades() {
        return Codec.getIntBE(buffer, offset + VOLUME_BLOCK_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total turnover value of block trades concluded on a particular instrument during the current trading session
     *
     * @return the value
     */
    public long valueBlockTrades() {
        return Codec.getIntBE(buffer, offset + VALUE_BLOCK_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Volume weighted average price of block trades for a particular instrument during a particular trading session, calculated according the following algorithm: ( TCS trade price * TCS trade volume ) /  (TCS trade volume) If no block trades were concluded during the trading session, the field is completed with zeros
     *
     * @return the value
     */
    public long vwapBlocktrade() {
        return Codec.getIntBE(buffer, offset + VWAP_BLOCKTRADE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Maximum price of block trades in the instrument during the current trading session
     *
     * @return the value
     */
    public long maximumBlockPrice() {
        return Codec.getIntBE(buffer, offset + MAXIMUM_BLOCK_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum price of block trades in the instrument during the current trading session
     *
     * @return the value
     */
    public long minimumBlockPrice() {
        return Codec.getIntBE(buffer, offset + MINIMUM_BLOCK_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * To be combined with Multiplier
     *
     * @return the value
     */
    public short multiplierScaleCode() {
        return (short) (buffer.getByte(offset + MULTIPLIER_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the accumulated interest
     *
     * @return the value
     */
    public short accumulatedInterestScaleCode() {
        return (short) (buffer.getByte(offset + ACCUMULATED_INTEREST_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the opening price
     *
     * @return the value
     */
    public short openingPriceScaleCode() {
        return (short) (buffer.getByte(offset + OPENING_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the maximum price
     *
     * @return the value
     */
    public short maximumPriceScaleCode() {
        return (short) (buffer.getByte(offset + MAXIMUM_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the minimum price
     *
     * @return the value
     */
    public short minimumPriceScaleCode() {
        return (short) (buffer.getByte(offset + MINIMUM_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the closing price
     *
     * @return the value
     */
    public short closingPriceScaleCode() {
        return (short) (buffer.getByte(offset + CLOSING_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the implied volatility
     *
     * @return the value
     */
    public short impliedVolatilityScaleCode() {
        return (short) (buffer.getByte(offset + IMPLIED_VOLATILITY_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the average weighted price
     *
     * @return the value
     */
    public short averageWeightedPriceScaleCode() {
        return (short) (buffer.getByte(offset + AVERAGE_WEIGHTED_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the reference price
     *
     * @return the value
     */
    public short referencePriceScaleCode() {
        return (short) (buffer.getByte(offset + REFERENCE_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the percentage change price
     *
     * @return the value
     */
    public short pctChangePriceScaleCode() {
        return (short) (buffer.getByte(offset + PCT_CHANGE_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the dividend rate
     *
     * @return the value
     */
    public short dividendRateScaleCode() {
        return (short) (buffer.getByte(offset + DIVIDEND_RATE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the settlement price
     *
     * @return the value
     */
    public short settlementPriceScaleCode() {
        return (short) (buffer.getByte(offset + SETTLEMENT_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the settlement value
     *
     * @return the value
     */
    public short settlementValueScaleCode() {
        return (short) (buffer.getByte(offset + SETTLEMENT_VALUE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the trading value
     *
     * @return the value
     */
    public short tradingValueScaleCode() {
        return (short) (buffer.getByte(offset + TRADING_VALUE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the currency price
     *
     * @return the value
     */
    public short currencyPriceScaleCode() {
        return (short) (buffer.getByte(offset + CURRENCY_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the delta
     *
     * @return the value
     */
    public short deltaScaleCode() {
        return (short) (buffer.getByte(offset + DELTA_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the gamma
     *
     * @return the value
     */
    public short gammaScaleCode() {
        return (short) (buffer.getByte(offset + GAMMA_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the rho
     *
     * @return the value
     */
    public short rhoScaleCode() {
        return (short) (buffer.getByte(offset + RHO_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the theta
     *
     * @return the value
     */
    public short thetaScaleCode() {
        return (short) (buffer.getByte(offset + THETA_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the vega
     *
     * @return the value
     */
    public short vegaScaleCode() {
        return (short) (buffer.getByte(offset + VEGA_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the trading value
     *
     * @return the value
     */
    public short tradingValueCurrencyScaleCode() {
        return (short) (buffer.getByte(offset + TRADING_VALUE_CURRENCY_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the interest rate
     *
     * @return the value
     */
    public short interestRateScaleCode() {
        return (short) (buffer.getByte(offset + INTEREST_RATE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the volatility
     *
     * @return the value
     */
    public short volatilityScaleCode() {
        return (short) (buffer.getByte(offset + VOLATILITY_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the strike price
     *
     * @return the value
     */
    public short strikePriceScaleCode() {
        return (short) (buffer.getByte(offset + STRIKE_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Field should be ignored
     *
     * @return the value
     */
    public short valueShortSellingTradesScaleCode() {
        return (short) (buffer.getByte(offset + VALUE_SHORT_SELLING_TRADES_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the last trade price
     *
     * @return the value
     */
    public short lastTradePriceScaleCode() {
        return (short) (buffer.getByte(offset + LAST_TRADE_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the value of the block trades
     *
     * @return the value
     */
    public short valueBlockTradesScaleCode() {
        return (short) (buffer.getByte(offset + VALUE_BLOCK_TRADES_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the VWAP block trade
     *
     * @return the value
     */
    public short vwapBlocktradeScaleCode() {
        return (short) (buffer.getByte(offset + VWAP_BLOCKTRADE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the maximum block price
     *
     * @return the value
     */
    public short maximumBlockPriceScaleCode() {
        return (short) (buffer.getByte(offset + MAXIMUM_BLOCK_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the minimum block price
     *
     * @return the value
     */
    public short minimumBlockPriceScaleCode() {
        return (short) (buffer.getByte(offset + MINIMUM_BLOCK_PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Defines the status of the instrument at the end of the stock exchange session
     *
     * @return the value, or null when the protocol declares none for {@link #statusIndicatorRaw()}
     */
    public StatusIndicator statusIndicator() {
        return StatusIndicator.get(statusIndicatorRaw());
    }

    /**
     * Defines the status of the instrument at the end of the stock exchange session
     *
     * @return the value as it was sent
     */
    public char statusIndicatorRaw() {
        return (char) (buffer.getByte(offset + STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Defines the sector of the economy that the company belongs to
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sector() {
        return sectorView.wrap(buffer, offset + SECTOR_OFFSET);
    }

    /**
     * Defines the sector of the economy that the company belongs to
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sectorRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SECTOR_OFFSET);
    }

    /**
     * Defines the market the instrument belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * Defines the market the instrument belongs to
     *
     * @return the value as it was sent
     */
    public char marketRaw() {
        return (char) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * Field should be ignored
     *
     * @return the character
     */
    public char shortSale() {
        return (char) (buffer.getByte(offset + SHORT_SALE_OFFSET) & 0xFF);
    }

    /**
     * The field contains the market of the percentage change of the instrument closing price from the current session in relation to the reference price
     *
     * @return the value, or null when the protocol declares none for {@link #markerPctChangePriceRaw()}
     */
    public MarkerPctChangePrice markerPctChangePrice() {
        return MarkerPctChangePrice.get(markerPctChangePriceRaw());
    }

    /**
     * The field contains the market of the percentage change of the instrument closing price from the current session in relation to the reference price
     *
     * @return the value as it was sent
     */
    public char markerPctChangePriceRaw() {
        return (char) (buffer.getByte(offset + MARKER_PCT_CHANGE_PRICE_OFFSET) & 0xFF);
    }

    /**
     * The field contains a symbol of Delta indicator from the current session
     *
     * @return the value, or null when the protocol declares none for {@link #symbolDeltaRaw()}
     */
    public SymbolDelta symbolDelta() {
        return SymbolDelta.get(symbolDeltaRaw());
    }

    /**
     * The field contains a symbol of Delta indicator from the current session
     *
     * @return the value as it was sent
     */
    public char symbolDeltaRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_DELTA_OFFSET) & 0xFF);
    }

    /**
     * The field contains a symbol of Gamma indicator from the current session
     *
     * @return the value, or null when the protocol declares none for {@link #symbolGammaRaw()}
     */
    public SymbolGamma symbolGamma() {
        return SymbolGamma.get(symbolGammaRaw());
    }

    /**
     * The field contains a symbol of Gamma indicator from the current session
     *
     * @return the value as it was sent
     */
    public char symbolGammaRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_GAMMA_OFFSET) & 0xFF);
    }

    /**
     * The field contains a symbol of Rho indicator from the current session
     *
     * @return the value, or null when the protocol declares none for {@link #symbolRhoRaw()}
     */
    public SymbolRho symbolRho() {
        return SymbolRho.get(symbolRhoRaw());
    }

    /**
     * The field contains a symbol of Rho indicator from the current session
     *
     * @return the value as it was sent
     */
    public char symbolRhoRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_RHO_OFFSET) & 0xFF);
    }

    /**
     * The field contains a symbol of Theta indicator from the current session
     *
     * @return the value, or null when the protocol declares none for {@link #symbolThetaRaw()}
     */
    public SymbolTheta symbolTheta() {
        return SymbolTheta.get(symbolThetaRaw());
    }

    /**
     * The field contains a symbol of Theta indicator from the current session
     *
     * @return the value as it was sent
     */
    public char symbolThetaRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_THETA_OFFSET) & 0xFF);
    }

    /**
     * The field contains a symbol of Vega indicator from the current session
     *
     * @return the value, or null when the protocol declares none for {@link #symbolVegaRaw()}
     */
    public SymbolVega symbolVega() {
        return SymbolVega.get(symbolVegaRaw());
    }

    /**
     * The field contains a symbol of Vega indicator from the current session
     *
     * @return the value as it was sent
     */
    public char symbolVegaRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_VEGA_OFFSET) & 0xFF);
    }

    /**
     * Informs in which segment the instrument is traded
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Informs in which segment the instrument is traded
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long segmentRaw() {
        return (Codec.getShortBE(buffer, offset + SEGMENT_OFFSET) & 0xFFFFL);
    }

    /**
     * The field informs if the company was qualified to Lower Liquidity Space
     *
     * @return the character
     */
    public char lowerLiquidity() {
        return (char) (buffer.getByte(offset + LOWER_LIQUIDITY_OFFSET) & 0xFF);
    }

    /**
     * This field informs that the instruments are traded the first time after determining the right to dividend
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dividend() {
        return dividendView.wrap(buffer, offset + DIVIDEND_OFFSET);
    }

    /**
     * This field informs that the instruments are traded the first time after determining the right to dividend
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long dividendRaw() {
        return (Codec.getShortBE(buffer, offset + DIVIDEND_OFFSET) & 0xFFFFL);
    }

    /**
     * This field informs that the securities are traded the first time after determining the subscription right
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subscriptionRight() {
        return subscriptionRightView.wrap(buffer, offset + SUBSCRIPTION_RIGHT_OFFSET);
    }

    /**
     * This field informs that the securities are traded the first time after determining the subscription right
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subscriptionRightRaw() {
        return (Codec.getShortBE(buffer, offset + SUBSCRIPTION_RIGHT_OFFSET) & 0xFFFFL);
    }

    /**
     * This field informs that the securities are traded the first time after the change of the nominal value of shares
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView split() {
        return splitView.wrap(buffer, offset + SPLIT_OFFSET);
    }

    /**
     * This field informs that the securities are traded the first time after the change of the nominal value of shares
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long splitRaw() {
        return (Codec.getShortBE(buffer, offset + SPLIT_OFFSET) & 0xFFFFL);
    }

    /**
     * This field informs that the shares are traded the first time after determining the interim dividend rights
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView interimDividendRight() {
        return interimDividendRightView.wrap(buffer, offset + INTERIM_DIVIDEND_RIGHT_OFFSET);
    }

    /**
     * This field informs that the shares are traded the first time after determining the interim dividend rights
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long interimDividendRightRaw() {
        return (Codec.getShortBE(buffer, offset + INTERIM_DIVIDEND_RIGHT_OFFSET) & 0xFFFFL);
    }

    /**
     * The field informing about the system of listing the instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quotationSystem() {
        return quotationSystemView.wrap(buffer, offset + QUOTATION_SYSTEM_OFFSET);
    }

    /**
     * The field informing about the system of listing the instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quotationSystemRaw() {
        return (Codec.getShortBE(buffer, offset + QUOTATION_SYSTEM_OFFSET) & 0xFFFFL);
    }

    /**
     * The field informs if the company entered to Liquidity Support Programme
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView liquiditySupportPge() {
        return liquiditySupportPgeView.wrap(buffer, offset + LIQUIDITY_SUPPORT_PGE_OFFSET);
    }

    /**
     * The field informs if the company entered to Liquidity Support Programme
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long liquiditySupportPgeRaw() {
        return (Codec.getShortBE(buffer, offset + LIQUIDITY_SUPPORT_PGE_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", date=").append(date());
        builder.append(", multiplier=").append(multiplier());
        builder.append(", accumulatedInterest=").append(accumulatedInterest());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", maximumPrice=").append(maximumPrice());
        builder.append(", minimumPrice=").append(minimumPrice());
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", impliedVolatility=").append(impliedVolatility());
        builder.append(", averageWeightedPrice=").append(averageWeightedPrice());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", pctChangePrice=").append(pctChangePrice());
        builder.append(", dividendRate=").append(dividendRate());
        builder.append(", settlementPrice=").append(settlementPrice());
        builder.append(", settlementValue=").append(settlementValue());
        builder.append(", openPositions=").append(openPositions());
        builder.append(", tradingVolume=").append(tradingVolume());
        builder.append(", transactionsNumber=").append(transactionsNumber());
        builder.append(", tradingValue=").append(Long.toUnsignedString(tradingValue()));
        builder.append(", currencyPrice=").append(currencyPrice());
        builder.append(", delta=").append(delta());
        builder.append(", gamma=").append(gamma());
        builder.append(", rho=").append(rho());
        builder.append(", theta=").append(theta());
        builder.append(", vega=").append(vega());
        builder.append(", endTrading=").append(endTrading());
        builder.append(", numberOfInstruments=").append(numberOfInstruments());
        builder.append(", tradingValueCurrency=").append(Long.toUnsignedString(tradingValueCurrency()));
        builder.append(", interestRate=").append(interestRate());
        builder.append(", volatility=").append(volatility());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", shortSellingTradesNumber=").append(shortSellingTradesNumber());
        builder.append(", volumeShortSellingTrades=").append(volumeShortSellingTrades());
        builder.append(", valueShortSellingTrades=").append(valueShortSellingTrades());
        builder.append(", lastTradeDate=").append(lastTradeDate());
        builder.append(", lastTradePrice=").append(lastTradePrice());
        builder.append(", blockTradesNumber=").append(blockTradesNumber());
        builder.append(", volumeBlockTrades=").append(volumeBlockTrades());
        builder.append(", valueBlockTrades=").append(valueBlockTrades());
        builder.append(", vwapBlocktrade=").append(vwapBlocktrade());
        builder.append(", maximumBlockPrice=").append(maximumBlockPrice());
        builder.append(", minimumBlockPrice=").append(minimumBlockPrice());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", multiplierScaleCode=").append(multiplierScaleCode());
        builder.append(", accumulatedInterestScaleCode=").append(accumulatedInterestScaleCode());
        builder.append(", openingPriceScaleCode=").append(openingPriceScaleCode());
        builder.append(", maximumPriceScaleCode=").append(maximumPriceScaleCode());
        builder.append(", minimumPriceScaleCode=").append(minimumPriceScaleCode());
        builder.append(", closingPriceScaleCode=").append(closingPriceScaleCode());
        builder.append(", impliedVolatilityScaleCode=").append(impliedVolatilityScaleCode());
        builder.append(", averageWeightedPriceScaleCode=").append(averageWeightedPriceScaleCode());
        builder.append(", referencePriceScaleCode=").append(referencePriceScaleCode());
        builder.append(", pctChangePriceScaleCode=").append(pctChangePriceScaleCode());
        builder.append(", dividendRateScaleCode=").append(dividendRateScaleCode());
        builder.append(", settlementPriceScaleCode=").append(settlementPriceScaleCode());
        builder.append(", settlementValueScaleCode=").append(settlementValueScaleCode());
        builder.append(", tradingValueScaleCode=").append(tradingValueScaleCode());
        builder.append(", currencyPriceScaleCode=").append(currencyPriceScaleCode());
        builder.append(", deltaScaleCode=").append(deltaScaleCode());
        builder.append(", gammaScaleCode=").append(gammaScaleCode());
        builder.append(", rhoScaleCode=").append(rhoScaleCode());
        builder.append(", thetaScaleCode=").append(thetaScaleCode());
        builder.append(", vegaScaleCode=").append(vegaScaleCode());
        builder.append(", tradingValueCurrencyScaleCode=").append(tradingValueCurrencyScaleCode());
        builder.append(", interestRateScaleCode=").append(interestRateScaleCode());
        builder.append(", volatilityScaleCode=").append(volatilityScaleCode());
        builder.append(", strikePriceScaleCode=").append(strikePriceScaleCode());
        builder.append(", valueShortSellingTradesScaleCode=").append(valueShortSellingTradesScaleCode());
        builder.append(", lastTradePriceScaleCode=").append(lastTradePriceScaleCode());
        builder.append(", valueBlockTradesScaleCode=").append(valueBlockTradesScaleCode());
        builder.append(", vwapBlocktradeScaleCode=").append(vwapBlocktradeScaleCode());
        builder.append(", maximumBlockPriceScaleCode=").append(maximumBlockPriceScaleCode());
        builder.append(", minimumBlockPriceScaleCode=").append(minimumBlockPriceScaleCode());
        StatusIndicator statusIndicator = statusIndicator();
        if (statusIndicator == null) {
            builder.append(", statusIndicator=").append(statusIndicatorRaw());
        }
        else {
            builder.append(", statusIndicator=").append(statusIndicator.name());
        }
        builder.append(", sector=").append(sector());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        builder.append(", shortSale=").append(shortSale());
        MarkerPctChangePrice markerPctChangePrice = markerPctChangePrice();
        if (markerPctChangePrice == null) {
            builder.append(", markerPctChangePrice=").append(markerPctChangePriceRaw());
        }
        else {
            builder.append(", markerPctChangePrice=").append(markerPctChangePrice.name());
        }
        SymbolDelta symbolDelta = symbolDelta();
        if (symbolDelta == null) {
            builder.append(", symbolDelta=").append(symbolDeltaRaw());
        }
        else {
            builder.append(", symbolDelta=").append(symbolDelta.name());
        }
        SymbolGamma symbolGamma = symbolGamma();
        if (symbolGamma == null) {
            builder.append(", symbolGamma=").append(symbolGammaRaw());
        }
        else {
            builder.append(", symbolGamma=").append(symbolGamma.name());
        }
        SymbolRho symbolRho = symbolRho();
        if (symbolRho == null) {
            builder.append(", symbolRho=").append(symbolRhoRaw());
        }
        else {
            builder.append(", symbolRho=").append(symbolRho.name());
        }
        SymbolTheta symbolTheta = symbolTheta();
        if (symbolTheta == null) {
            builder.append(", symbolTheta=").append(symbolThetaRaw());
        }
        else {
            builder.append(", symbolTheta=").append(symbolTheta.name());
        }
        SymbolVega symbolVega = symbolVega();
        if (symbolVega == null) {
            builder.append(", symbolVega=").append(symbolVegaRaw());
        }
        else {
            builder.append(", symbolVega=").append(symbolVega.name());
        }
        builder.append(", segment=").append(segment());
        builder.append(", lowerLiquidity=").append(lowerLiquidity());
        builder.append(", dividend=").append(dividend());
        builder.append(", subscriptionRight=").append(subscriptionRight());
        builder.append(", split=").append(split());
        builder.append(", interimDividendRight=").append(interimDividendRight());
        builder.append(", quotationSystem=").append(quotationSystem());
        builder.append(", liquiditySupportPge=").append(liquiditySupportPge());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
