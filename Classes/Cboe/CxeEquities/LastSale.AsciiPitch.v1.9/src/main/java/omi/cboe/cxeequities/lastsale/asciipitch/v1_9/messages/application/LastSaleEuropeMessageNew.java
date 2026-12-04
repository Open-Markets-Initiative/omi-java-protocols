package omi.cboe.cxeequities.lastsale.asciipitch.v1_9.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.AgencyCrossTradeField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.AlgorithmicIndicatorField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.BenchmarkIndicatorField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.ContingentFlagField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.DeferralIlliquidInstrumentField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.DeferralOrEnrichmentTypeField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.DeferralSizeSpecificField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.DuplicativeAcrossJurisdictionField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.DuplicativeWithinJurisdictionField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.ExecutedSharesField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.ExecutionVenueField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.GiveUpFlagField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.IntraGroupIndicatorField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.JurisdictionField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.MarketMechanismField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.ModificationIndicatorField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.NegotiationFlagField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.NotionalAmountField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.NotionalCurrencyField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.OffBookAutomatedField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.PortfolioFlagField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.PostTradeDeferralReasonField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.PreTradeTransparencyWaiverField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.PriceCurrencyField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.PriceDiscoveryProcessField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.PriceField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.PriceNotationField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.PublicationDateTimeField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.SpecialDividendField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.SymbolField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.ThirdCountryTradingVenueField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.TradeIdField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.TradingDateTimeField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.TradingModeField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.TransactionCategoryField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.fields.TransactionToBeClearedField;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.types.Field;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.types.Message;
import omi.cboe.cxeequities.lastsale.asciipitch.v1_9.types.PrintOptions;

/**
 * Represents the LastSaleEuropeMessageNew message from the LastSale protocol.
 *
 * <p>Last Sale Europe Messages are sent when an order on a Cboe order book is executed in whole or in part, or when a reported trade is submitted to Cboe</p>
 */
public final class LastSaleEuropeMessageNew implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '7';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 239;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Last Sale Europe Message New";

    /**
     * Date and time the trade occurred
     */
    private final TradingDateTimeField tradingDateTime = new TradingDateTimeField();

    /**
     * ISIN Code that identifies the financial instrument
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Price of the trade. This may be zero if the price is pending, as denoted by the “Price Discovery Process” field
     */
    private final PriceField price = new PriceField();

    /**
     * Price Notation
     */
    private final PriceNotationField priceNotation = new PriceNotationField();

    /**
     * ISO 3-letter Currency code
     */
    private final PriceCurrencyField priceCurrency = new PriceCurrencyField();

    /**
     * Number of shares executed
     */
    private final ExecutedSharesField executedShares = new ExecutedSharesField();

    /**
     * Value of the trade, in the major currency. Price times Executed Shares
     */
    private final NotionalAmountField notionalAmount = new NotionalAmountField();

    /**
     * ISO 3-letter Currency code representing the major currency in which the notional amount is denominated.
     */
    private final NotionalCurrencyField notionalCurrency = new NotionalCurrencyField();

    /**
     * ISO 10383 segment MIC, and SINT for Systematic internalisers, XOFF for OTC trades
     */
    private final ExecutionVenueField executionVenue = new ExecutionVenueField();

    /**
     * When populated, indicates the trade was executed on a venue not deemed equivalent under ESMA Opinion on determining third-country trading venues for the purpose of transparency under Mifid II/Mifir. The column contains the venue MIC, and the execution venue will contain the value ”XOFF”. Not applicable to reports from Cboe’s UK APA.
     */
    private final ThirdCountryTradingVenueField thirdCountryTradingVenue = new ThirdCountryTradingVenueField();

    /**
     * Date and time the trade was published
     */
    private final PublicationDateTimeField publicationDateTime = new PublicationDateTimeField();

    /**
     * Cboe generated day-unique execution/trade identifier
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Code to identify whether the transaction will be cleared. “TRUE” = Transaction to be cleared “FALSE” = Transaction not to be cleared
     */
    private final TransactionToBeClearedField transactionToBeCleared = new TransactionToBeClearedField();

    /**
     * Corresponds to MMT v4.1 Level 1 “LB” = Central Limit Order Book “QB” = Quote Driven Market “DB” = Dark Order Book “OB” = Oﬀ Book (including Voice or Messaging Trading) “PA” = Periodic Auction “RQ” = Request for Quotes “AH” = Any Other, Including Hybrid (original ESMA definition in RTSs 1 and 2) “HS” = Hybrid System (revised ESMA definition, replacing ’Any Other, Including Hybrid’) “AO” = Any Other, Excluding Hybrid (revised ESMA definition, replacing ’Any Other, Including Hybrid’)
     */
    private final MarketMechanismField marketMechanism = new MarketMechanismField();

    /**
     * Corresponds to MMT v4.1 Level 2
     */
    private final TradingModeField tradingMode = new TradingModeField();

    /**
     * Corresponds to MMT v3 Level 3.1
     */
    private final TransactionCategoryField transactionCategory = new TransactionCategoryField();

    /**
     * Corresponds to MMT v3 Level 3.2
     */
    private final NegotiationFlagField negotiationFlag = new NegotiationFlagField();

    /**
     * Corresponds to MMT v3 Level 3.3
     */
    private final AgencyCrossTradeField agencyCrossTrade = new AgencyCrossTradeField();

    /**
     * Corresponds to MMT v3 Level 3.4
     */
    private final ModificationIndicatorField modificationIndicator = new ModificationIndicatorField();

    /**
     * Corresponds to MMT v4.1 Level 3.5
     */
    private final BenchmarkIndicatorField benchmarkIndicator = new BenchmarkIndicatorField();

    /**
     * Corresponds to MMT v3 Level 3.6
     */
    private final SpecialDividendField specialDividend = new SpecialDividendField();

    /**
     * Corresponds to MMT v4.1 Level 3.7
     */
    private final OffBookAutomatedField offBookAutomated = new OffBookAutomatedField();

    /**
     * Corresponds to MMT v3 Level 3.8
     */
    private final PriceDiscoveryProcessField priceDiscoveryProcess = new PriceDiscoveryProcessField();

    /**
     * Corresponds to MMT v3 Level 3.9
     */
    private final AlgorithmicIndicatorField algorithmicIndicator = new AlgorithmicIndicatorField();

    /**
     * Corresponds to MMT v3 Level 3.10
     */
    private final PreTradeTransparencyWaiverField preTradeTransparencyWaiver = new PreTradeTransparencyWaiverField();

    /**
     * Corresponds to MMT v3 Level 3.11
     */
    private final PortfolioFlagField portfolioFlag = new PortfolioFlagField();

    /**
     * Corresponds to MMT v3 Level 3.12
     */
    private final ContingentFlagField contingentFlag = new ContingentFlagField();

    /**
     * Corresponds to MMT v3 Level 3.13
     */
    private final GiveUpFlagField giveUpFlag = new GiveUpFlagField();

    /**
     * Corresponds to MMT v3 Level 4.1
     */
    private final PostTradeDeferralReasonField postTradeDeferralReason = new PostTradeDeferralReasonField();

    /**
     * Corresponds to MMT v4.1 Level 4.2
     */
    private final DeferralOrEnrichmentTypeField deferralOrEnrichmentType = new DeferralOrEnrichmentTypeField();

    /**
     * Corresponds to MMT v4.1 Level 4.3
     */
    private final DeferralIlliquidInstrumentField deferralIlliquidInstrument = new DeferralIlliquidInstrumentField();

    /**
     * Corresponds to MMT v4.1 Level 4.4
     */
    private final DeferralSizeSpecificField deferralSizeSpecific = new DeferralSizeSpecificField();

    /**
     * Corresponds to MMT v4.1 Level 5.1
     */
    private final DuplicativeWithinJurisdictionField duplicativeWithinJurisdiction = new DuplicativeWithinJurisdictionField();

    /**
     * Corresponds to MMT v4.1 Level 5.2
     */
    private final DuplicativeAcrossJurisdictionField duplicativeAcrossJurisdiction = new DuplicativeAcrossJurisdictionField();

    /**
     * Corresponds to MMT v4.1 Level 5.3
     */
    private final IntraGroupIndicatorField intraGroupIndicator = new IntraGroupIndicatorField();

    /**
     * Corresponds to venue where the trade was executed
     */
    private final JurisdictionField jurisdiction = new JurisdictionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(tradingDateTime, symbol, price, priceNotation, priceCurrency, executedShares, notionalAmount, notionalCurrency, executionVenue, thirdCountryTradingVenue, publicationDateTime, tradeId, transactionToBeCleared, marketMechanism, tradingMode, transactionCategory, negotiationFlag, agencyCrossTrade, modificationIndicator, benchmarkIndicator, specialDividend, offBookAutomated, priceDiscoveryProcess, algorithmicIndicator, preTradeTransparencyWaiver, portfolioFlag, contingentFlag, giveUpFlag, postTradeDeferralReason, deferralOrEnrichmentType, deferralIlliquidInstrument, deferralSizeSpecific, duplicativeWithinJurisdiction, duplicativeAcrossJurisdiction, intraGroupIndicator, jurisdiction);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Date and time the trade occurred
     *
     * @return the TradingDateTime field
     */
    public TradingDateTimeField tradingDateTime() {
        return tradingDateTime;
    }

    /**
     * ISIN Code that identifies the financial instrument
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Price of the trade. This may be zero if the price is pending, as denoted by the “Price Discovery Process” field
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Price Notation
     *
     * @return the PriceNotation field
     */
    public PriceNotationField priceNotation() {
        return priceNotation;
    }

    /**
     * ISO 3-letter Currency code
     *
     * @return the PriceCurrency field
     */
    public PriceCurrencyField priceCurrency() {
        return priceCurrency;
    }

    /**
     * Number of shares executed
     *
     * @return the ExecutedShares field
     */
    public ExecutedSharesField executedShares() {
        return executedShares;
    }

    /**
     * Value of the trade, in the major currency. Price times Executed Shares
     *
     * @return the NotionalAmount field
     */
    public NotionalAmountField notionalAmount() {
        return notionalAmount;
    }

    /**
     * ISO 3-letter Currency code representing the major currency in which the notional amount is denominated.
     *
     * @return the NotionalCurrency field
     */
    public NotionalCurrencyField notionalCurrency() {
        return notionalCurrency;
    }

    /**
     * ISO 10383 segment MIC, and SINT for Systematic internalisers, XOFF for OTC trades
     *
     * @return the ExecutionVenue field
     */
    public ExecutionVenueField executionVenue() {
        return executionVenue;
    }

    /**
     * When populated, indicates the trade was executed on a venue not deemed equivalent under ESMA Opinion on determining third-country trading venues for the purpose of transparency under Mifid II/Mifir. The column contains the venue MIC, and the execution venue will contain the value ”XOFF”. Not applicable to reports from Cboe’s UK APA.
     *
     * @return the ThirdCountryTradingVenue field
     */
    public ThirdCountryTradingVenueField thirdCountryTradingVenue() {
        return thirdCountryTradingVenue;
    }

    /**
     * Date and time the trade was published
     *
     * @return the PublicationDateTime field
     */
    public PublicationDateTimeField publicationDateTime() {
        return publicationDateTime;
    }

    /**
     * Cboe generated day-unique execution/trade identifier
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Code to identify whether the transaction will be cleared. “TRUE” = Transaction to be cleared “FALSE” = Transaction not to be cleared
     *
     * @return the TransactionToBeCleared field
     */
    public TransactionToBeClearedField transactionToBeCleared() {
        return transactionToBeCleared;
    }

    /**
     * Corresponds to MMT v4.1 Level 1 “LB” = Central Limit Order Book “QB” = Quote Driven Market “DB” = Dark Order Book “OB” = Oﬀ Book (including Voice or Messaging Trading) “PA” = Periodic Auction “RQ” = Request for Quotes “AH” = Any Other, Including Hybrid (original ESMA definition in RTSs 1 and 2) “HS” = Hybrid System (revised ESMA definition, replacing ’Any Other, Including Hybrid’) “AO” = Any Other, Excluding Hybrid (revised ESMA definition, replacing ’Any Other, Including Hybrid’)
     *
     * @return the MarketMechanism field
     */
    public MarketMechanismField marketMechanism() {
        return marketMechanism;
    }

    /**
     * Corresponds to MMT v4.1 Level 2
     *
     * @return the TradingMode field
     */
    public TradingModeField tradingMode() {
        return tradingMode;
    }

    /**
     * Corresponds to MMT v3 Level 3.1
     *
     * @return the TransactionCategory field
     */
    public TransactionCategoryField transactionCategory() {
        return transactionCategory;
    }

    /**
     * Corresponds to MMT v3 Level 3.2
     *
     * @return the NegotiationFlag field
     */
    public NegotiationFlagField negotiationFlag() {
        return negotiationFlag;
    }

    /**
     * Corresponds to MMT v3 Level 3.3
     *
     * @return the AgencyCrossTrade field
     */
    public AgencyCrossTradeField agencyCrossTrade() {
        return agencyCrossTrade;
    }

    /**
     * Corresponds to MMT v3 Level 3.4
     *
     * @return the ModificationIndicator field
     */
    public ModificationIndicatorField modificationIndicator() {
        return modificationIndicator;
    }

    /**
     * Corresponds to MMT v4.1 Level 3.5
     *
     * @return the BenchmarkIndicator field
     */
    public BenchmarkIndicatorField benchmarkIndicator() {
        return benchmarkIndicator;
    }

    /**
     * Corresponds to MMT v3 Level 3.6
     *
     * @return the SpecialDividend field
     */
    public SpecialDividendField specialDividend() {
        return specialDividend;
    }

    /**
     * Corresponds to MMT v4.1 Level 3.7
     *
     * @return the OffBookAutomated field
     */
    public OffBookAutomatedField offBookAutomated() {
        return offBookAutomated;
    }

    /**
     * Corresponds to MMT v3 Level 3.8
     *
     * @return the PriceDiscoveryProcess field
     */
    public PriceDiscoveryProcessField priceDiscoveryProcess() {
        return priceDiscoveryProcess;
    }

    /**
     * Corresponds to MMT v3 Level 3.9
     *
     * @return the AlgorithmicIndicator field
     */
    public AlgorithmicIndicatorField algorithmicIndicator() {
        return algorithmicIndicator;
    }

    /**
     * Corresponds to MMT v3 Level 3.10
     *
     * @return the PreTradeTransparencyWaiver field
     */
    public PreTradeTransparencyWaiverField preTradeTransparencyWaiver() {
        return preTradeTransparencyWaiver;
    }

    /**
     * Corresponds to MMT v3 Level 3.11
     *
     * @return the PortfolioFlag field
     */
    public PortfolioFlagField portfolioFlag() {
        return portfolioFlag;
    }

    /**
     * Corresponds to MMT v3 Level 3.12
     *
     * @return the ContingentFlag field
     */
    public ContingentFlagField contingentFlag() {
        return contingentFlag;
    }

    /**
     * Corresponds to MMT v3 Level 3.13
     *
     * @return the GiveUpFlag field
     */
    public GiveUpFlagField giveUpFlag() {
        return giveUpFlag;
    }

    /**
     * Corresponds to MMT v3 Level 4.1
     *
     * @return the PostTradeDeferralReason field
     */
    public PostTradeDeferralReasonField postTradeDeferralReason() {
        return postTradeDeferralReason;
    }

    /**
     * Corresponds to MMT v4.1 Level 4.2
     *
     * @return the DeferralOrEnrichmentType field
     */
    public DeferralOrEnrichmentTypeField deferralOrEnrichmentType() {
        return deferralOrEnrichmentType;
    }

    /**
     * Corresponds to MMT v4.1 Level 4.3
     *
     * @return the DeferralIlliquidInstrument field
     */
    public DeferralIlliquidInstrumentField deferralIlliquidInstrument() {
        return deferralIlliquidInstrument;
    }

    /**
     * Corresponds to MMT v4.1 Level 4.4
     *
     * @return the DeferralSizeSpecific field
     */
    public DeferralSizeSpecificField deferralSizeSpecific() {
        return deferralSizeSpecific;
    }

    /**
     * Corresponds to MMT v4.1 Level 5.1
     *
     * @return the DuplicativeWithinJurisdiction field
     */
    public DuplicativeWithinJurisdictionField duplicativeWithinJurisdiction() {
        return duplicativeWithinJurisdiction;
    }

    /**
     * Corresponds to MMT v4.1 Level 5.2
     *
     * @return the DuplicativeAcrossJurisdiction field
     */
    public DuplicativeAcrossJurisdictionField duplicativeAcrossJurisdiction() {
        return duplicativeAcrossJurisdiction;
    }

    /**
     * Corresponds to MMT v4.1 Level 5.3
     *
     * @return the IntraGroupIndicator field
     */
    public IntraGroupIndicatorField intraGroupIndicator() {
        return intraGroupIndicator;
    }

    /**
     * Corresponds to venue where the trade was executed
     *
     * @return the Jurisdiction field
     */
    public JurisdictionField jurisdiction() {
        return jurisdiction;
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
        if (!tradingDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateTimeField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!priceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += PriceNotationField.BYTE_LENGTH;
        if (!priceCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += PriceCurrencyField.BYTE_LENGTH;
        if (!executedShares.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutedSharesField.BYTE_LENGTH;
        if (!notionalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalAmountField.BYTE_LENGTH;
        if (!notionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalCurrencyField.BYTE_LENGTH;
        if (!executionVenue.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionVenueField.BYTE_LENGTH;
        if (!thirdCountryTradingVenue.parse(data, cursor)) {
            return false;
        }
        cursor += ThirdCountryTradingVenueField.BYTE_LENGTH;
        if (!publicationDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += PublicationDateTimeField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!transactionToBeCleared.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionToBeClearedField.BYTE_LENGTH;
        if (!marketMechanism.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMechanismField.BYTE_LENGTH;
        if (!tradingMode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingModeField.BYTE_LENGTH;
        if (!transactionCategory.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionCategoryField.BYTE_LENGTH;
        if (!negotiationFlag.parse(data, cursor)) {
            return false;
        }
        cursor += NegotiationFlagField.BYTE_LENGTH;
        if (!agencyCrossTrade.parse(data, cursor)) {
            return false;
        }
        cursor += AgencyCrossTradeField.BYTE_LENGTH;
        if (!modificationIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ModificationIndicatorField.BYTE_LENGTH;
        if (!benchmarkIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BenchmarkIndicatorField.BYTE_LENGTH;
        if (!specialDividend.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialDividendField.BYTE_LENGTH;
        if (!offBookAutomated.parse(data, cursor)) {
            return false;
        }
        cursor += OffBookAutomatedField.BYTE_LENGTH;
        if (!priceDiscoveryProcess.parse(data, cursor)) {
            return false;
        }
        cursor += PriceDiscoveryProcessField.BYTE_LENGTH;
        if (!algorithmicIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AlgorithmicIndicatorField.BYTE_LENGTH;
        if (!preTradeTransparencyWaiver.parse(data, cursor)) {
            return false;
        }
        cursor += PreTradeTransparencyWaiverField.BYTE_LENGTH;
        if (!portfolioFlag.parse(data, cursor)) {
            return false;
        }
        cursor += PortfolioFlagField.BYTE_LENGTH;
        if (!contingentFlag.parse(data, cursor)) {
            return false;
        }
        cursor += ContingentFlagField.BYTE_LENGTH;
        if (!giveUpFlag.parse(data, cursor)) {
            return false;
        }
        cursor += GiveUpFlagField.BYTE_LENGTH;
        if (!postTradeDeferralReason.parse(data, cursor)) {
            return false;
        }
        cursor += PostTradeDeferralReasonField.BYTE_LENGTH;
        if (!deferralOrEnrichmentType.parse(data, cursor)) {
            return false;
        }
        cursor += DeferralOrEnrichmentTypeField.BYTE_LENGTH;
        if (!deferralIlliquidInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += DeferralIlliquidInstrumentField.BYTE_LENGTH;
        if (!deferralSizeSpecific.parse(data, cursor)) {
            return false;
        }
        cursor += DeferralSizeSpecificField.BYTE_LENGTH;
        if (!duplicativeWithinJurisdiction.parse(data, cursor)) {
            return false;
        }
        cursor += DuplicativeWithinJurisdictionField.BYTE_LENGTH;
        if (!duplicativeAcrossJurisdiction.parse(data, cursor)) {
            return false;
        }
        cursor += DuplicativeAcrossJurisdictionField.BYTE_LENGTH;
        if (!intraGroupIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += IntraGroupIndicatorField.BYTE_LENGTH;
        return jurisdiction.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = tradingDateTime.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = priceNotation.encode(data, cursor);
        cursor = priceCurrency.encode(data, cursor);
        cursor = executedShares.encode(data, cursor);
        cursor = notionalAmount.encode(data, cursor);
        cursor = notionalCurrency.encode(data, cursor);
        cursor = executionVenue.encode(data, cursor);
        cursor = thirdCountryTradingVenue.encode(data, cursor);
        cursor = publicationDateTime.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = transactionToBeCleared.encode(data, cursor);
        cursor = marketMechanism.encode(data, cursor);
        cursor = tradingMode.encode(data, cursor);
        cursor = transactionCategory.encode(data, cursor);
        cursor = negotiationFlag.encode(data, cursor);
        cursor = agencyCrossTrade.encode(data, cursor);
        cursor = modificationIndicator.encode(data, cursor);
        cursor = benchmarkIndicator.encode(data, cursor);
        cursor = specialDividend.encode(data, cursor);
        cursor = offBookAutomated.encode(data, cursor);
        cursor = priceDiscoveryProcess.encode(data, cursor);
        cursor = algorithmicIndicator.encode(data, cursor);
        cursor = preTradeTransparencyWaiver.encode(data, cursor);
        cursor = portfolioFlag.encode(data, cursor);
        cursor = contingentFlag.encode(data, cursor);
        cursor = giveUpFlag.encode(data, cursor);
        cursor = postTradeDeferralReason.encode(data, cursor);
        cursor = deferralOrEnrichmentType.encode(data, cursor);
        cursor = deferralIlliquidInstrument.encode(data, cursor);
        cursor = deferralSizeSpecific.encode(data, cursor);
        cursor = duplicativeWithinJurisdiction.encode(data, cursor);
        cursor = duplicativeAcrossJurisdiction.encode(data, cursor);
        cursor = intraGroupIndicator.encode(data, cursor);
        cursor = jurisdiction.encode(data, cursor);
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
            case "TradingDateTime" -> Optional.of(tradingDateTime);
            case "Symbol" -> Optional.of(symbol);
            case "Price" -> Optional.of(price);
            case "PriceNotation" -> Optional.of(priceNotation);
            case "PriceCurrency" -> Optional.of(priceCurrency);
            case "ExecutedShares" -> Optional.of(executedShares);
            case "NotionalAmount" -> Optional.of(notionalAmount);
            case "NotionalCurrency" -> Optional.of(notionalCurrency);
            case "ExecutionVenue" -> Optional.of(executionVenue);
            case "ThirdCountryTradingVenue" -> Optional.of(thirdCountryTradingVenue);
            case "PublicationDateTime" -> Optional.of(publicationDateTime);
            case "TradeId" -> Optional.of(tradeId);
            case "TransactionToBeCleared" -> Optional.of(transactionToBeCleared);
            case "MarketMechanism" -> Optional.of(marketMechanism);
            case "TradingMode" -> Optional.of(tradingMode);
            case "TransactionCategory" -> Optional.of(transactionCategory);
            case "NegotiationFlag" -> Optional.of(negotiationFlag);
            case "AgencyCrossTrade" -> Optional.of(agencyCrossTrade);
            case "ModificationIndicator" -> Optional.of(modificationIndicator);
            case "BenchmarkIndicator" -> Optional.of(benchmarkIndicator);
            case "SpecialDividend" -> Optional.of(specialDividend);
            case "OffBookAutomated" -> Optional.of(offBookAutomated);
            case "PriceDiscoveryProcess" -> Optional.of(priceDiscoveryProcess);
            case "AlgorithmicIndicator" -> Optional.of(algorithmicIndicator);
            case "PreTradeTransparencyWaiver" -> Optional.of(preTradeTransparencyWaiver);
            case "PortfolioFlag" -> Optional.of(portfolioFlag);
            case "ContingentFlag" -> Optional.of(contingentFlag);
            case "GiveUpFlag" -> Optional.of(giveUpFlag);
            case "PostTradeDeferralReason" -> Optional.of(postTradeDeferralReason);
            case "DeferralOrEnrichmentType" -> Optional.of(deferralOrEnrichmentType);
            case "DeferralIlliquidInstrument" -> Optional.of(deferralIlliquidInstrument);
            case "DeferralSizeSpecific" -> Optional.of(deferralSizeSpecific);
            case "DuplicativeWithinJurisdiction" -> Optional.of(duplicativeWithinJurisdiction);
            case "DuplicativeAcrossJurisdiction" -> Optional.of(duplicativeAcrossJurisdiction);
            case "IntraGroupIndicator" -> Optional.of(intraGroupIndicator);
            case "Jurisdiction" -> Optional.of(jurisdiction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LastSaleEuropeMessageNew message)) {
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
        if (!(other instanceof LastSaleEuropeMessageNew message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
