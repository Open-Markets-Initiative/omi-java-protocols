package omi.gpw.bondspot.marketinformation.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.AccumulatedInterestField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.AccumulatedInterestScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.AverageWeightedPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.AverageWeightedPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.BlockTradesNumberField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ClosingPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ClosingPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.CurrencyPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.CurrencyPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.DateField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.DeltaField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.DeltaScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.DividendField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.DividendRateField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.DividendRateScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.EndTradingField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.GammaField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.GammaScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ImpliedVolatilityField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ImpliedVolatilityScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.InterestRateField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.InterestRateScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.InterimDividendRightField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LastTradeDateField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LastTradePriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LastTradePriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LiquiditySupportPgeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.LowerLiquidityField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MarkerPctChangePriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MarketField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MaximumBlockPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MaximumBlockPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MaximumPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MaximumPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MinimumBlockPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MinimumBlockPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MinimumPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MinimumPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MultiplierField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.MultiplierScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.NumberOfInstrumentsField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.OpenPositionsField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.OpeningPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.OpeningPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.PctChangePriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.PctChangePriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.QuotationSystemField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ReferencePriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ReferencePriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.RhoField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.RhoScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SectorField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SegmentField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SettlementPriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SettlementPriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SettlementValueField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SettlementValueScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ShortSaleField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ShortSellingTradesNumberField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SplitField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.StatusIndicatorField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.StrikePriceField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.StrikePriceScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SubscriptionRightField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SymbolDeltaField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SymbolGammaField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SymbolRhoField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SymbolThetaField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SymbolVegaField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ThetaField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ThetaScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TradingValueCurrencyField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TradingValueCurrencyScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TradingValueField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TradingValueScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TradingVolumeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.TransactionsNumberField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ValueBlockTradesField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ValueBlockTradesScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ValueShortSellingTradesField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.ValueShortSellingTradesScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.VegaField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.VegaScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.VolatilityField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.VolatilityScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.VolumeBlockTradesField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.VolumeShortSellingTradesField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.VwapBlocktradeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.fields.VwapBlocktradeScaleCodeField;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.Field;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.Message;
import omi.gpw.bondspot.marketinformation.xdp.v6_8.types.PrintOptions;

/**
 * Represents the SessionSummaryMessage message from the MarketInformation protocol.
 *
 * <p>This message contains statistical data</p>
 */
public final class SessionSummaryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 260;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Session Summary Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 68, 4, 207, 1, 230, 1, 238, 1, 239, 1, 240, 1, 241, 1, 242, 1, 243, 1, 259, 1 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * Stock Exchange date (YYYYMMDD)
     */
    private final DateField date = new DateField();

    /**
     * Multiplier
     */
    private final MultiplierField multiplier = new MultiplierField();

    /**
     * Accumulated interest on the bonds or for mortgage-backed bonds on the day of settling the transaction
     */
    private final AccumulatedInterestField accumulatedInterest = new AccumulatedInterestField();

    /**
     * Single-price quotation: The first single-price defined at the fixing during a particular stock exchange session
     */
    private final OpeningPriceField openingPrice = new OpeningPriceField();

    /**
     * Single-price quotation: The maximum single-price during the current stock exchange session
     */
    private final MaximumPriceField maximumPrice = new MaximumPriceField();

    /**
     * Single-price quotation: The minimum single-price during the current session
     */
    private final MinimumPriceField minimumPrice = new MinimumPriceField();

    /**
     * Single-price quotation: Single-price determined at the last fixing during a particular session
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Implied volatility of WIG 20 index calculated on the basis of the price of the last transaction at the session for options on WIG 20 index with the use of Black-Scholes option pricing model according to algorithm worked out by the WSE, which is available on the website: www.opcje.gpw.pl
     */
    private final ImpliedVolatilityField impliedVolatility = new ImpliedVolatilityField();

    /**
     * The average weighted by the trading volume price of concluding the transaction for a particular instrument during a particular stock exchange session
     */
    private final AverageWeightedPriceField averageWeightedPrice = new AverageWeightedPriceField();

    /**
     * The reference price valid for the current session
     */
    private final ReferencePriceField referencePrice = new ReferencePriceField();

    /**
     * Percentage change of the instrument closing price at the current session in relation to the reference price
     */
    private final PctChangePriceField pctChangePrice = new PctChangePriceField();

    /**
     * Dividend rate for the company is given on the basis of dividends paid by companies being the base instrument for futures and options
     */
    private final DividendRateField dividendRate = new DividendRateField();

    /**
     * The price defined according to the trading conditions depending on the type of instrument
     */
    private final SettlementPriceField settlementPrice = new SettlementPriceField();

    /**
     * The price defined depending on the type of instrument
     */
    private final SettlementValueField settlementValue = new SettlementValueField();

    /**
     * Number of open positions after the end of the session
     */
    private final OpenPositionsField openPositions = new OpenPositionsField();

    /**
     * Accumulated trading volume of all transactions concluded on a particular instrument during the current session
     */
    private final TradingVolumeField tradingVolume = new TradingVolumeField();

    /**
     * The total number of transactions concluded on a particular instrument during the current market session
     */
    private final TransactionsNumberField transactionsNumber = new TransactionsNumberField();

    /**
     * Accumulated value of all transactions concluded on a particular instrument during the current stock exchange session
     */
    private final TradingValueField tradingValue = new TradingValueField();

    /**
     * The field contains the currency price from the Stock Exchange trading session day
     */
    private final CurrencyPriceField currencyPrice = new CurrencyPriceField();

    /**
     * Value of Delta indicator from the current session
     */
    private final DeltaField delta = new DeltaField();

    /**
     * Value of gamma indicator from the current session
     */
    private final GammaField gamma = new GammaField();

    /**
     * Value of rho indicator from the current session
     */
    private final RhoField rho = new RhoField();

    /**
     * Value of theta indicator from the current session
     */
    private final ThetaField theta = new ThetaField();

    /**
     * Value of vega indicator from the current session
     */
    private final VegaField vega = new VegaField();

    /**
     * End of trading date (YYYYMMDD)
     */
    private final EndTradingField endTrading = new EndTradingField();

    /**
     * Number of instruments admitted to trading For European type of warrants, the number of warrants in trade is equal to the number of issued warrants, while for the American type of warrants, the number of warrants in trade is equal to the number of issued warrants reduced by the number of executed warrants
     */
    private final NumberOfInstrumentsField numberOfInstruments = new NumberOfInstrumentsField();

    /**
     * The field comprises the trading value expressed in trading currency
     */
    private final TradingValueCurrencyField tradingValueCurrency = new TradingValueCurrencyField();

    /**
     * Interest rate is determined on the basis of WIBOR/WIBID rates for each expiration date of options and futures
     */
    private final InterestRateField interestRate = new InterestRateField();

    /**
     * Volatility to be calculated is based on the implied volatility (provided in field ImpliedVolatility) according to algorithm worked out by the WSE, which is available on the website: www.opcje.gpw.pl
     */
    private final VolatilityField volatility = new VolatilityField();

    /**
     * The specified price of an option contract at which the contract may be exercised, whereby a call option buyer can buy the underlying or a put option buyer can sell the underlying
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Field should be ignored
     */
    private final ShortSellingTradesNumberField shortSellingTradesNumber = new ShortSellingTradesNumberField();

    /**
     * Field should be ignored
     */
    private final VolumeShortSellingTradesField volumeShortSellingTrades = new VolumeShortSellingTradesField();

    /**
     * Field should be ignored
     */
    private final ValueShortSellingTradesField valueShortSellingTrades = new ValueShortSellingTradesField();

    /**
     * The date of execution of the last trade for the given instrument (YYYYMMDD)
     */
    private final LastTradeDateField lastTradeDate = new LastTradeDateField();

    /**
     * The price of the last trade for given instrument
     */
    private final LastTradePriceField lastTradePrice = new LastTradePriceField();

    /**
     * The total number of block trades concluded on a particular instrument during the current trading session
     */
    private final BlockTradesNumberField blockTradesNumber = new BlockTradesNumberField();

    /**
     * The total turnover volume of block trades concluded on a particular instrument during the current trading session
     */
    private final VolumeBlockTradesField volumeBlockTrades = new VolumeBlockTradesField();

    /**
     * The total turnover value of block trades concluded on a particular instrument during the current trading session
     */
    private final ValueBlockTradesField valueBlockTrades = new ValueBlockTradesField();

    /**
     * Volume weighted average price of block trades for a particular instrument during a particular trading session, calculated according the following algorithm: ( TCS trade price * TCS trade volume ) /  (TCS trade volume) If no block trades were concluded during the trading session, the field is completed with zeros
     */
    private final VwapBlocktradeField vwapBlocktrade = new VwapBlocktradeField();

    /**
     * Maximum price of block trades in the instrument during the current trading session
     */
    private final MaximumBlockPriceField maximumBlockPrice = new MaximumBlockPriceField();

    /**
     * Minimum price of block trades in the instrument during the current trading session
     */
    private final MinimumBlockPriceField minimumBlockPrice = new MinimumBlockPriceField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * To be combined with Multiplier
     */
    private final MultiplierScaleCodeField multiplierScaleCode = new MultiplierScaleCodeField();

    /**
     * Applicable to the accumulated interest
     */
    private final AccumulatedInterestScaleCodeField accumulatedInterestScaleCode = new AccumulatedInterestScaleCodeField();

    /**
     * Applicable to the opening price
     */
    private final OpeningPriceScaleCodeField openingPriceScaleCode = new OpeningPriceScaleCodeField();

    /**
     * Applicable to the maximum price
     */
    private final MaximumPriceScaleCodeField maximumPriceScaleCode = new MaximumPriceScaleCodeField();

    /**
     * Applicable to the minimum price
     */
    private final MinimumPriceScaleCodeField minimumPriceScaleCode = new MinimumPriceScaleCodeField();

    /**
     * Applicable to the closing price
     */
    private final ClosingPriceScaleCodeField closingPriceScaleCode = new ClosingPriceScaleCodeField();

    /**
     * Applicable to the implied volatility
     */
    private final ImpliedVolatilityScaleCodeField impliedVolatilityScaleCode = new ImpliedVolatilityScaleCodeField();

    /**
     * Applicable to the average weighted price
     */
    private final AverageWeightedPriceScaleCodeField averageWeightedPriceScaleCode = new AverageWeightedPriceScaleCodeField();

    /**
     * Applicable to the reference price
     */
    private final ReferencePriceScaleCodeField referencePriceScaleCode = new ReferencePriceScaleCodeField();

    /**
     * Applicable to the percentage change price
     */
    private final PctChangePriceScaleCodeField pctChangePriceScaleCode = new PctChangePriceScaleCodeField();

    /**
     * Applicable to the dividend rate
     */
    private final DividendRateScaleCodeField dividendRateScaleCode = new DividendRateScaleCodeField();

    /**
     * Applicable to the settlement price
     */
    private final SettlementPriceScaleCodeField settlementPriceScaleCode = new SettlementPriceScaleCodeField();

    /**
     * Applicable to the settlement value
     */
    private final SettlementValueScaleCodeField settlementValueScaleCode = new SettlementValueScaleCodeField();

    /**
     * Applicable to the trading value
     */
    private final TradingValueScaleCodeField tradingValueScaleCode = new TradingValueScaleCodeField();

    /**
     * Applicable to the currency price
     */
    private final CurrencyPriceScaleCodeField currencyPriceScaleCode = new CurrencyPriceScaleCodeField();

    /**
     * Applicable to the delta
     */
    private final DeltaScaleCodeField deltaScaleCode = new DeltaScaleCodeField();

    /**
     * Applicable to the gamma
     */
    private final GammaScaleCodeField gammaScaleCode = new GammaScaleCodeField();

    /**
     * Applicable to the rho
     */
    private final RhoScaleCodeField rhoScaleCode = new RhoScaleCodeField();

    /**
     * Applicable to the theta
     */
    private final ThetaScaleCodeField thetaScaleCode = new ThetaScaleCodeField();

    /**
     * Applicable to the vega
     */
    private final VegaScaleCodeField vegaScaleCode = new VegaScaleCodeField();

    /**
     * Applicable to the trading value
     */
    private final TradingValueCurrencyScaleCodeField tradingValueCurrencyScaleCode = new TradingValueCurrencyScaleCodeField();

    /**
     * Applicable to the interest rate
     */
    private final InterestRateScaleCodeField interestRateScaleCode = new InterestRateScaleCodeField();

    /**
     * Applicable to the volatility
     */
    private final VolatilityScaleCodeField volatilityScaleCode = new VolatilityScaleCodeField();

    /**
     * Applicable to the strike price
     */
    private final StrikePriceScaleCodeField strikePriceScaleCode = new StrikePriceScaleCodeField();

    /**
     * Field should be ignored
     */
    private final ValueShortSellingTradesScaleCodeField valueShortSellingTradesScaleCode = new ValueShortSellingTradesScaleCodeField();

    /**
     * Applicable to the last trade price
     */
    private final LastTradePriceScaleCodeField lastTradePriceScaleCode = new LastTradePriceScaleCodeField();

    /**
     * Applicable to the value of the block trades
     */
    private final ValueBlockTradesScaleCodeField valueBlockTradesScaleCode = new ValueBlockTradesScaleCodeField();

    /**
     * Applicable to the VWAP block trade
     */
    private final VwapBlocktradeScaleCodeField vwapBlocktradeScaleCode = new VwapBlocktradeScaleCodeField();

    /**
     * Applicable to the maximum block price
     */
    private final MaximumBlockPriceScaleCodeField maximumBlockPriceScaleCode = new MaximumBlockPriceScaleCodeField();

    /**
     * Applicable to the minimum block price
     */
    private final MinimumBlockPriceScaleCodeField minimumBlockPriceScaleCode = new MinimumBlockPriceScaleCodeField();

    /**
     * Defines the status of the instrument at the end of the stock exchange session
     */
    private final StatusIndicatorField statusIndicator = new StatusIndicatorField();

    /**
     * Defines the sector of the economy that the company belongs to
     */
    private final SectorField sector = new SectorField();

    /**
     * Defines the market the instrument belongs to
     */
    private final MarketField market = new MarketField();

    /**
     * Field should be ignored
     */
    private final ShortSaleField shortSale = new ShortSaleField();

    /**
     * The field contains the market of the percentage change of the instrument closing price from the current session in relation to the reference price
     */
    private final MarkerPctChangePriceField markerPctChangePrice = new MarkerPctChangePriceField();

    /**
     * The field contains a symbol of Delta indicator from the current session
     */
    private final SymbolDeltaField symbolDelta = new SymbolDeltaField();

    /**
     * The field contains a symbol of Gamma indicator from the current session
     */
    private final SymbolGammaField symbolGamma = new SymbolGammaField();

    /**
     * The field contains a symbol of Rho indicator from the current session
     */
    private final SymbolRhoField symbolRho = new SymbolRhoField();

    /**
     * The field contains a symbol of Theta indicator from the current session
     */
    private final SymbolThetaField symbolTheta = new SymbolThetaField();

    /**
     * The field contains a symbol of Vega indicator from the current session
     */
    private final SymbolVegaField symbolVega = new SymbolVegaField();

    /**
     * Informs in which segment the instrument is traded
     */
    private final SegmentField segment = new SegmentField();

    /**
     * The field informs if the company was qualified to Lower Liquidity Space
     */
    private final LowerLiquidityField lowerLiquidity = new LowerLiquidityField();

    /**
     * This field informs that the instruments are traded the first time after determining the right to dividend
     */
    private final DividendField dividend = new DividendField();

    /**
     * This field informs that the securities are traded the first time after determining the subscription right
     */
    private final SubscriptionRightField subscriptionRight = new SubscriptionRightField();

    /**
     * This field informs that the securities are traded the first time after the change of the nominal value of shares
     */
    private final SplitField split = new SplitField();

    /**
     * This field informs that the shares are traded the first time after determining the interim dividend rights
     */
    private final InterimDividendRightField interimDividendRight = new InterimDividendRightField();

    /**
     * The field informing about the system of listing the instrument
     */
    private final QuotationSystemField quotationSystem = new QuotationSystemField();

    /**
     * The field informs if the company entered to Liquidity Support Programme
     */
    private final LiquiditySupportPgeField liquiditySupportPge = new LiquiditySupportPgeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, date, multiplier, accumulatedInterest, openingPrice, maximumPrice, minimumPrice, closingPrice, impliedVolatility, averageWeightedPrice, referencePrice, pctChangePrice, dividendRate, settlementPrice, settlementValue, openPositions, tradingVolume, transactionsNumber, tradingValue, currencyPrice, delta, gamma, rho, theta, vega, endTrading, numberOfInstruments, tradingValueCurrency, interestRate, volatility, strikePrice, shortSellingTradesNumber, volumeShortSellingTrades, valueShortSellingTrades, lastTradeDate, lastTradePrice, blockTradesNumber, volumeBlockTrades, valueBlockTrades, vwapBlocktrade, maximumBlockPrice, minimumBlockPrice, systemId, sourceTimeMicroSecs, multiplierScaleCode, accumulatedInterestScaleCode, openingPriceScaleCode, maximumPriceScaleCode, minimumPriceScaleCode, closingPriceScaleCode, impliedVolatilityScaleCode, averageWeightedPriceScaleCode, referencePriceScaleCode, pctChangePriceScaleCode, dividendRateScaleCode, settlementPriceScaleCode, settlementValueScaleCode, tradingValueScaleCode, currencyPriceScaleCode, deltaScaleCode, gammaScaleCode, rhoScaleCode, thetaScaleCode, vegaScaleCode, tradingValueCurrencyScaleCode, interestRateScaleCode, volatilityScaleCode, strikePriceScaleCode, valueShortSellingTradesScaleCode, lastTradePriceScaleCode, valueBlockTradesScaleCode, vwapBlocktradeScaleCode, maximumBlockPriceScaleCode, minimumBlockPriceScaleCode, statusIndicator, sector, market, shortSale, markerPctChangePrice, symbolDelta, symbolGamma, symbolRho, symbolTheta, symbolVega, segment, lowerLiquidity, dividend, subscriptionRight, split, interimDividendRight, quotationSystem, liquiditySupportPge);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * Stock Exchange date (YYYYMMDD)
     *
     * @return the Date field
     */
    public DateField date() {
        return date;
    }

    /**
     * Multiplier
     *
     * @return the Multiplier field
     */
    public MultiplierField multiplier() {
        return multiplier;
    }

    /**
     * Accumulated interest on the bonds or for mortgage-backed bonds on the day of settling the transaction
     *
     * @return the AccumulatedInterest field
     */
    public AccumulatedInterestField accumulatedInterest() {
        return accumulatedInterest;
    }

    /**
     * Single-price quotation: The first single-price defined at the fixing during a particular stock exchange session
     *
     * @return the OpeningPrice field
     */
    public OpeningPriceField openingPrice() {
        return openingPrice;
    }

    /**
     * Single-price quotation: The maximum single-price during the current stock exchange session
     *
     * @return the MaximumPrice field
     */
    public MaximumPriceField maximumPrice() {
        return maximumPrice;
    }

    /**
     * Single-price quotation: The minimum single-price during the current session
     *
     * @return the MinimumPrice field
     */
    public MinimumPriceField minimumPrice() {
        return minimumPrice;
    }

    /**
     * Single-price quotation: Single-price determined at the last fixing during a particular session
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Implied volatility of WIG 20 index calculated on the basis of the price of the last transaction at the session for options on WIG 20 index with the use of Black-Scholes option pricing model according to algorithm worked out by the WSE, which is available on the website: www.opcje.gpw.pl
     *
     * @return the ImpliedVolatility field
     */
    public ImpliedVolatilityField impliedVolatility() {
        return impliedVolatility;
    }

    /**
     * The average weighted by the trading volume price of concluding the transaction for a particular instrument during a particular stock exchange session
     *
     * @return the AverageWeightedPrice field
     */
    public AverageWeightedPriceField averageWeightedPrice() {
        return averageWeightedPrice;
    }

    /**
     * The reference price valid for the current session
     *
     * @return the ReferencePrice field
     */
    public ReferencePriceField referencePrice() {
        return referencePrice;
    }

    /**
     * Percentage change of the instrument closing price at the current session in relation to the reference price
     *
     * @return the PctChangePrice field
     */
    public PctChangePriceField pctChangePrice() {
        return pctChangePrice;
    }

    /**
     * Dividend rate for the company is given on the basis of dividends paid by companies being the base instrument for futures and options
     *
     * @return the DividendRate field
     */
    public DividendRateField dividendRate() {
        return dividendRate;
    }

    /**
     * The price defined according to the trading conditions depending on the type of instrument
     *
     * @return the SettlementPrice field
     */
    public SettlementPriceField settlementPrice() {
        return settlementPrice;
    }

    /**
     * The price defined depending on the type of instrument
     *
     * @return the SettlementValue field
     */
    public SettlementValueField settlementValue() {
        return settlementValue;
    }

    /**
     * Number of open positions after the end of the session
     *
     * @return the OpenPositions field
     */
    public OpenPositionsField openPositions() {
        return openPositions;
    }

    /**
     * Accumulated trading volume of all transactions concluded on a particular instrument during the current session
     *
     * @return the TradingVolume field
     */
    public TradingVolumeField tradingVolume() {
        return tradingVolume;
    }

    /**
     * The total number of transactions concluded on a particular instrument during the current market session
     *
     * @return the TransactionsNumber field
     */
    public TransactionsNumberField transactionsNumber() {
        return transactionsNumber;
    }

    /**
     * Accumulated value of all transactions concluded on a particular instrument during the current stock exchange session
     *
     * @return the TradingValue field
     */
    public TradingValueField tradingValue() {
        return tradingValue;
    }

    /**
     * The field contains the currency price from the Stock Exchange trading session day
     *
     * @return the CurrencyPrice field
     */
    public CurrencyPriceField currencyPrice() {
        return currencyPrice;
    }

    /**
     * Value of Delta indicator from the current session
     *
     * @return the Delta field
     */
    public DeltaField delta() {
        return delta;
    }

    /**
     * Value of gamma indicator from the current session
     *
     * @return the Gamma field
     */
    public GammaField gamma() {
        return gamma;
    }

    /**
     * Value of rho indicator from the current session
     *
     * @return the Rho field
     */
    public RhoField rho() {
        return rho;
    }

    /**
     * Value of theta indicator from the current session
     *
     * @return the Theta field
     */
    public ThetaField theta() {
        return theta;
    }

    /**
     * Value of vega indicator from the current session
     *
     * @return the Vega field
     */
    public VegaField vega() {
        return vega;
    }

    /**
     * End of trading date (YYYYMMDD)
     *
     * @return the EndTrading field
     */
    public EndTradingField endTrading() {
        return endTrading;
    }

    /**
     * Number of instruments admitted to trading For European type of warrants, the number of warrants in trade is equal to the number of issued warrants, while for the American type of warrants, the number of warrants in trade is equal to the number of issued warrants reduced by the number of executed warrants
     *
     * @return the NumberOfInstruments field
     */
    public NumberOfInstrumentsField numberOfInstruments() {
        return numberOfInstruments;
    }

    /**
     * The field comprises the trading value expressed in trading currency
     *
     * @return the TradingValueCurrency field
     */
    public TradingValueCurrencyField tradingValueCurrency() {
        return tradingValueCurrency;
    }

    /**
     * Interest rate is determined on the basis of WIBOR/WIBID rates for each expiration date of options and futures
     *
     * @return the InterestRate field
     */
    public InterestRateField interestRate() {
        return interestRate;
    }

    /**
     * Volatility to be calculated is based on the implied volatility (provided in field ImpliedVolatility) according to algorithm worked out by the WSE, which is available on the website: www.opcje.gpw.pl
     *
     * @return the Volatility field
     */
    public VolatilityField volatility() {
        return volatility;
    }

    /**
     * The specified price of an option contract at which the contract may be exercised, whereby a call option buyer can buy the underlying or a put option buyer can sell the underlying
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Field should be ignored
     *
     * @return the ShortSellingTradesNumber field
     */
    public ShortSellingTradesNumberField shortSellingTradesNumber() {
        return shortSellingTradesNumber;
    }

    /**
     * Field should be ignored
     *
     * @return the VolumeShortSellingTrades field
     */
    public VolumeShortSellingTradesField volumeShortSellingTrades() {
        return volumeShortSellingTrades;
    }

    /**
     * Field should be ignored
     *
     * @return the ValueShortSellingTrades field
     */
    public ValueShortSellingTradesField valueShortSellingTrades() {
        return valueShortSellingTrades;
    }

    /**
     * The date of execution of the last trade for the given instrument (YYYYMMDD)
     *
     * @return the LastTradeDate field
     */
    public LastTradeDateField lastTradeDate() {
        return lastTradeDate;
    }

    /**
     * The price of the last trade for given instrument
     *
     * @return the LastTradePrice field
     */
    public LastTradePriceField lastTradePrice() {
        return lastTradePrice;
    }

    /**
     * The total number of block trades concluded on a particular instrument during the current trading session
     *
     * @return the BlockTradesNumber field
     */
    public BlockTradesNumberField blockTradesNumber() {
        return blockTradesNumber;
    }

    /**
     * The total turnover volume of block trades concluded on a particular instrument during the current trading session
     *
     * @return the VolumeBlockTrades field
     */
    public VolumeBlockTradesField volumeBlockTrades() {
        return volumeBlockTrades;
    }

    /**
     * The total turnover value of block trades concluded on a particular instrument during the current trading session
     *
     * @return the ValueBlockTrades field
     */
    public ValueBlockTradesField valueBlockTrades() {
        return valueBlockTrades;
    }

    /**
     * Volume weighted average price of block trades for a particular instrument during a particular trading session, calculated according the following algorithm: ( TCS trade price * TCS trade volume ) /  (TCS trade volume) If no block trades were concluded during the trading session, the field is completed with zeros
     *
     * @return the VwapBlocktrade field
     */
    public VwapBlocktradeField vwapBlocktrade() {
        return vwapBlocktrade;
    }

    /**
     * Maximum price of block trades in the instrument during the current trading session
     *
     * @return the MaximumBlockPrice field
     */
    public MaximumBlockPriceField maximumBlockPrice() {
        return maximumBlockPrice;
    }

    /**
     * Minimum price of block trades in the instrument during the current trading session
     *
     * @return the MinimumBlockPrice field
     */
    public MinimumBlockPriceField minimumBlockPrice() {
        return minimumBlockPrice;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of micro seconds
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * To be combined with Multiplier
     *
     * @return the MultiplierScaleCode field
     */
    public MultiplierScaleCodeField multiplierScaleCode() {
        return multiplierScaleCode;
    }

    /**
     * Applicable to the accumulated interest
     *
     * @return the AccumulatedInterestScaleCode field
     */
    public AccumulatedInterestScaleCodeField accumulatedInterestScaleCode() {
        return accumulatedInterestScaleCode;
    }

    /**
     * Applicable to the opening price
     *
     * @return the OpeningPriceScaleCode field
     */
    public OpeningPriceScaleCodeField openingPriceScaleCode() {
        return openingPriceScaleCode;
    }

    /**
     * Applicable to the maximum price
     *
     * @return the MaximumPriceScaleCode field
     */
    public MaximumPriceScaleCodeField maximumPriceScaleCode() {
        return maximumPriceScaleCode;
    }

    /**
     * Applicable to the minimum price
     *
     * @return the MinimumPriceScaleCode field
     */
    public MinimumPriceScaleCodeField minimumPriceScaleCode() {
        return minimumPriceScaleCode;
    }

    /**
     * Applicable to the closing price
     *
     * @return the ClosingPriceScaleCode field
     */
    public ClosingPriceScaleCodeField closingPriceScaleCode() {
        return closingPriceScaleCode;
    }

    /**
     * Applicable to the implied volatility
     *
     * @return the ImpliedVolatilityScaleCode field
     */
    public ImpliedVolatilityScaleCodeField impliedVolatilityScaleCode() {
        return impliedVolatilityScaleCode;
    }

    /**
     * Applicable to the average weighted price
     *
     * @return the AverageWeightedPriceScaleCode field
     */
    public AverageWeightedPriceScaleCodeField averageWeightedPriceScaleCode() {
        return averageWeightedPriceScaleCode;
    }

    /**
     * Applicable to the reference price
     *
     * @return the ReferencePriceScaleCode field
     */
    public ReferencePriceScaleCodeField referencePriceScaleCode() {
        return referencePriceScaleCode;
    }

    /**
     * Applicable to the percentage change price
     *
     * @return the PctChangePriceScaleCode field
     */
    public PctChangePriceScaleCodeField pctChangePriceScaleCode() {
        return pctChangePriceScaleCode;
    }

    /**
     * Applicable to the dividend rate
     *
     * @return the DividendRateScaleCode field
     */
    public DividendRateScaleCodeField dividendRateScaleCode() {
        return dividendRateScaleCode;
    }

    /**
     * Applicable to the settlement price
     *
     * @return the SettlementPriceScaleCode field
     */
    public SettlementPriceScaleCodeField settlementPriceScaleCode() {
        return settlementPriceScaleCode;
    }

    /**
     * Applicable to the settlement value
     *
     * @return the SettlementValueScaleCode field
     */
    public SettlementValueScaleCodeField settlementValueScaleCode() {
        return settlementValueScaleCode;
    }

    /**
     * Applicable to the trading value
     *
     * @return the TradingValueScaleCode field
     */
    public TradingValueScaleCodeField tradingValueScaleCode() {
        return tradingValueScaleCode;
    }

    /**
     * Applicable to the currency price
     *
     * @return the CurrencyPriceScaleCode field
     */
    public CurrencyPriceScaleCodeField currencyPriceScaleCode() {
        return currencyPriceScaleCode;
    }

    /**
     * Applicable to the delta
     *
     * @return the DeltaScaleCode field
     */
    public DeltaScaleCodeField deltaScaleCode() {
        return deltaScaleCode;
    }

    /**
     * Applicable to the gamma
     *
     * @return the GammaScaleCode field
     */
    public GammaScaleCodeField gammaScaleCode() {
        return gammaScaleCode;
    }

    /**
     * Applicable to the rho
     *
     * @return the RhoScaleCode field
     */
    public RhoScaleCodeField rhoScaleCode() {
        return rhoScaleCode;
    }

    /**
     * Applicable to the theta
     *
     * @return the ThetaScaleCode field
     */
    public ThetaScaleCodeField thetaScaleCode() {
        return thetaScaleCode;
    }

    /**
     * Applicable to the vega
     *
     * @return the VegaScaleCode field
     */
    public VegaScaleCodeField vegaScaleCode() {
        return vegaScaleCode;
    }

    /**
     * Applicable to the trading value
     *
     * @return the TradingValueCurrencyScaleCode field
     */
    public TradingValueCurrencyScaleCodeField tradingValueCurrencyScaleCode() {
        return tradingValueCurrencyScaleCode;
    }

    /**
     * Applicable to the interest rate
     *
     * @return the InterestRateScaleCode field
     */
    public InterestRateScaleCodeField interestRateScaleCode() {
        return interestRateScaleCode;
    }

    /**
     * Applicable to the volatility
     *
     * @return the VolatilityScaleCode field
     */
    public VolatilityScaleCodeField volatilityScaleCode() {
        return volatilityScaleCode;
    }

    /**
     * Applicable to the strike price
     *
     * @return the StrikePriceScaleCode field
     */
    public StrikePriceScaleCodeField strikePriceScaleCode() {
        return strikePriceScaleCode;
    }

    /**
     * Field should be ignored
     *
     * @return the ValueShortSellingTradesScaleCode field
     */
    public ValueShortSellingTradesScaleCodeField valueShortSellingTradesScaleCode() {
        return valueShortSellingTradesScaleCode;
    }

    /**
     * Applicable to the last trade price
     *
     * @return the LastTradePriceScaleCode field
     */
    public LastTradePriceScaleCodeField lastTradePriceScaleCode() {
        return lastTradePriceScaleCode;
    }

    /**
     * Applicable to the value of the block trades
     *
     * @return the ValueBlockTradesScaleCode field
     */
    public ValueBlockTradesScaleCodeField valueBlockTradesScaleCode() {
        return valueBlockTradesScaleCode;
    }

    /**
     * Applicable to the VWAP block trade
     *
     * @return the VwapBlocktradeScaleCode field
     */
    public VwapBlocktradeScaleCodeField vwapBlocktradeScaleCode() {
        return vwapBlocktradeScaleCode;
    }

    /**
     * Applicable to the maximum block price
     *
     * @return the MaximumBlockPriceScaleCode field
     */
    public MaximumBlockPriceScaleCodeField maximumBlockPriceScaleCode() {
        return maximumBlockPriceScaleCode;
    }

    /**
     * Applicable to the minimum block price
     *
     * @return the MinimumBlockPriceScaleCode field
     */
    public MinimumBlockPriceScaleCodeField minimumBlockPriceScaleCode() {
        return minimumBlockPriceScaleCode;
    }

    /**
     * Defines the status of the instrument at the end of the stock exchange session
     *
     * @return the StatusIndicator field
     */
    public StatusIndicatorField statusIndicator() {
        return statusIndicator;
    }

    /**
     * Defines the sector of the economy that the company belongs to
     *
     * @return the Sector field
     */
    public SectorField sector() {
        return sector;
    }

    /**
     * Defines the market the instrument belongs to
     *
     * @return the Market field
     */
    public MarketField market() {
        return market;
    }

    /**
     * Field should be ignored
     *
     * @return the ShortSale field
     */
    public ShortSaleField shortSale() {
        return shortSale;
    }

    /**
     * The field contains the market of the percentage change of the instrument closing price from the current session in relation to the reference price
     *
     * @return the MarkerPctChangePrice field
     */
    public MarkerPctChangePriceField markerPctChangePrice() {
        return markerPctChangePrice;
    }

    /**
     * The field contains a symbol of Delta indicator from the current session
     *
     * @return the SymbolDelta field
     */
    public SymbolDeltaField symbolDelta() {
        return symbolDelta;
    }

    /**
     * The field contains a symbol of Gamma indicator from the current session
     *
     * @return the SymbolGamma field
     */
    public SymbolGammaField symbolGamma() {
        return symbolGamma;
    }

    /**
     * The field contains a symbol of Rho indicator from the current session
     *
     * @return the SymbolRho field
     */
    public SymbolRhoField symbolRho() {
        return symbolRho;
    }

    /**
     * The field contains a symbol of Theta indicator from the current session
     *
     * @return the SymbolTheta field
     */
    public SymbolThetaField symbolTheta() {
        return symbolTheta;
    }

    /**
     * The field contains a symbol of Vega indicator from the current session
     *
     * @return the SymbolVega field
     */
    public SymbolVegaField symbolVega() {
        return symbolVega;
    }

    /**
     * Informs in which segment the instrument is traded
     *
     * @return the Segment field
     */
    public SegmentField segment() {
        return segment;
    }

    /**
     * The field informs if the company was qualified to Lower Liquidity Space
     *
     * @return the LowerLiquidity field
     */
    public LowerLiquidityField lowerLiquidity() {
        return lowerLiquidity;
    }

    /**
     * This field informs that the instruments are traded the first time after determining the right to dividend
     *
     * @return the Dividend field
     */
    public DividendField dividend() {
        return dividend;
    }

    /**
     * This field informs that the securities are traded the first time after determining the subscription right
     *
     * @return the SubscriptionRight field
     */
    public SubscriptionRightField subscriptionRight() {
        return subscriptionRight;
    }

    /**
     * This field informs that the securities are traded the first time after the change of the nominal value of shares
     *
     * @return the Split field
     */
    public SplitField split() {
        return split;
    }

    /**
     * This field informs that the shares are traded the first time after determining the interim dividend rights
     *
     * @return the InterimDividendRight field
     */
    public InterimDividendRightField interimDividendRight() {
        return interimDividendRight;
    }

    /**
     * The field informing about the system of listing the instrument
     *
     * @return the QuotationSystem field
     */
    public QuotationSystemField quotationSystem() {
        return quotationSystem;
    }

    /**
     * The field informs if the company entered to Liquidity Support Programme
     *
     * @return the LiquiditySupportPge field
     */
    public LiquiditySupportPgeField liquiditySupportPge() {
        return liquiditySupportPge;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!date.parse(data, cursor)) {
            return false;
        }
        cursor += DateField.BYTE_LENGTH;
        if (!multiplier.parse(data, cursor)) {
            return false;
        }
        cursor += MultiplierField.BYTE_LENGTH;
        if (!accumulatedInterest.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedInterestField.BYTE_LENGTH;
        if (!openingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceField.BYTE_LENGTH;
        if (!maximumPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumPriceField.BYTE_LENGTH;
        if (!minimumPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumPriceField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!impliedVolatility.parse(data, cursor)) {
            return false;
        }
        cursor += ImpliedVolatilityField.BYTE_LENGTH;
        if (!averageWeightedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AverageWeightedPriceField.BYTE_LENGTH;
        if (!referencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ReferencePriceField.BYTE_LENGTH;
        if (!pctChangePrice.parse(data, cursor)) {
            return false;
        }
        cursor += PctChangePriceField.BYTE_LENGTH;
        if (!dividendRate.parse(data, cursor)) {
            return false;
        }
        cursor += DividendRateField.BYTE_LENGTH;
        if (!settlementPrice.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPriceField.BYTE_LENGTH;
        if (!settlementValue.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementValueField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!openPositions.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPositionsField.BYTE_LENGTH;
        if (!tradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TradingVolumeField.BYTE_LENGTH;
        if (!transactionsNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionsNumberField.BYTE_LENGTH;
        if (!tradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += TradingValueField.BYTE_LENGTH;
        if (!currencyPrice.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyPriceField.BYTE_LENGTH;
        if (!delta.parse(data, cursor)) {
            return false;
        }
        cursor += DeltaField.BYTE_LENGTH;
        if (!gamma.parse(data, cursor)) {
            return false;
        }
        cursor += GammaField.BYTE_LENGTH;
        if (!rho.parse(data, cursor)) {
            return false;
        }
        cursor += RhoField.BYTE_LENGTH;
        if (!theta.parse(data, cursor)) {
            return false;
        }
        cursor += ThetaField.BYTE_LENGTH;
        if (!vega.parse(data, cursor)) {
            return false;
        }
        cursor += VegaField.BYTE_LENGTH;
        if (!endTrading.parse(data, cursor)) {
            return false;
        }
        cursor += EndTradingField.BYTE_LENGTH;
        if (!numberOfInstruments.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfInstrumentsField.BYTE_LENGTH;
        if (!tradingValueCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += TradingValueCurrencyField.BYTE_LENGTH;
        if (!interestRate.parse(data, cursor)) {
            return false;
        }
        cursor += InterestRateField.BYTE_LENGTH;
        if (!volatility.parse(data, cursor)) {
            return false;
        }
        cursor += VolatilityField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!shortSellingTradesNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSellingTradesNumberField.BYTE_LENGTH;
        if (!volumeShortSellingTrades.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeShortSellingTradesField.BYTE_LENGTH;
        if (!valueShortSellingTrades.parse(data, cursor)) {
            return false;
        }
        cursor += ValueShortSellingTradesField.BYTE_LENGTH;
        if (!lastTradeDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradeDateField.BYTE_LENGTH;
        if (!lastTradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradePriceField.BYTE_LENGTH;
        if (!blockTradesNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BlockTradesNumberField.BYTE_LENGTH;
        if (!volumeBlockTrades.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeBlockTradesField.BYTE_LENGTH;
        if (!valueBlockTrades.parse(data, cursor)) {
            return false;
        }
        cursor += ValueBlockTradesField.BYTE_LENGTH;
        if (!vwapBlocktrade.parse(data, cursor)) {
            return false;
        }
        cursor += VwapBlocktradeField.BYTE_LENGTH;
        if (!maximumBlockPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumBlockPriceField.BYTE_LENGTH;
        if (!minimumBlockPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumBlockPriceField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!multiplierScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += MultiplierScaleCodeField.BYTE_LENGTH;
        if (!accumulatedInterestScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedInterestScaleCodeField.BYTE_LENGTH;
        if (!openingPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceScaleCodeField.BYTE_LENGTH;
        if (!maximumPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumPriceScaleCodeField.BYTE_LENGTH;
        if (!minimumPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumPriceScaleCodeField.BYTE_LENGTH;
        if (!closingPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceScaleCodeField.BYTE_LENGTH;
        if (!impliedVolatilityScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += ImpliedVolatilityScaleCodeField.BYTE_LENGTH;
        if (!averageWeightedPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += AverageWeightedPriceScaleCodeField.BYTE_LENGTH;
        if (!referencePriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReferencePriceScaleCodeField.BYTE_LENGTH;
        if (!pctChangePriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PctChangePriceScaleCodeField.BYTE_LENGTH;
        if (!dividendRateScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += DividendRateScaleCodeField.BYTE_LENGTH;
        if (!settlementPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPriceScaleCodeField.BYTE_LENGTH;
        if (!settlementValueScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementValueScaleCodeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!tradingValueScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingValueScaleCodeField.BYTE_LENGTH;
        if (!currencyPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyPriceScaleCodeField.BYTE_LENGTH;
        if (!deltaScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += DeltaScaleCodeField.BYTE_LENGTH;
        if (!gammaScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += GammaScaleCodeField.BYTE_LENGTH;
        if (!rhoScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += RhoScaleCodeField.BYTE_LENGTH;
        if (!thetaScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += ThetaScaleCodeField.BYTE_LENGTH;
        if (!vegaScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += VegaScaleCodeField.BYTE_LENGTH;
        if (!tradingValueCurrencyScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingValueCurrencyScaleCodeField.BYTE_LENGTH;
        if (!interestRateScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += InterestRateScaleCodeField.BYTE_LENGTH;
        if (!volatilityScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += VolatilityScaleCodeField.BYTE_LENGTH;
        if (!strikePriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceScaleCodeField.BYTE_LENGTH;
        if (!valueShortSellingTradesScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += ValueShortSellingTradesScaleCodeField.BYTE_LENGTH;
        if (!lastTradePriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradePriceScaleCodeField.BYTE_LENGTH;
        if (!valueBlockTradesScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += ValueBlockTradesScaleCodeField.BYTE_LENGTH;
        if (!vwapBlocktradeScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += VwapBlocktradeScaleCodeField.BYTE_LENGTH;
        if (!maximumBlockPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumBlockPriceScaleCodeField.BYTE_LENGTH;
        if (!minimumBlockPriceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumBlockPriceScaleCodeField.BYTE_LENGTH;
        if (!statusIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += StatusIndicatorField.BYTE_LENGTH;
        if (!sector.parse(data, cursor)) {
            return false;
        }
        cursor += SectorField.BYTE_LENGTH;
        if (!market.parse(data, cursor)) {
            return false;
        }
        cursor += MarketField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!shortSale.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSaleField.BYTE_LENGTH;
        if (!markerPctChangePrice.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerPctChangePriceField.BYTE_LENGTH;
        if (!symbolDelta.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolDeltaField.BYTE_LENGTH;
        if (!symbolGamma.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolGammaField.BYTE_LENGTH;
        if (!symbolRho.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolRhoField.BYTE_LENGTH;
        if (!symbolTheta.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolThetaField.BYTE_LENGTH;
        if (!symbolVega.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolVegaField.BYTE_LENGTH;
        cursor += 6; // padding
        if (!segment.parse(data, cursor)) {
            return false;
        }
        cursor += SegmentField.BYTE_LENGTH;
        if (!lowerLiquidity.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLiquidityField.BYTE_LENGTH;
        if (!dividend.parse(data, cursor)) {
            return false;
        }
        cursor += DividendField.BYTE_LENGTH;
        if (!subscriptionRight.parse(data, cursor)) {
            return false;
        }
        cursor += SubscriptionRightField.BYTE_LENGTH;
        if (!split.parse(data, cursor)) {
            return false;
        }
        cursor += SplitField.BYTE_LENGTH;
        if (!interimDividendRight.parse(data, cursor)) {
            return false;
        }
        cursor += InterimDividendRightField.BYTE_LENGTH;
        if (!quotationSystem.parse(data, cursor)) {
            return false;
        }
        cursor += QuotationSystemField.BYTE_LENGTH;
        if (!liquiditySupportPge.parse(data, cursor)) {
            return false;
        }
        cursor += LiquiditySupportPgeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = date.encode(data, cursor);
        cursor = multiplier.encode(data, cursor);
        cursor = accumulatedInterest.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = maximumPrice.encode(data, cursor);
        cursor = minimumPrice.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = impliedVolatility.encode(data, cursor);
        cursor = averageWeightedPrice.encode(data, cursor);
        cursor = referencePrice.encode(data, cursor);
        cursor = pctChangePrice.encode(data, cursor);
        cursor = dividendRate.encode(data, cursor);
        cursor = settlementPrice.encode(data, cursor);
        cursor = settlementValue.encode(data, cursor);
        if (buffer != null && buffer.length >= 72) {
            System.arraycopy(buffer, 68, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = openPositions.encode(data, cursor);
        cursor = tradingVolume.encode(data, cursor);
        cursor = transactionsNumber.encode(data, cursor);
        cursor = tradingValue.encode(data, cursor);
        cursor = currencyPrice.encode(data, cursor);
        cursor = delta.encode(data, cursor);
        cursor = gamma.encode(data, cursor);
        cursor = rho.encode(data, cursor);
        cursor = theta.encode(data, cursor);
        cursor = vega.encode(data, cursor);
        cursor = endTrading.encode(data, cursor);
        cursor = numberOfInstruments.encode(data, cursor);
        cursor = tradingValueCurrency.encode(data, cursor);
        cursor = interestRate.encode(data, cursor);
        cursor = volatility.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = shortSellingTradesNumber.encode(data, cursor);
        cursor = volumeShortSellingTrades.encode(data, cursor);
        cursor = valueShortSellingTrades.encode(data, cursor);
        cursor = lastTradeDate.encode(data, cursor);
        cursor = lastTradePrice.encode(data, cursor);
        cursor = blockTradesNumber.encode(data, cursor);
        cursor = volumeBlockTrades.encode(data, cursor);
        cursor = valueBlockTrades.encode(data, cursor);
        cursor = vwapBlocktrade.encode(data, cursor);
        cursor = maximumBlockPrice.encode(data, cursor);
        cursor = minimumBlockPrice.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = multiplierScaleCode.encode(data, cursor);
        cursor = accumulatedInterestScaleCode.encode(data, cursor);
        cursor = openingPriceScaleCode.encode(data, cursor);
        cursor = maximumPriceScaleCode.encode(data, cursor);
        cursor = minimumPriceScaleCode.encode(data, cursor);
        cursor = closingPriceScaleCode.encode(data, cursor);
        cursor = impliedVolatilityScaleCode.encode(data, cursor);
        cursor = averageWeightedPriceScaleCode.encode(data, cursor);
        cursor = referencePriceScaleCode.encode(data, cursor);
        cursor = pctChangePriceScaleCode.encode(data, cursor);
        cursor = dividendRateScaleCode.encode(data, cursor);
        cursor = settlementPriceScaleCode.encode(data, cursor);
        cursor = settlementValueScaleCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 208) {
            System.arraycopy(buffer, 207, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = tradingValueScaleCode.encode(data, cursor);
        cursor = currencyPriceScaleCode.encode(data, cursor);
        cursor = deltaScaleCode.encode(data, cursor);
        cursor = gammaScaleCode.encode(data, cursor);
        cursor = rhoScaleCode.encode(data, cursor);
        cursor = thetaScaleCode.encode(data, cursor);
        cursor = vegaScaleCode.encode(data, cursor);
        cursor = tradingValueCurrencyScaleCode.encode(data, cursor);
        cursor = interestRateScaleCode.encode(data, cursor);
        cursor = volatilityScaleCode.encode(data, cursor);
        cursor = strikePriceScaleCode.encode(data, cursor);
        cursor = valueShortSellingTradesScaleCode.encode(data, cursor);
        cursor = lastTradePriceScaleCode.encode(data, cursor);
        cursor = valueBlockTradesScaleCode.encode(data, cursor);
        cursor = vwapBlocktradeScaleCode.encode(data, cursor);
        cursor = maximumBlockPriceScaleCode.encode(data, cursor);
        cursor = minimumBlockPriceScaleCode.encode(data, cursor);
        cursor = statusIndicator.encode(data, cursor);
        cursor = sector.encode(data, cursor);
        cursor = market.encode(data, cursor);
        if (buffer != null && buffer.length >= 231) {
            System.arraycopy(buffer, 230, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = shortSale.encode(data, cursor);
        cursor = markerPctChangePrice.encode(data, cursor);
        cursor = symbolDelta.encode(data, cursor);
        cursor = symbolGamma.encode(data, cursor);
        cursor = symbolRho.encode(data, cursor);
        cursor = symbolTheta.encode(data, cursor);
        cursor = symbolVega.encode(data, cursor);
        if (buffer != null && buffer.length >= 244) {
            System.arraycopy(buffer, 238, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
        cursor = segment.encode(data, cursor);
        cursor = lowerLiquidity.encode(data, cursor);
        cursor = dividend.encode(data, cursor);
        cursor = subscriptionRight.encode(data, cursor);
        cursor = split.encode(data, cursor);
        cursor = interimDividendRight.encode(data, cursor);
        cursor = quotationSystem.encode(data, cursor);
        cursor = liquiditySupportPge.encode(data, cursor);
        if (buffer != null && buffer.length >= 260) {
            System.arraycopy(buffer, 259, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "Date" -> Optional.of(date);
            case "Multiplier" -> Optional.of(multiplier);
            case "AccumulatedInterest" -> Optional.of(accumulatedInterest);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "MaximumPrice" -> Optional.of(maximumPrice);
            case "MinimumPrice" -> Optional.of(minimumPrice);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "ImpliedVolatility" -> Optional.of(impliedVolatility);
            case "AverageWeightedPrice" -> Optional.of(averageWeightedPrice);
            case "ReferencePrice" -> Optional.of(referencePrice);
            case "PctChangePrice" -> Optional.of(pctChangePrice);
            case "DividendRate" -> Optional.of(dividendRate);
            case "SettlementPrice" -> Optional.of(settlementPrice);
            case "SettlementValue" -> Optional.of(settlementValue);
            case "OpenPositions" -> Optional.of(openPositions);
            case "TradingVolume" -> Optional.of(tradingVolume);
            case "TransactionsNumber" -> Optional.of(transactionsNumber);
            case "TradingValue" -> Optional.of(tradingValue);
            case "CurrencyPrice" -> Optional.of(currencyPrice);
            case "Delta" -> Optional.of(delta);
            case "Gamma" -> Optional.of(gamma);
            case "Rho" -> Optional.of(rho);
            case "Theta" -> Optional.of(theta);
            case "Vega" -> Optional.of(vega);
            case "EndTrading" -> Optional.of(endTrading);
            case "NumberOfInstruments" -> Optional.of(numberOfInstruments);
            case "TradingValueCurrency" -> Optional.of(tradingValueCurrency);
            case "InterestRate" -> Optional.of(interestRate);
            case "Volatility" -> Optional.of(volatility);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "ShortSellingTradesNumber" -> Optional.of(shortSellingTradesNumber);
            case "VolumeShortSellingTrades" -> Optional.of(volumeShortSellingTrades);
            case "ValueShortSellingTrades" -> Optional.of(valueShortSellingTrades);
            case "LastTradeDate" -> Optional.of(lastTradeDate);
            case "LastTradePrice" -> Optional.of(lastTradePrice);
            case "BlockTradesNumber" -> Optional.of(blockTradesNumber);
            case "VolumeBlockTrades" -> Optional.of(volumeBlockTrades);
            case "ValueBlockTrades" -> Optional.of(valueBlockTrades);
            case "VwapBlocktrade" -> Optional.of(vwapBlocktrade);
            case "MaximumBlockPrice" -> Optional.of(maximumBlockPrice);
            case "MinimumBlockPrice" -> Optional.of(minimumBlockPrice);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "MultiplierScaleCode" -> Optional.of(multiplierScaleCode);
            case "AccumulatedInterestScaleCode" -> Optional.of(accumulatedInterestScaleCode);
            case "OpeningPriceScaleCode" -> Optional.of(openingPriceScaleCode);
            case "MaximumPriceScaleCode" -> Optional.of(maximumPriceScaleCode);
            case "MinimumPriceScaleCode" -> Optional.of(minimumPriceScaleCode);
            case "ClosingPriceScaleCode" -> Optional.of(closingPriceScaleCode);
            case "ImpliedVolatilityScaleCode" -> Optional.of(impliedVolatilityScaleCode);
            case "AverageWeightedPriceScaleCode" -> Optional.of(averageWeightedPriceScaleCode);
            case "ReferencePriceScaleCode" -> Optional.of(referencePriceScaleCode);
            case "PctChangePriceScaleCode" -> Optional.of(pctChangePriceScaleCode);
            case "DividendRateScaleCode" -> Optional.of(dividendRateScaleCode);
            case "SettlementPriceScaleCode" -> Optional.of(settlementPriceScaleCode);
            case "SettlementValueScaleCode" -> Optional.of(settlementValueScaleCode);
            case "TradingValueScaleCode" -> Optional.of(tradingValueScaleCode);
            case "CurrencyPriceScaleCode" -> Optional.of(currencyPriceScaleCode);
            case "DeltaScaleCode" -> Optional.of(deltaScaleCode);
            case "GammaScaleCode" -> Optional.of(gammaScaleCode);
            case "RhoScaleCode" -> Optional.of(rhoScaleCode);
            case "ThetaScaleCode" -> Optional.of(thetaScaleCode);
            case "VegaScaleCode" -> Optional.of(vegaScaleCode);
            case "TradingValueCurrencyScaleCode" -> Optional.of(tradingValueCurrencyScaleCode);
            case "InterestRateScaleCode" -> Optional.of(interestRateScaleCode);
            case "VolatilityScaleCode" -> Optional.of(volatilityScaleCode);
            case "StrikePriceScaleCode" -> Optional.of(strikePriceScaleCode);
            case "ValueShortSellingTradesScaleCode" -> Optional.of(valueShortSellingTradesScaleCode);
            case "LastTradePriceScaleCode" -> Optional.of(lastTradePriceScaleCode);
            case "ValueBlockTradesScaleCode" -> Optional.of(valueBlockTradesScaleCode);
            case "VwapBlocktradeScaleCode" -> Optional.of(vwapBlocktradeScaleCode);
            case "MaximumBlockPriceScaleCode" -> Optional.of(maximumBlockPriceScaleCode);
            case "MinimumBlockPriceScaleCode" -> Optional.of(minimumBlockPriceScaleCode);
            case "StatusIndicator" -> Optional.of(statusIndicator);
            case "Sector" -> Optional.of(sector);
            case "Market" -> Optional.of(market);
            case "ShortSale" -> Optional.of(shortSale);
            case "MarkerPctChangePrice" -> Optional.of(markerPctChangePrice);
            case "SymbolDelta" -> Optional.of(symbolDelta);
            case "SymbolGamma" -> Optional.of(symbolGamma);
            case "SymbolRho" -> Optional.of(symbolRho);
            case "SymbolTheta" -> Optional.of(symbolTheta);
            case "SymbolVega" -> Optional.of(symbolVega);
            case "Segment" -> Optional.of(segment);
            case "LowerLiquidity" -> Optional.of(lowerLiquidity);
            case "Dividend" -> Optional.of(dividend);
            case "SubscriptionRight" -> Optional.of(subscriptionRight);
            case "Split" -> Optional.of(split);
            case "InterimDividendRight" -> Optional.of(interimDividendRight);
            case "QuotationSystem" -> Optional.of(quotationSystem);
            case "LiquiditySupportPge" -> Optional.of(liquiditySupportPge);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SessionSummaryMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
