package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.CumulativeQuantityField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.HighestPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.InstrumentIdCodeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.InstrumentIdCodeTypeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.LastTradeIndicatorField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.LowestPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.MmtAlgorithmicIndicatorField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.MmtBenchmarkIndicatorField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.MmtContributionToPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.MmtMarketMechanismField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.MmtModificationIndicatorField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.MmtNegotiationIndicatorField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.MmtSpecialDividendIndicatorField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.MmtTradingModeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.NotionalAmountField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.NotionalCurrencyField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.OpeningTradeIndicatorField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.PriceCurrencyField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.PriceNotationField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.PriceScaleCodeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.PublicationDateTimeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.QuantityField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TickDirectionField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TradeIdNumberField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TradeOriginField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TradedPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TradingDateTimeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TransactionIdCodeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TransactionToBeClearedField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.TypeOfTradeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.VariationLastPriceField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.VariationScaleCodeField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.fields.VenueOfExecutionField;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.Field;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.Message;
import omi.gpw.bondspot.pricesandtrades.xdp.v6_8.types.PrintOptions;

/**
 * Represents the TradeFullInformationMessage message from the PricesAndTrades protocol.
 *
 * <p>Trade full information message is sent each time a trade or a cancellation of a trade has occurred</p>
 */
public final class TradeFullInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 272;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Full Information Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 193, 1 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the Trade generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * Unique numeric and increasing Identifier of the trade, set by the trading engine
     */
    private final TradeIdNumberField tradeIdNumber = new TradeIdNumberField();

    /**
     * Identification of the venue where the transaction was executed
     */
    private final VenueOfExecutionField venueOfExecution = new VenueOfExecutionField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * Indication as to whether the price is expressed in monetary value, in percentage or in yield
     */
    private final PriceNotationField priceNotation = new PriceNotationField();

    /**
     * Code to identify whether the transaction will be cleared
     */
    private final TransactionToBeClearedField transactionToBeCleared = new TransactionToBeClearedField();

    /**
     * Cumulative number of securities traded on UTP since the start of the current trading session Note: Value accumulated within the individual segments
     */
    private final CumulativeQuantityField cumulativeQuantity = new CumulativeQuantityField();

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     */
    private final HighestPriceField highestPrice = new HighestPriceField();

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     */
    private final LowestPriceField lowestPrice = new LowestPriceField();

    /**
     * Percentage variation of Last Traded Price to last reference price (signed) (To be calculated with the VariationScaleCode)
     */
    private final VariationLastPriceField variationLastPrice = new VariationLastPriceField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Currency in which the price is expressed as defined by ISO 4217 (applicable if the price is expressed as monetary value)
     */
    private final PriceCurrencyField priceCurrency = new PriceCurrencyField();

    /**
     * Last trade at same price indicator
     */
    private final LastTradeIndicatorField lastTradeIndicator = new LastTradeIndicatorField();

    /**
     * Trade related conditions
     */
    private final TypeOfTradeField typeOfTrade = new TypeOfTradeField();

    /**
     * This field indicates the origin of the trade
     */
    private final TradeOriginField tradeOrigin = new TradeOriginField();

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price
     */
    private final TickDirectionField tickDirection = new TickDirectionField();

    /**
     * If the trade took place during the opening auction or during the core session
     */
    private final OpeningTradeIndicatorField openingTradeIndicator = new OpeningTradeIndicatorField();

    /**
     * To be combined with VariationLastPrice
     */
    private final VariationScaleCodeField variationScaleCode = new VariationScaleCodeField();

    /**
     * Applicable to all prices in the message except for the field "Price"
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * Date and time when the transaction was executed
     */
    private final TradingDateTimeField tradingDateTime = new TradingDateTimeField();

    /**
     * Date and time when the transaction was published by a trading venue
     */
    private final PublicationDateTimeField publicationDateTime = new PublicationDateTimeField();

    /**
     * Code type used to identify the financial instrument Always equal to 'ISIN'
     */
    private final InstrumentIdCodeTypeField instrumentIdCodeType = new InstrumentIdCodeTypeField();

    /**
     * ISIN code used to identify the financial instrument, as defined in ISO 6166
     */
    private final InstrumentIdCodeField instrumentIdCode = new InstrumentIdCodeField();

    /**
     * Traded price of the transaction excluding, where applicable, commission and accrued interest
     */
    private final TradedPriceField tradedPrice = new TradedPriceField();

    /**
     * Number of units of the financial instrument, or the number of derivative contracts in the transaction
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Nominal amount or notional amount
     */
    private final NotionalAmountField notionalAmount = new NotionalAmountField();

    /**
     * Currency in which the notional is denominated as defined by ISO 4217
     */
    private final NotionalCurrencyField notionalCurrency = new NotionalCurrencyField();

    /**
     * Alphanumerical code assigned by trading venue used in any subsequent reference to the specific trade
     */
    private final TransactionIdCodeField transactionIdCode = new TransactionIdCodeField();

    /**
     * Defines the market mechanism following MMT level 1
     */
    private final MmtMarketMechanismField mmtMarketMechanism = new MmtMarketMechanismField();

    /**
     * Defines the trading Mode mechanism following MMT level 2 Possible values: - '1': Undefined Auction (not used) - 'O': Scheduled Opening Auction - 'K': Scheduled Closing Auction - 'I': Scheduled Intraday Auction (not used) - 'U': Unscheduled Auction - '2': Continuous Trading - '3': At Market Close Trading - '4': Out of Main Session Trading (not used) - '5': Trade Reporting (On Exchange) - '6': Trade Reporting (Off Exchange) - '7': Trade Reporting (Systematic Internaliser) (not used)
     */
    private final MmtTradingModeField mmtTradingMode = new MmtTradingModeField();

    /**
     * Defines the algorithmic indicator following MMT level 3.9
     */
    private final MmtAlgorithmicIndicatorField mmtAlgorithmicIndicator = new MmtAlgorithmicIndicatorField();

    /**
     * Defines the modification indicator following MMT level 3.4
     */
    private final MmtModificationIndicatorField mmtModificationIndicator = new MmtModificationIndicatorField();

    /**
     * Defines the negotiation indicator or pre-trade transparency waiver following MMT level 3.2
     */
    private final MmtNegotiationIndicatorField mmtNegotiationIndicator = new MmtNegotiationIndicatorField();

    /**
     * Defines the special dividend indicator following MMT level 3.6
     */
    private final MmtSpecialDividendIndicatorField mmtSpecialDividendIndicator = new MmtSpecialDividendIndicatorField();

    /**
     * Defines the contribution to price or the price discovery process following MMT level 3.8
     */
    private final MmtContributionToPriceField mmtContributionToPrice = new MmtContributionToPriceField();

    /**
     * Defines the benchmark indicator or the reference price indicator following MMT level 3.5
     */
    private final MmtBenchmarkIndicatorField mmtBenchmarkIndicator = new MmtBenchmarkIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, tradeIdNumber, venueOfExecution, sourceSeqNum, priceNotation, transactionToBeCleared, cumulativeQuantity, highestPrice, lowestPrice, variationLastPrice, systemId, sourceTimeMicroSecs, priceCurrency, lastTradeIndicator, typeOfTrade, tradeOrigin, tickDirection, openingTradeIndicator, variationScaleCode, priceScaleCode, tradingDateTime, publicationDateTime, instrumentIdCodeType, instrumentIdCode, tradedPrice, quantity, notionalAmount, notionalCurrency, transactionIdCode, mmtMarketMechanism, mmtTradingMode, mmtAlgorithmicIndicator, mmtModificationIndicator, mmtNegotiationIndicator, mmtSpecialDividendIndicator, mmtContributionToPrice, mmtBenchmarkIndicator);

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
     * This field specifies the Trade generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * Unique numeric and increasing Identifier of the trade, set by the trading engine
     *
     * @return the TradeIdNumber field
     */
    public TradeIdNumberField tradeIdNumber() {
        return tradeIdNumber;
    }

    /**
     * Identification of the venue where the transaction was executed
     *
     * @return the VenueOfExecution field
     */
    public VenueOfExecutionField venueOfExecution() {
        return venueOfExecution;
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
     * Indication as to whether the price is expressed in monetary value, in percentage or in yield
     *
     * @return the PriceNotation field
     */
    public PriceNotationField priceNotation() {
        return priceNotation;
    }

    /**
     * Code to identify whether the transaction will be cleared
     *
     * @return the TransactionToBeCleared field
     */
    public TransactionToBeClearedField transactionToBeCleared() {
        return transactionToBeCleared;
    }

    /**
     * Cumulative number of securities traded on UTP since the start of the current trading session Note: Value accumulated within the individual segments
     *
     * @return the CumulativeQuantity field
     */
    public CumulativeQuantityField cumulativeQuantity() {
        return cumulativeQuantity;
    }

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the HighestPrice field
     */
    public HighestPriceField highestPrice() {
        return highestPrice;
    }

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the LowestPrice field
     */
    public LowestPriceField lowestPrice() {
        return lowestPrice;
    }

    /**
     * Percentage variation of Last Traded Price to last reference price (signed) (To be calculated with the VariationScaleCode)
     *
     * @return the VariationLastPrice field
     */
    public VariationLastPriceField variationLastPrice() {
        return variationLastPrice;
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
     * Currency in which the price is expressed as defined by ISO 4217 (applicable if the price is expressed as monetary value)
     *
     * @return the PriceCurrency field
     */
    public PriceCurrencyField priceCurrency() {
        return priceCurrency;
    }

    /**
     * Last trade at same price indicator
     *
     * @return the LastTradeIndicator field
     */
    public LastTradeIndicatorField lastTradeIndicator() {
        return lastTradeIndicator;
    }

    /**
     * Trade related conditions
     *
     * @return the TypeOfTrade field
     */
    public TypeOfTradeField typeOfTrade() {
        return typeOfTrade;
    }

    /**
     * This field indicates the origin of the trade
     *
     * @return the TradeOrigin field
     */
    public TradeOriginField tradeOrigin() {
        return tradeOrigin;
    }

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price
     *
     * @return the TickDirection field
     */
    public TickDirectionField tickDirection() {
        return tickDirection;
    }

    /**
     * If the trade took place during the opening auction or during the core session
     *
     * @return the OpeningTradeIndicator field
     */
    public OpeningTradeIndicatorField openingTradeIndicator() {
        return openingTradeIndicator;
    }

    /**
     * To be combined with VariationLastPrice
     *
     * @return the VariationScaleCode field
     */
    public VariationScaleCodeField variationScaleCode() {
        return variationScaleCode;
    }

    /**
     * Applicable to all prices in the message except for the field "Price"
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
    }

    /**
     * Date and time when the transaction was executed
     *
     * @return the TradingDateTime field
     */
    public TradingDateTimeField tradingDateTime() {
        return tradingDateTime;
    }

    /**
     * Date and time when the transaction was published by a trading venue
     *
     * @return the PublicationDateTime field
     */
    public PublicationDateTimeField publicationDateTime() {
        return publicationDateTime;
    }

    /**
     * Code type used to identify the financial instrument Always equal to 'ISIN'
     *
     * @return the InstrumentIdCodeType field
     */
    public InstrumentIdCodeTypeField instrumentIdCodeType() {
        return instrumentIdCodeType;
    }

    /**
     * ISIN code used to identify the financial instrument, as defined in ISO 6166
     *
     * @return the InstrumentIdCode field
     */
    public InstrumentIdCodeField instrumentIdCode() {
        return instrumentIdCode;
    }

    /**
     * Traded price of the transaction excluding, where applicable, commission and accrued interest
     *
     * @return the TradedPrice field
     */
    public TradedPriceField tradedPrice() {
        return tradedPrice;
    }

    /**
     * Number of units of the financial instrument, or the number of derivative contracts in the transaction
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Nominal amount or notional amount
     *
     * @return the NotionalAmount field
     */
    public NotionalAmountField notionalAmount() {
        return notionalAmount;
    }

    /**
     * Currency in which the notional is denominated as defined by ISO 4217
     *
     * @return the NotionalCurrency field
     */
    public NotionalCurrencyField notionalCurrency() {
        return notionalCurrency;
    }

    /**
     * Alphanumerical code assigned by trading venue used in any subsequent reference to the specific trade
     *
     * @return the TransactionIdCode field
     */
    public TransactionIdCodeField transactionIdCode() {
        return transactionIdCode;
    }

    /**
     * Defines the market mechanism following MMT level 1
     *
     * @return the MmtMarketMechanism field
     */
    public MmtMarketMechanismField mmtMarketMechanism() {
        return mmtMarketMechanism;
    }

    /**
     * Defines the trading Mode mechanism following MMT level 2 Possible values: - '1': Undefined Auction (not used) - 'O': Scheduled Opening Auction - 'K': Scheduled Closing Auction - 'I': Scheduled Intraday Auction (not used) - 'U': Unscheduled Auction - '2': Continuous Trading - '3': At Market Close Trading - '4': Out of Main Session Trading (not used) - '5': Trade Reporting (On Exchange) - '6': Trade Reporting (Off Exchange) - '7': Trade Reporting (Systematic Internaliser) (not used)
     *
     * @return the MmtTradingMode field
     */
    public MmtTradingModeField mmtTradingMode() {
        return mmtTradingMode;
    }

    /**
     * Defines the algorithmic indicator following MMT level 3.9
     *
     * @return the MmtAlgorithmicIndicator field
     */
    public MmtAlgorithmicIndicatorField mmtAlgorithmicIndicator() {
        return mmtAlgorithmicIndicator;
    }

    /**
     * Defines the modification indicator following MMT level 3.4
     *
     * @return the MmtModificationIndicator field
     */
    public MmtModificationIndicatorField mmtModificationIndicator() {
        return mmtModificationIndicator;
    }

    /**
     * Defines the negotiation indicator or pre-trade transparency waiver following MMT level 3.2
     *
     * @return the MmtNegotiationIndicator field
     */
    public MmtNegotiationIndicatorField mmtNegotiationIndicator() {
        return mmtNegotiationIndicator;
    }

    /**
     * Defines the special dividend indicator following MMT level 3.6
     *
     * @return the MmtSpecialDividendIndicator field
     */
    public MmtSpecialDividendIndicatorField mmtSpecialDividendIndicator() {
        return mmtSpecialDividendIndicator;
    }

    /**
     * Defines the contribution to price or the price discovery process following MMT level 3.8
     *
     * @return the MmtContributionToPrice field
     */
    public MmtContributionToPriceField mmtContributionToPrice() {
        return mmtContributionToPrice;
    }

    /**
     * Defines the benchmark indicator or the reference price indicator following MMT level 3.5
     *
     * @return the MmtBenchmarkIndicator field
     */
    public MmtBenchmarkIndicatorField mmtBenchmarkIndicator() {
        return mmtBenchmarkIndicator;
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
        if (!tradeIdNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdNumberField.BYTE_LENGTH;
        if (!venueOfExecution.parse(data, cursor)) {
            return false;
        }
        cursor += VenueOfExecutionField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!priceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += PriceNotationField.BYTE_LENGTH;
        if (!transactionToBeCleared.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionToBeClearedField.BYTE_LENGTH;
        if (!cumulativeQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += CumulativeQuantityField.BYTE_LENGTH;
        if (!highestPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighestPriceField.BYTE_LENGTH;
        if (!lowestPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowestPriceField.BYTE_LENGTH;
        if (!variationLastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += VariationLastPriceField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!priceCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += PriceCurrencyField.BYTE_LENGTH;
        if (!lastTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradeIndicatorField.BYTE_LENGTH;
        if (!typeOfTrade.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfTradeField.BYTE_LENGTH;
        if (!tradeOrigin.parse(data, cursor)) {
            return false;
        }
        cursor += TradeOriginField.BYTE_LENGTH;
        if (!tickDirection.parse(data, cursor)) {
            return false;
        }
        cursor += TickDirectionField.BYTE_LENGTH;
        if (!openingTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningTradeIndicatorField.BYTE_LENGTH;
        if (!variationScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += VariationScaleCodeField.BYTE_LENGTH;
        if (!priceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleCodeField.BYTE_LENGTH;
        if (!tradingDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateTimeField.BYTE_LENGTH;
        if (!publicationDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += PublicationDateTimeField.BYTE_LENGTH;
        if (!instrumentIdCodeType.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdCodeTypeField.BYTE_LENGTH;
        if (!instrumentIdCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdCodeField.BYTE_LENGTH;
        if (!tradedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradedPriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!notionalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalAmountField.BYTE_LENGTH;
        if (!notionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalCurrencyField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!transactionIdCode.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionIdCodeField.BYTE_LENGTH;
        if (!mmtMarketMechanism.parse(data, cursor)) {
            return false;
        }
        cursor += MmtMarketMechanismField.BYTE_LENGTH;
        if (!mmtTradingMode.parse(data, cursor)) {
            return false;
        }
        cursor += MmtTradingModeField.BYTE_LENGTH;
        if (!mmtAlgorithmicIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtAlgorithmicIndicatorField.BYTE_LENGTH;
        if (!mmtModificationIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtModificationIndicatorField.BYTE_LENGTH;
        if (!mmtNegotiationIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtNegotiationIndicatorField.BYTE_LENGTH;
        if (!mmtSpecialDividendIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MmtSpecialDividendIndicatorField.BYTE_LENGTH;
        if (!mmtContributionToPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MmtContributionToPriceField.BYTE_LENGTH;
        return mmtBenchmarkIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = tradeIdNumber.encode(data, cursor);
        cursor = venueOfExecution.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = priceNotation.encode(data, cursor);
        cursor = transactionToBeCleared.encode(data, cursor);
        cursor = cumulativeQuantity.encode(data, cursor);
        cursor = highestPrice.encode(data, cursor);
        cursor = lowestPrice.encode(data, cursor);
        cursor = variationLastPrice.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = priceCurrency.encode(data, cursor);
        cursor = lastTradeIndicator.encode(data, cursor);
        cursor = typeOfTrade.encode(data, cursor);
        cursor = tradeOrigin.encode(data, cursor);
        cursor = tickDirection.encode(data, cursor);
        cursor = openingTradeIndicator.encode(data, cursor);
        cursor = variationScaleCode.encode(data, cursor);
        cursor = priceScaleCode.encode(data, cursor);
        cursor = tradingDateTime.encode(data, cursor);
        cursor = publicationDateTime.encode(data, cursor);
        cursor = instrumentIdCodeType.encode(data, cursor);
        cursor = instrumentIdCode.encode(data, cursor);
        cursor = tradedPrice.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = notionalAmount.encode(data, cursor);
        cursor = notionalCurrency.encode(data, cursor);
        if (buffer != null && buffer.length >= 194) {
            System.arraycopy(buffer, 193, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = transactionIdCode.encode(data, cursor);
        cursor = mmtMarketMechanism.encode(data, cursor);
        cursor = mmtTradingMode.encode(data, cursor);
        cursor = mmtAlgorithmicIndicator.encode(data, cursor);
        cursor = mmtModificationIndicator.encode(data, cursor);
        cursor = mmtNegotiationIndicator.encode(data, cursor);
        cursor = mmtSpecialDividendIndicator.encode(data, cursor);
        cursor = mmtContributionToPrice.encode(data, cursor);
        cursor = mmtBenchmarkIndicator.encode(data, cursor);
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
            case "TradeIdNumber" -> Optional.of(tradeIdNumber);
            case "VenueOfExecution" -> Optional.of(venueOfExecution);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "PriceNotation" -> Optional.of(priceNotation);
            case "TransactionToBeCleared" -> Optional.of(transactionToBeCleared);
            case "CumulativeQuantity" -> Optional.of(cumulativeQuantity);
            case "HighestPrice" -> Optional.of(highestPrice);
            case "LowestPrice" -> Optional.of(lowestPrice);
            case "VariationLastPrice" -> Optional.of(variationLastPrice);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "PriceCurrency" -> Optional.of(priceCurrency);
            case "LastTradeIndicator" -> Optional.of(lastTradeIndicator);
            case "TypeOfTrade" -> Optional.of(typeOfTrade);
            case "TradeOrigin" -> Optional.of(tradeOrigin);
            case "TickDirection" -> Optional.of(tickDirection);
            case "OpeningTradeIndicator" -> Optional.of(openingTradeIndicator);
            case "VariationScaleCode" -> Optional.of(variationScaleCode);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            case "TradingDateTime" -> Optional.of(tradingDateTime);
            case "PublicationDateTime" -> Optional.of(publicationDateTime);
            case "InstrumentIdCodeType" -> Optional.of(instrumentIdCodeType);
            case "InstrumentIdCode" -> Optional.of(instrumentIdCode);
            case "TradedPrice" -> Optional.of(tradedPrice);
            case "Quantity" -> Optional.of(quantity);
            case "NotionalAmount" -> Optional.of(notionalAmount);
            case "NotionalCurrency" -> Optional.of(notionalCurrency);
            case "TransactionIdCode" -> Optional.of(transactionIdCode);
            case "MmtMarketMechanism" -> Optional.of(mmtMarketMechanism);
            case "MmtTradingMode" -> Optional.of(mmtTradingMode);
            case "MmtAlgorithmicIndicator" -> Optional.of(mmtAlgorithmicIndicator);
            case "MmtModificationIndicator" -> Optional.of(mmtModificationIndicator);
            case "MmtNegotiationIndicator" -> Optional.of(mmtNegotiationIndicator);
            case "MmtSpecialDividendIndicator" -> Optional.of(mmtSpecialDividendIndicator);
            case "MmtContributionToPrice" -> Optional.of(mmtContributionToPrice);
            case "MmtBenchmarkIndicator" -> Optional.of(mmtBenchmarkIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeFullInformationMessage message)) {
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
        if (!(other instanceof TradeFullInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
