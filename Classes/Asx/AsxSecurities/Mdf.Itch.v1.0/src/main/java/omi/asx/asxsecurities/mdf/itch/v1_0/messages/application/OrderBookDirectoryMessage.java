package omi.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.AliasNameField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.AssetNameField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CfiCodeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CommodityCodeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ContractMultiplierField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DecimalsInMultiplierField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DeliverableField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ExchangeIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ExpirationDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ExternallyPriceSourcedField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.FinancialProductField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ForeignOwnershipRestrictionField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.InstrumentTypeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.IsinField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.IssuerField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.LastTradedDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.LastTradingTimeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.LongNameField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MarketIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MaxOrderQuantityField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MinOrderQuantityField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MinimumValueForInitialTradeReportField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MultiplierField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NominalValueField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfDecimalsInField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfDecimalsInNominalValueField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfDecimalsInPriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfDecimalsInStrikePriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfLegsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfOutstandingEquitiesField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfSettlementDaysField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfTradableEquitiesField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OptionStyleField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OptionTypeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.PartitionIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.PriceUnitField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.PrimaryField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.RoundLotSizeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.SectorCodeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.SettlementDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.StatusField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.StrikePriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.SymbolField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TestOrderBookField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampNanosecondsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TradableField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TradingCurrencyField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.UpperLevelSeriesField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.UpperSeriesLevelOrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Field;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.PrintOptions;

/**
 * Represents the OrderBookDirectoryMessage message from the Mdf protocol.
 *
 * <p>Disseminated at the start of each trading day for all active securities, including halted securities.</p>
 */
public final class OrderBookDirectoryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 366;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Book Directory Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final TimestampNanosecondsField timestampNanoseconds = new TimestampNanosecondsField();

    /**
     * Denotes the primary identifier of an order book.
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * Is always zero
     */
    private final PartitionIdField partitionId = new PartitionIdField();

    /**
     * Orderbook symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Human-readable long name of orderbook
     */
    private final LongNameField longName = new LongNameField();

    /**
     * ISIN code identifying security
     */
    private final IsinField isin = new IsinField();

    /**
     * Is currently always set to N/A
     */
    private final AssetNameField assetName = new AssetNameField();

    /**
     * Financial product
     */
    private final FinancialProductField financialProduct = new FinancialProductField();

    /**
     * Trading currency
     */
    private final TradingCurrencyField tradingCurrency = new TradingCurrencyField();

    /**
     * This value defines the number of decimals used in price for this order book.
     */
    private final NumberOfDecimalsInPriceField numberOfDecimalsInPrice = new NumberOfDecimalsInPriceField();

    /**
     * This value defines the number of decimals in Nominal Value.
     */
    private final NumberOfDecimalsInNominalValueField numberOfDecimalsInNominalValue = new NumberOfDecimalsInNominalValueField();

    /**
     * Indicates the quantity that represents a round lot for the issue.
     */
    private final RoundLotSizeField roundLotSize = new RoundLotSizeField();

    /**
     * Nominal value
     */
    private final NominalValueField nominalValue = new NominalValueField();

    /**
     * Number of legs. Only applicable for combination instruments
     */
    private final NumberOfLegsField numberOfLegs = new NumberOfLegsField();

    /**
     * ID of the Underlying instrument (Underlying Order Book ID)
     */
    private final CommodityCodeField commodityCode = new CommodityCodeField();

    /**
     * Only applicable for derivative instruments
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * Date of expiration. 0 for instruments that do not have an Expiration date
     */
    private final ExpirationDateField expirationDate = new ExpirationDateField();

    /**
     * This value defines the number of decimals used in Strike Price for this order book.
     */
    private final NumberOfDecimalsInStrikePriceField numberOfDecimalsInStrikePrice = new NumberOfDecimalsInStrikePriceField();

    /**
     * Option type
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * Market ID
     */
    private final MarketIdField marketId = new MarketIdField();

    /**
     * Exchange code
     */
    private final ExchangeIdField exchangeId = new ExchangeIdField();

    /**
     * Currently not in use
     */
    private final NumberOfDecimalsInField numberOfDecimalsIn = new NumberOfDecimalsInField();

    /**
     * Sector Code (Currently set to N/A)
     */
    private final SectorCodeField sectorCode = new SectorCodeField();

    /**
     * The number of shares/equities held by all shareholders (Currently set to 0)
     */
    private final NumberOfTradableEquitiesField numberOfTradableEquities = new NumberOfTradableEquitiesField();

    /**
     * The number of shares/equities available for trading at the exchange, also called floating shares (Currently set to 0).
     */
    private final NumberOfOutstandingEquitiesField numberOfOutstandingEquities = new NumberOfOutstandingEquitiesField();

    /**
     * This is the last date the asset can be traded.
     */
    private final LastTradedDateField lastTradedDate = new LastTradedDateField();

    /**
     * The number of Underlying Assets one unit of the derivatives contract is based on.
     */
    private final ContractMultiplierField contractMultiplier = new ContractMultiplierField();

    /**
     * Specifies the ratio or multiply factor used to convert from contracts to shares.
     */
    private final MultiplierField multiplier = new MultiplierField();

    /**
     * The number of decimals used for Multiplier or Contract Multiplier.
     */
    private final DecimalsInMultiplierField decimalsInMultiplier = new DecimalsInMultiplierField();

    /**
     * For ASX this will be set to 1
     */
    private final MinOrderQuantityField minOrderQuantity = new MinOrderQuantityField();

    /**
     * For ASX this is the Max value for the field
     */
    private final MaxOrderQuantityField maxOrderQuantity = new MaxOrderQuantityField();

    /**
     * The number of settlement days applicable for trades in this order book
     */
    private final NumberOfSettlementDaysField numberOfSettlementDays = new NumberOfSettlementDaysField();

    /**
     * Primary Order Book
     */
    private final PrimaryField primary = new PrimaryField();

    /**
     * Test Order Book
     */
    private final TestOrderBookField testOrderBook = new TestOrderBookField();

    /**
     * Alias name of orderbook. The Square Bracket Value from the LongName
     */
    private final AliasNameField aliasName = new AliasNameField();

    /**
     * The settlement date
     */
    private final SettlementDateField settlementDate = new SettlementDateField();

    /**
     * Tradable
     */
    private final TradableField tradable = new TradableField();

    /**
     * Indicates if the Item is externally priced
     */
    private final ExternallyPriceSourcedField externallyPriceSourced = new ExternallyPriceSourcedField();

    /**
     * Defines if a series can be delivered or not (cash settlement)
     */
    private final DeliverableField deliverable = new DeliverableField();

    /**
     * Price unit
     */
    private final PriceUnitField priceUnit = new PriceUnitField();

    /**
     * Issuer of underlying
     */
    private final IssuerField issuer = new IssuerField();

    /**
     * Foreign ownership restriction. Incorporated outside country.
     */
    private final ForeignOwnershipRestrictionField foreignOwnershipRestriction = new ForeignOwnershipRestrictionField();

    /**
     * Used in conjunction with Last Traded Date. Set to null if no Last Trading time
     */
    private final LastTradingTimeField lastTradingTime = new LastTradingTimeField();

    /**
     * The Execution Style
     */
    private final OptionStyleField optionStyle = new OptionStyleField();

    /**
     * The required minimum trade value for initial trade reports.
     */
    private final MinimumValueForInitialTradeReportField minimumValueForInitialTradeReport = new MinimumValueForInitialTradeReportField();

    /**
     * Currently it is set to blank. 6 Letter Code in line with the ISO Standard for Classification of Financial Instruments.
     */
    private final CfiCodeField cfiCode = new CfiCodeField();

    /**
     * The Upper-Level series. Only populated for instruments that have an Underlying.
     */
    private final UpperLevelSeriesField upperLevelSeries = new UpperLevelSeriesField();

    /**
     * The Order Book ID of the Upper-Level series. Zero otherwise.
     */
    private final UpperSeriesLevelOrderBookIdField upperSeriesLevelOrderBookId = new UpperSeriesLevelOrderBookIdField();

    /**
     * The four-letter instrument Type
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * Status of the Instrument
     */
    private final StatusField status = new StatusField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampNanoseconds, orderBookId, partitionId, symbol, longName, isin, assetName, financialProduct, tradingCurrency, numberOfDecimalsInPrice, numberOfDecimalsInNominalValue, roundLotSize, nominalValue, numberOfLegs, commodityCode, strikePrice, expirationDate, numberOfDecimalsInStrikePrice, optionType, marketId, exchangeId, numberOfDecimalsIn, sectorCode, numberOfTradableEquities, numberOfOutstandingEquities, lastTradedDate, contractMultiplier, multiplier, decimalsInMultiplier, minOrderQuantity, maxOrderQuantity, numberOfSettlementDays, primary, testOrderBook, aliasName, settlementDate, tradable, externallyPriceSourced, deliverable, priceUnit, issuer, foreignOwnershipRestriction, lastTradingTime, optionStyle, minimumValueForInitialTradeReport, cfiCode, upperLevelSeries, upperSeriesLevelOrderBookId, instrumentType, status);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the TimestampNanoseconds field
     */
    public TimestampNanosecondsField timestampNanoseconds() {
        return timestampNanoseconds;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * Is always zero
     *
     * @return the PartitionId field
     */
    public PartitionIdField partitionId() {
        return partitionId;
    }

    /**
     * Orderbook symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Human-readable long name of orderbook
     *
     * @return the LongName field
     */
    public LongNameField longName() {
        return longName;
    }

    /**
     * ISIN code identifying security
     *
     * @return the Isin field
     */
    public IsinField isin() {
        return isin;
    }

    /**
     * Is currently always set to N/A
     *
     * @return the AssetName field
     */
    public AssetNameField assetName() {
        return assetName;
    }

    /**
     * Financial product
     *
     * @return the FinancialProduct field
     */
    public FinancialProductField financialProduct() {
        return financialProduct;
    }

    /**
     * Trading currency
     *
     * @return the TradingCurrency field
     */
    public TradingCurrencyField tradingCurrency() {
        return tradingCurrency;
    }

    /**
     * This value defines the number of decimals used in price for this order book.
     *
     * @return the NumberOfDecimalsInPrice field
     */
    public NumberOfDecimalsInPriceField numberOfDecimalsInPrice() {
        return numberOfDecimalsInPrice;
    }

    /**
     * This value defines the number of decimals in Nominal Value.
     *
     * @return the NumberOfDecimalsInNominalValue field
     */
    public NumberOfDecimalsInNominalValueField numberOfDecimalsInNominalValue() {
        return numberOfDecimalsInNominalValue;
    }

    /**
     * Indicates the quantity that represents a round lot for the issue.
     *
     * @return the RoundLotSize field
     */
    public RoundLotSizeField roundLotSize() {
        return roundLotSize;
    }

    /**
     * Nominal value
     *
     * @return the NominalValue field
     */
    public NominalValueField nominalValue() {
        return nominalValue;
    }

    /**
     * Number of legs. Only applicable for combination instruments
     *
     * @return the NumberOfLegs field
     */
    public NumberOfLegsField numberOfLegs() {
        return numberOfLegs;
    }

    /**
     * ID of the Underlying instrument (Underlying Order Book ID)
     *
     * @return the CommodityCode field
     */
    public CommodityCodeField commodityCode() {
        return commodityCode;
    }

    /**
     * Only applicable for derivative instruments
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * Date of expiration. 0 for instruments that do not have an Expiration date
     *
     * @return the ExpirationDate field
     */
    public ExpirationDateField expirationDate() {
        return expirationDate;
    }

    /**
     * This value defines the number of decimals used in Strike Price for this order book.
     *
     * @return the NumberOfDecimalsInStrikePrice field
     */
    public NumberOfDecimalsInStrikePriceField numberOfDecimalsInStrikePrice() {
        return numberOfDecimalsInStrikePrice;
    }

    /**
     * Option type
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * Market ID
     *
     * @return the MarketId field
     */
    public MarketIdField marketId() {
        return marketId;
    }

    /**
     * Exchange code
     *
     * @return the ExchangeId field
     */
    public ExchangeIdField exchangeId() {
        return exchangeId;
    }

    /**
     * Currently not in use
     *
     * @return the NumberOfDecimalsIn field
     */
    public NumberOfDecimalsInField numberOfDecimalsIn() {
        return numberOfDecimalsIn;
    }

    /**
     * Sector Code (Currently set to N/A)
     *
     * @return the SectorCode field
     */
    public SectorCodeField sectorCode() {
        return sectorCode;
    }

    /**
     * The number of shares/equities held by all shareholders (Currently set to 0)
     *
     * @return the NumberOfTradableEquities field
     */
    public NumberOfTradableEquitiesField numberOfTradableEquities() {
        return numberOfTradableEquities;
    }

    /**
     * The number of shares/equities available for trading at the exchange, also called floating shares (Currently set to 0).
     *
     * @return the NumberOfOutstandingEquities field
     */
    public NumberOfOutstandingEquitiesField numberOfOutstandingEquities() {
        return numberOfOutstandingEquities;
    }

    /**
     * This is the last date the asset can be traded.
     *
     * @return the LastTradedDate field
     */
    public LastTradedDateField lastTradedDate() {
        return lastTradedDate;
    }

    /**
     * The number of Underlying Assets one unit of the derivatives contract is based on.
     *
     * @return the ContractMultiplier field
     */
    public ContractMultiplierField contractMultiplier() {
        return contractMultiplier;
    }

    /**
     * Specifies the ratio or multiply factor used to convert from contracts to shares.
     *
     * @return the Multiplier field
     */
    public MultiplierField multiplier() {
        return multiplier;
    }

    /**
     * The number of decimals used for Multiplier or Contract Multiplier.
     *
     * @return the DecimalsInMultiplier field
     */
    public DecimalsInMultiplierField decimalsInMultiplier() {
        return decimalsInMultiplier;
    }

    /**
     * For ASX this will be set to 1
     *
     * @return the MinOrderQuantity field
     */
    public MinOrderQuantityField minOrderQuantity() {
        return minOrderQuantity;
    }

    /**
     * For ASX this is the Max value for the field
     *
     * @return the MaxOrderQuantity field
     */
    public MaxOrderQuantityField maxOrderQuantity() {
        return maxOrderQuantity;
    }

    /**
     * The number of settlement days applicable for trades in this order book
     *
     * @return the NumberOfSettlementDays field
     */
    public NumberOfSettlementDaysField numberOfSettlementDays() {
        return numberOfSettlementDays;
    }

    /**
     * Primary Order Book
     *
     * @return the Primary field
     */
    public PrimaryField primary() {
        return primary;
    }

    /**
     * Test Order Book
     *
     * @return the TestOrderBook field
     */
    public TestOrderBookField testOrderBook() {
        return testOrderBook;
    }

    /**
     * Alias name of orderbook. The Square Bracket Value from the LongName
     *
     * @return the AliasName field
     */
    public AliasNameField aliasName() {
        return aliasName;
    }

    /**
     * The settlement date
     *
     * @return the SettlementDate field
     */
    public SettlementDateField settlementDate() {
        return settlementDate;
    }

    /**
     * Tradable
     *
     * @return the Tradable field
     */
    public TradableField tradable() {
        return tradable;
    }

    /**
     * Indicates if the Item is externally priced
     *
     * @return the ExternallyPriceSourced field
     */
    public ExternallyPriceSourcedField externallyPriceSourced() {
        return externallyPriceSourced;
    }

    /**
     * Defines if a series can be delivered or not (cash settlement)
     *
     * @return the Deliverable field
     */
    public DeliverableField deliverable() {
        return deliverable;
    }

    /**
     * Price unit
     *
     * @return the PriceUnit field
     */
    public PriceUnitField priceUnit() {
        return priceUnit;
    }

    /**
     * Issuer of underlying
     *
     * @return the Issuer field
     */
    public IssuerField issuer() {
        return issuer;
    }

    /**
     * Foreign ownership restriction. Incorporated outside country.
     *
     * @return the ForeignOwnershipRestriction field
     */
    public ForeignOwnershipRestrictionField foreignOwnershipRestriction() {
        return foreignOwnershipRestriction;
    }

    /**
     * Used in conjunction with Last Traded Date. Set to null if no Last Trading time
     *
     * @return the LastTradingTime field
     */
    public LastTradingTimeField lastTradingTime() {
        return lastTradingTime;
    }

    /**
     * The Execution Style
     *
     * @return the OptionStyle field
     */
    public OptionStyleField optionStyle() {
        return optionStyle;
    }

    /**
     * The required minimum trade value for initial trade reports.
     *
     * @return the MinimumValueForInitialTradeReport field
     */
    public MinimumValueForInitialTradeReportField minimumValueForInitialTradeReport() {
        return minimumValueForInitialTradeReport;
    }

    /**
     * Currently it is set to blank. 6 Letter Code in line with the ISO Standard for Classification of Financial Instruments.
     *
     * @return the CfiCode field
     */
    public CfiCodeField cfiCode() {
        return cfiCode;
    }

    /**
     * The Upper-Level series. Only populated for instruments that have an Underlying.
     *
     * @return the UpperLevelSeries field
     */
    public UpperLevelSeriesField upperLevelSeries() {
        return upperLevelSeries;
    }

    /**
     * The Order Book ID of the Upper-Level series. Zero otherwise.
     *
     * @return the UpperSeriesLevelOrderBookId field
     */
    public UpperSeriesLevelOrderBookIdField upperSeriesLevelOrderBookId() {
        return upperSeriesLevelOrderBookId;
    }

    /**
     * The four-letter instrument Type
     *
     * @return the InstrumentType field
     */
    public InstrumentTypeField instrumentType() {
        return instrumentType;
    }

    /**
     * Status of the Instrument
     *
     * @return the Status field
     */
    public StatusField status() {
        return status;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return new int[0];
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
        if (!timestampNanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampNanosecondsField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!partitionId.parse(data, cursor)) {
            return false;
        }
        cursor += PartitionIdField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!longName.parse(data, cursor)) {
            return false;
        }
        cursor += LongNameField.BYTE_LENGTH;
        if (!isin.parse(data, cursor)) {
            return false;
        }
        cursor += IsinField.BYTE_LENGTH;
        if (!assetName.parse(data, cursor)) {
            return false;
        }
        cursor += AssetNameField.BYTE_LENGTH;
        if (!financialProduct.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialProductField.BYTE_LENGTH;
        if (!tradingCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCurrencyField.BYTE_LENGTH;
        if (!numberOfDecimalsInPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfDecimalsInPriceField.BYTE_LENGTH;
        if (!numberOfDecimalsInNominalValue.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfDecimalsInNominalValueField.BYTE_LENGTH;
        if (!roundLotSize.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotSizeField.BYTE_LENGTH;
        if (!nominalValue.parse(data, cursor)) {
            return false;
        }
        cursor += NominalValueField.BYTE_LENGTH;
        if (!numberOfLegs.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLegsField.BYTE_LENGTH;
        if (!commodityCode.parse(data, cursor)) {
            return false;
        }
        cursor += CommodityCodeField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!expirationDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDateField.BYTE_LENGTH;
        if (!numberOfDecimalsInStrikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfDecimalsInStrikePriceField.BYTE_LENGTH;
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!marketId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketIdField.BYTE_LENGTH;
        if (!exchangeId.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeIdField.BYTE_LENGTH;
        if (!numberOfDecimalsIn.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfDecimalsInField.BYTE_LENGTH;
        if (!sectorCode.parse(data, cursor)) {
            return false;
        }
        cursor += SectorCodeField.BYTE_LENGTH;
        if (!numberOfTradableEquities.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTradableEquitiesField.BYTE_LENGTH;
        if (!numberOfOutstandingEquities.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfOutstandingEquitiesField.BYTE_LENGTH;
        if (!lastTradedDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradedDateField.BYTE_LENGTH;
        if (!contractMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += ContractMultiplierField.BYTE_LENGTH;
        if (!multiplier.parse(data, cursor)) {
            return false;
        }
        cursor += MultiplierField.BYTE_LENGTH;
        if (!decimalsInMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalsInMultiplierField.BYTE_LENGTH;
        if (!minOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MinOrderQuantityField.BYTE_LENGTH;
        if (!maxOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MaxOrderQuantityField.BYTE_LENGTH;
        if (!numberOfSettlementDays.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfSettlementDaysField.BYTE_LENGTH;
        if (!primary.parse(data, cursor)) {
            return false;
        }
        cursor += PrimaryField.BYTE_LENGTH;
        if (!testOrderBook.parse(data, cursor)) {
            return false;
        }
        cursor += TestOrderBookField.BYTE_LENGTH;
        if (!aliasName.parse(data, cursor)) {
            return false;
        }
        cursor += AliasNameField.BYTE_LENGTH;
        if (!settlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDateField.BYTE_LENGTH;
        if (!tradable.parse(data, cursor)) {
            return false;
        }
        cursor += TradableField.BYTE_LENGTH;
        if (!externallyPriceSourced.parse(data, cursor)) {
            return false;
        }
        cursor += ExternallyPriceSourcedField.BYTE_LENGTH;
        if (!deliverable.parse(data, cursor)) {
            return false;
        }
        cursor += DeliverableField.BYTE_LENGTH;
        if (!priceUnit.parse(data, cursor)) {
            return false;
        }
        cursor += PriceUnitField.BYTE_LENGTH;
        if (!issuer.parse(data, cursor)) {
            return false;
        }
        cursor += IssuerField.BYTE_LENGTH;
        if (!foreignOwnershipRestriction.parse(data, cursor)) {
            return false;
        }
        cursor += ForeignOwnershipRestrictionField.BYTE_LENGTH;
        if (!lastTradingTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradingTimeField.BYTE_LENGTH;
        if (!optionStyle.parse(data, cursor)) {
            return false;
        }
        cursor += OptionStyleField.BYTE_LENGTH;
        if (!minimumValueForInitialTradeReport.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumValueForInitialTradeReportField.BYTE_LENGTH;
        if (!cfiCode.parse(data, cursor)) {
            return false;
        }
        cursor += CfiCodeField.BYTE_LENGTH;
        if (!upperLevelSeries.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLevelSeriesField.BYTE_LENGTH;
        if (!upperSeriesLevelOrderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += UpperSeriesLevelOrderBookIdField.BYTE_LENGTH;
        if (!instrumentType.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTypeField.BYTE_LENGTH;
        return status.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampNanoseconds.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = partitionId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = longName.encode(data, cursor);
        cursor = isin.encode(data, cursor);
        cursor = assetName.encode(data, cursor);
        cursor = financialProduct.encode(data, cursor);
        cursor = tradingCurrency.encode(data, cursor);
        cursor = numberOfDecimalsInPrice.encode(data, cursor);
        cursor = numberOfDecimalsInNominalValue.encode(data, cursor);
        cursor = roundLotSize.encode(data, cursor);
        cursor = nominalValue.encode(data, cursor);
        cursor = numberOfLegs.encode(data, cursor);
        cursor = commodityCode.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = expirationDate.encode(data, cursor);
        cursor = numberOfDecimalsInStrikePrice.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = marketId.encode(data, cursor);
        cursor = exchangeId.encode(data, cursor);
        cursor = numberOfDecimalsIn.encode(data, cursor);
        cursor = sectorCode.encode(data, cursor);
        cursor = numberOfTradableEquities.encode(data, cursor);
        cursor = numberOfOutstandingEquities.encode(data, cursor);
        cursor = lastTradedDate.encode(data, cursor);
        cursor = contractMultiplier.encode(data, cursor);
        cursor = multiplier.encode(data, cursor);
        cursor = decimalsInMultiplier.encode(data, cursor);
        cursor = minOrderQuantity.encode(data, cursor);
        cursor = maxOrderQuantity.encode(data, cursor);
        cursor = numberOfSettlementDays.encode(data, cursor);
        cursor = primary.encode(data, cursor);
        cursor = testOrderBook.encode(data, cursor);
        cursor = aliasName.encode(data, cursor);
        cursor = settlementDate.encode(data, cursor);
        cursor = tradable.encode(data, cursor);
        cursor = externallyPriceSourced.encode(data, cursor);
        cursor = deliverable.encode(data, cursor);
        cursor = priceUnit.encode(data, cursor);
        cursor = issuer.encode(data, cursor);
        cursor = foreignOwnershipRestriction.encode(data, cursor);
        cursor = lastTradingTime.encode(data, cursor);
        cursor = optionStyle.encode(data, cursor);
        cursor = minimumValueForInitialTradeReport.encode(data, cursor);
        cursor = cfiCode.encode(data, cursor);
        cursor = upperLevelSeries.encode(data, cursor);
        cursor = upperSeriesLevelOrderBookId.encode(data, cursor);
        cursor = instrumentType.encode(data, cursor);
        cursor = status.encode(data, cursor);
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
            case "TimestampNanoseconds" -> Optional.of(timestampNanoseconds);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "PartitionId" -> Optional.of(partitionId);
            case "Symbol" -> Optional.of(symbol);
            case "LongName" -> Optional.of(longName);
            case "Isin" -> Optional.of(isin);
            case "AssetName" -> Optional.of(assetName);
            case "FinancialProduct" -> Optional.of(financialProduct);
            case "TradingCurrency" -> Optional.of(tradingCurrency);
            case "NumberOfDecimalsInPrice" -> Optional.of(numberOfDecimalsInPrice);
            case "NumberOfDecimalsInNominalValue" -> Optional.of(numberOfDecimalsInNominalValue);
            case "RoundLotSize" -> Optional.of(roundLotSize);
            case "NominalValue" -> Optional.of(nominalValue);
            case "NumberOfLegs" -> Optional.of(numberOfLegs);
            case "CommodityCode" -> Optional.of(commodityCode);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "ExpirationDate" -> Optional.of(expirationDate);
            case "NumberOfDecimalsInStrikePrice" -> Optional.of(numberOfDecimalsInStrikePrice);
            case "OptionType" -> Optional.of(optionType);
            case "MarketId" -> Optional.of(marketId);
            case "ExchangeId" -> Optional.of(exchangeId);
            case "NumberOfDecimalsIn" -> Optional.of(numberOfDecimalsIn);
            case "SectorCode" -> Optional.of(sectorCode);
            case "NumberOfTradableEquities" -> Optional.of(numberOfTradableEquities);
            case "NumberOfOutstandingEquities" -> Optional.of(numberOfOutstandingEquities);
            case "LastTradedDate" -> Optional.of(lastTradedDate);
            case "ContractMultiplier" -> Optional.of(contractMultiplier);
            case "Multiplier" -> Optional.of(multiplier);
            case "DecimalsInMultiplier" -> Optional.of(decimalsInMultiplier);
            case "MinOrderQuantity" -> Optional.of(minOrderQuantity);
            case "MaxOrderQuantity" -> Optional.of(maxOrderQuantity);
            case "NumberOfSettlementDays" -> Optional.of(numberOfSettlementDays);
            case "Primary" -> Optional.of(primary);
            case "TestOrderBook" -> Optional.of(testOrderBook);
            case "AliasName" -> Optional.of(aliasName);
            case "SettlementDate" -> Optional.of(settlementDate);
            case "Tradable" -> Optional.of(tradable);
            case "ExternallyPriceSourced" -> Optional.of(externallyPriceSourced);
            case "Deliverable" -> Optional.of(deliverable);
            case "PriceUnit" -> Optional.of(priceUnit);
            case "Issuer" -> Optional.of(issuer);
            case "ForeignOwnershipRestriction" -> Optional.of(foreignOwnershipRestriction);
            case "LastTradingTime" -> Optional.of(lastTradingTime);
            case "OptionStyle" -> Optional.of(optionStyle);
            case "MinimumValueForInitialTradeReport" -> Optional.of(minimumValueForInitialTradeReport);
            case "CfiCode" -> Optional.of(cfiCode);
            case "UpperLevelSeries" -> Optional.of(upperLevelSeries);
            case "UpperSeriesLevelOrderBookId" -> Optional.of(upperSeriesLevelOrderBookId);
            case "InstrumentType" -> Optional.of(instrumentType);
            case "Status" -> Optional.of(status);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderBookDirectoryMessage message)) {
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
        if (!(other instanceof OrderBookDirectoryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
