package omi.cboe.bxeequities.lastsale.asciipitch.v1_5.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.AgencyCrossTradeField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.AlgorithmicIndicatorField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.BenchmarkReferenceIndicatorField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.DuplicativeIndicatorField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.ExecutedSharesField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.ExecutionVenueField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.JurisdictionField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.ModificationIndicatorField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.NegotiationFlagField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.PostTradeDeferralReasonField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.PriceCurrencyField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.PriceDiscoveryProcessField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.PriceField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.PublicationDateTimeField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.SpecialDividendField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.SymbolField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.TradeIdField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.TradingDateTimeField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.fields.TransactionCategoryField;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.types.Field;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.types.Message;
import omi.cboe.bxeequities.lastsale.asciipitch.v1_5.types.PrintOptions;

/**
 * Represents the LastSaleEuropeMessage message from the LastSale protocol.
 *
 * <p>Last Sale Europe Messages are sent when an order on a Cboe order book is executed in whole or in part, or when a reported trade is submitted to Cboe</p>
 */
public final class LastSaleEuropeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'u';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 157;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Last Sale Europe Message";

    /**
     * Date and time the trade occured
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
     * ISO 3-letter Currency code
     */
    private final PriceCurrencyField priceCurrency = new PriceCurrencyField();

    /**
     * Number of shares executed
     */
    private final ExecutedSharesField executedShares = new ExecutedSharesField();

    /**
     * ISO 10383 segment MIC, and SINT for Systematic internalisers, XOFF for OTC trades
     */
    private final ExecutionVenueField executionVenue = new ExecutionVenueField();

    /**
     * Date and time the trade was published
     */
    private final PublicationDateTimeField publicationDateTime = new PublicationDateTimeField();

    /**
     * Cboe generated day-unique execution/trade identifier. Left padded with zeroes.
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Corresponds to MMT v3 Level 3.1 “RPRI” = Trade that has Received Price Improvement “TPAC” = Package Trade “XFPH” = Exchange For Physical Trade
     */
    private final TransactionCategoryField transactionCategory = new TransactionCategoryField();

    /**
     * Corresponds to MMT v3 Level 3.2 “NLIQ” = Negotiated Trade in Liquid Instruments “OILQ” = Negotiated Trade in Illiquid Instruments “PRIC” = Negotiated Trade Subject to Conditions Other Than The Current Market Price “ILQD” = Pre-Trade Transparency Waiver for Illiquid Instrument on an SI “SIZE” = Pre-Trade Transparency Waiver for Above Standard Size on an SI If the Pre-Trade Transparency Waivers of “ILQD” and “SIZE” both apply to the trade, “SIZE” will be published in this field
     */
    private final NegotiationFlagField negotiationFlag = new NegotiationFlagField();

    /**
     * Corresponds to MMT v3 Level 3.3 “ACTX” = Agency Cross Trade
     */
    private final AgencyCrossTradeField agencyCrossTrade = new AgencyCrossTradeField();

    /**
     * Corresponds to MMT v3 Level 3.4 “CANC” = Trade Cancellation “AMND” = Trade Amendment
     */
    private final ModificationIndicatorField modificationIndicator = new ModificationIndicatorField();

    /**
     * Corresponds to MMT v3 Level 3.5 “BENC” = Benchmark Trade “RFPT” = Reference Price Trade
     */
    private final BenchmarkReferenceIndicatorField benchmarkReferenceIndicator = new BenchmarkReferenceIndicatorField();

    /**
     * Corresponds to MMT v3 Level 3.6 “SDIV” = Special Dividend Trade
     */
    private final SpecialDividendField specialDividend = new SpecialDividendField();

    /**
     * Corresponds to MMT v3 Level 3.8 “NPFT” = Non-Price Forming Trade “TNCP” = Trade not Contributing to the Price Discovery Process “PNDG” = Price is Pending
     */
    private final PriceDiscoveryProcessField priceDiscoveryProcess = new PriceDiscoveryProcessField();

    /**
     * Corresponds to MMT v3 Level 3.9 “ALGO” = Algorithmic Trade
     */
    private final AlgorithmicIndicatorField algorithmicIndicator = new AlgorithmicIndicatorField();

    /**
     * Corresponds to MMT v3 Level 4.1 “LRGS” = Deferral for “Large in Scale” “ILQD” = Deferral for “Illiquid Instrument” “SIZE” = Deferral for “Size Specific” If the Post-Trade Deferral Reasons of “ILQD” and “SIZE” or “ILQD” and “LRGS” both apply to the trade, “ILQD” will be published in this field
     */
    private final PostTradeDeferralReasonField postTradeDeferralReason = new PostTradeDeferralReasonField();

    /**
     * Corresponds to MMT v3 Level 5 “DUPL” = Duplicative Trade Report
     */
    private final DuplicativeIndicatorField duplicativeIndicator = new DuplicativeIndicatorField();

    /**
     * Corresponds to venue where the trade was executed “EU” = Trade executed on an EU regulated venue” “UK” = Trade executed on a non-EU regulated venue”
     */
    private final JurisdictionField jurisdiction = new JurisdictionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(tradingDateTime, symbol, price, priceCurrency, executedShares, executionVenue, publicationDateTime, tradeId, transactionCategory, negotiationFlag, agencyCrossTrade, modificationIndicator, benchmarkReferenceIndicator, specialDividend, priceDiscoveryProcess, algorithmicIndicator, postTradeDeferralReason, duplicativeIndicator, jurisdiction);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Date and time the trade occured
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
     * ISO 10383 segment MIC, and SINT for Systematic internalisers, XOFF for OTC trades
     *
     * @return the ExecutionVenue field
     */
    public ExecutionVenueField executionVenue() {
        return executionVenue;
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
     * Cboe generated day-unique execution/trade identifier. Left padded with zeroes.
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Corresponds to MMT v3 Level 3.1 “RPRI” = Trade that has Received Price Improvement “TPAC” = Package Trade “XFPH” = Exchange For Physical Trade
     *
     * @return the TransactionCategory field
     */
    public TransactionCategoryField transactionCategory() {
        return transactionCategory;
    }

    /**
     * Corresponds to MMT v3 Level 3.2 “NLIQ” = Negotiated Trade in Liquid Instruments “OILQ” = Negotiated Trade in Illiquid Instruments “PRIC” = Negotiated Trade Subject to Conditions Other Than The Current Market Price “ILQD” = Pre-Trade Transparency Waiver for Illiquid Instrument on an SI “SIZE” = Pre-Trade Transparency Waiver for Above Standard Size on an SI If the Pre-Trade Transparency Waivers of “ILQD” and “SIZE” both apply to the trade, “SIZE” will be published in this field
     *
     * @return the NegotiationFlag field
     */
    public NegotiationFlagField negotiationFlag() {
        return negotiationFlag;
    }

    /**
     * Corresponds to MMT v3 Level 3.3 “ACTX” = Agency Cross Trade
     *
     * @return the AgencyCrossTrade field
     */
    public AgencyCrossTradeField agencyCrossTrade() {
        return agencyCrossTrade;
    }

    /**
     * Corresponds to MMT v3 Level 3.4 “CANC” = Trade Cancellation “AMND” = Trade Amendment
     *
     * @return the ModificationIndicator field
     */
    public ModificationIndicatorField modificationIndicator() {
        return modificationIndicator;
    }

    /**
     * Corresponds to MMT v3 Level 3.5 “BENC” = Benchmark Trade “RFPT” = Reference Price Trade
     *
     * @return the BenchmarkReferenceIndicator field
     */
    public BenchmarkReferenceIndicatorField benchmarkReferenceIndicator() {
        return benchmarkReferenceIndicator;
    }

    /**
     * Corresponds to MMT v3 Level 3.6 “SDIV” = Special Dividend Trade
     *
     * @return the SpecialDividend field
     */
    public SpecialDividendField specialDividend() {
        return specialDividend;
    }

    /**
     * Corresponds to MMT v3 Level 3.8 “NPFT” = Non-Price Forming Trade “TNCP” = Trade not Contributing to the Price Discovery Process “PNDG” = Price is Pending
     *
     * @return the PriceDiscoveryProcess field
     */
    public PriceDiscoveryProcessField priceDiscoveryProcess() {
        return priceDiscoveryProcess;
    }

    /**
     * Corresponds to MMT v3 Level 3.9 “ALGO” = Algorithmic Trade
     *
     * @return the AlgorithmicIndicator field
     */
    public AlgorithmicIndicatorField algorithmicIndicator() {
        return algorithmicIndicator;
    }

    /**
     * Corresponds to MMT v3 Level 4.1 “LRGS” = Deferral for “Large in Scale” “ILQD” = Deferral for “Illiquid Instrument” “SIZE” = Deferral for “Size Specific” If the Post-Trade Deferral Reasons of “ILQD” and “SIZE” or “ILQD” and “LRGS” both apply to the trade, “ILQD” will be published in this field
     *
     * @return the PostTradeDeferralReason field
     */
    public PostTradeDeferralReasonField postTradeDeferralReason() {
        return postTradeDeferralReason;
    }

    /**
     * Corresponds to MMT v3 Level 5 “DUPL” = Duplicative Trade Report
     *
     * @return the DuplicativeIndicator field
     */
    public DuplicativeIndicatorField duplicativeIndicator() {
        return duplicativeIndicator;
    }

    /**
     * Corresponds to venue where the trade was executed “EU” = Trade executed on an EU regulated venue” “UK” = Trade executed on a non-EU regulated venue”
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
        if (!priceCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += PriceCurrencyField.BYTE_LENGTH;
        if (!executedShares.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutedSharesField.BYTE_LENGTH;
        if (!executionVenue.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionVenueField.BYTE_LENGTH;
        if (!publicationDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += PublicationDateTimeField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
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
        if (!benchmarkReferenceIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BenchmarkReferenceIndicatorField.BYTE_LENGTH;
        if (!specialDividend.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialDividendField.BYTE_LENGTH;
        if (!priceDiscoveryProcess.parse(data, cursor)) {
            return false;
        }
        cursor += PriceDiscoveryProcessField.BYTE_LENGTH;
        if (!algorithmicIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AlgorithmicIndicatorField.BYTE_LENGTH;
        if (!postTradeDeferralReason.parse(data, cursor)) {
            return false;
        }
        cursor += PostTradeDeferralReasonField.BYTE_LENGTH;
        if (!duplicativeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += DuplicativeIndicatorField.BYTE_LENGTH;
        return jurisdiction.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = tradingDateTime.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = priceCurrency.encode(data, cursor);
        cursor = executedShares.encode(data, cursor);
        cursor = executionVenue.encode(data, cursor);
        cursor = publicationDateTime.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = transactionCategory.encode(data, cursor);
        cursor = negotiationFlag.encode(data, cursor);
        cursor = agencyCrossTrade.encode(data, cursor);
        cursor = modificationIndicator.encode(data, cursor);
        cursor = benchmarkReferenceIndicator.encode(data, cursor);
        cursor = specialDividend.encode(data, cursor);
        cursor = priceDiscoveryProcess.encode(data, cursor);
        cursor = algorithmicIndicator.encode(data, cursor);
        cursor = postTradeDeferralReason.encode(data, cursor);
        cursor = duplicativeIndicator.encode(data, cursor);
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
            case "PriceCurrency" -> Optional.of(priceCurrency);
            case "ExecutedShares" -> Optional.of(executedShares);
            case "ExecutionVenue" -> Optional.of(executionVenue);
            case "PublicationDateTime" -> Optional.of(publicationDateTime);
            case "TradeId" -> Optional.of(tradeId);
            case "TransactionCategory" -> Optional.of(transactionCategory);
            case "NegotiationFlag" -> Optional.of(negotiationFlag);
            case "AgencyCrossTrade" -> Optional.of(agencyCrossTrade);
            case "ModificationIndicator" -> Optional.of(modificationIndicator);
            case "BenchmarkReferenceIndicator" -> Optional.of(benchmarkReferenceIndicator);
            case "SpecialDividend" -> Optional.of(specialDividend);
            case "PriceDiscoveryProcess" -> Optional.of(priceDiscoveryProcess);
            case "AlgorithmicIndicator" -> Optional.of(algorithmicIndicator);
            case "PostTradeDeferralReason" -> Optional.of(postTradeDeferralReason);
            case "DuplicativeIndicator" -> Optional.of(duplicativeIndicator);
            case "Jurisdiction" -> Optional.of(jurisdiction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LastSaleEuropeMessage message)) {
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
        if (!(other instanceof LastSaleEuropeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
