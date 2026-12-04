package omi.euronext.optiq.streamproregulatory.sbe.v6_69.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.AggregatedNumberOfOrdersAndQuotesField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.InstrumentIdentificationCodeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.MarketMakerField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.PriceCurrencyField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.PriceField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.PriceNotationField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.PublicationDateAndTimeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.QuantityCurrencyField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.QuantityField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.SideField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.TradingPhaseField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.TradingSystemTypeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.UpdateDateAndTimeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.VenueField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.types.Field;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.types.Message;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.types.PrintOptions;

/**
 * Represents the Rts1PreTradeTransparencyMessage message from the StreamProRegulatory protocol.
 *
 * <p>RTS1PreTradeTransparencyMessage</p>
 */
public final class Rts1PreTradeTransparencyMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 172;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Rts 1 Pre Trade Transparency Message";

    /**
     * updateDateAndTime
     */
    private final UpdateDateAndTimeField updateDateAndTime = new UpdateDateAndTimeField();

    /**
     * instrumentIdentificationCode
     */
    private final InstrumentIdentificationCodeField instrumentIdentificationCode = new InstrumentIdentificationCodeField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * marketMaker
     */
    private final MarketMakerField marketMaker = new MarketMakerField();

    /**
     * price
     */
    private final PriceField price = new PriceField();

    /**
     * priceCurrency
     */
    private final PriceCurrencyField priceCurrency = new PriceCurrencyField();

    /**
     * priceNotation
     */
    private final PriceNotationField priceNotation = new PriceNotationField();

    /**
     * quantity
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * quantityCurrency
     */
    private final QuantityCurrencyField quantityCurrency = new QuantityCurrencyField();

    /**
     * aggregatedNumberOfOrdersAndQuotes
     */
    private final AggregatedNumberOfOrdersAndQuotesField aggregatedNumberOfOrdersAndQuotes = new AggregatedNumberOfOrdersAndQuotesField();

    /**
     * venue
     */
    private final VenueField venue = new VenueField();

    /**
     * tradingSystemType
     */
    private final TradingSystemTypeField tradingSystemType = new TradingSystemTypeField();

    /**
     * tradingPhase
     */
    private final TradingPhaseField tradingPhase = new TradingPhaseField();

    /**
     * publicationDateAndTime
     */
    private final PublicationDateAndTimeField publicationDateAndTime = new PublicationDateAndTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(updateDateAndTime, instrumentIdentificationCode, side, marketMaker, price, priceCurrency, priceNotation, quantity, quantityCurrency, aggregatedNumberOfOrdersAndQuotes, venue, tradingSystemType, tradingPhase, publicationDateAndTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * updateDateAndTime
     *
     * @return the UpdateDateAndTime field
     */
    public UpdateDateAndTimeField updateDateAndTime() {
        return updateDateAndTime;
    }

    /**
     * instrumentIdentificationCode
     *
     * @return the InstrumentIdentificationCode field
     */
    public InstrumentIdentificationCodeField instrumentIdentificationCode() {
        return instrumentIdentificationCode;
    }

    /**
     * side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * marketMaker
     *
     * @return the MarketMaker field
     */
    public MarketMakerField marketMaker() {
        return marketMaker;
    }

    /**
     * price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * priceCurrency
     *
     * @return the PriceCurrency field
     */
    public PriceCurrencyField priceCurrency() {
        return priceCurrency;
    }

    /**
     * priceNotation
     *
     * @return the PriceNotation field
     */
    public PriceNotationField priceNotation() {
        return priceNotation;
    }

    /**
     * quantity
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * quantityCurrency
     *
     * @return the QuantityCurrency field
     */
    public QuantityCurrencyField quantityCurrency() {
        return quantityCurrency;
    }

    /**
     * aggregatedNumberOfOrdersAndQuotes
     *
     * @return the AggregatedNumberOfOrdersAndQuotes field
     */
    public AggregatedNumberOfOrdersAndQuotesField aggregatedNumberOfOrdersAndQuotes() {
        return aggregatedNumberOfOrdersAndQuotes;
    }

    /**
     * venue
     *
     * @return the Venue field
     */
    public VenueField venue() {
        return venue;
    }

    /**
     * tradingSystemType
     *
     * @return the TradingSystemType field
     */
    public TradingSystemTypeField tradingSystemType() {
        return tradingSystemType;
    }

    /**
     * tradingPhase
     *
     * @return the TradingPhase field
     */
    public TradingPhaseField tradingPhase() {
        return tradingPhase;
    }

    /**
     * publicationDateAndTime
     *
     * @return the PublicationDateAndTime field
     */
    public PublicationDateAndTimeField publicationDateAndTime() {
        return publicationDateAndTime;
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
        if (!updateDateAndTime.parse(data, cursor)) {
            return false;
        }
        cursor += UpdateDateAndTimeField.BYTE_LENGTH;
        if (!instrumentIdentificationCode.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdentificationCodeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!marketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!priceCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += PriceCurrencyField.BYTE_LENGTH;
        if (!priceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += PriceNotationField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!quantityCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityCurrencyField.BYTE_LENGTH;
        if (!aggregatedNumberOfOrdersAndQuotes.parse(data, cursor)) {
            return false;
        }
        cursor += AggregatedNumberOfOrdersAndQuotesField.BYTE_LENGTH;
        if (!venue.parse(data, cursor)) {
            return false;
        }
        cursor += VenueField.BYTE_LENGTH;
        if (!tradingSystemType.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSystemTypeField.BYTE_LENGTH;
        if (!tradingPhase.parse(data, cursor)) {
            return false;
        }
        cursor += TradingPhaseField.BYTE_LENGTH;
        return publicationDateAndTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = updateDateAndTime.encode(data, cursor);
        cursor = instrumentIdentificationCode.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = marketMaker.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = priceCurrency.encode(data, cursor);
        cursor = priceNotation.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = quantityCurrency.encode(data, cursor);
        cursor = aggregatedNumberOfOrdersAndQuotes.encode(data, cursor);
        cursor = venue.encode(data, cursor);
        cursor = tradingSystemType.encode(data, cursor);
        cursor = tradingPhase.encode(data, cursor);
        cursor = publicationDateAndTime.encode(data, cursor);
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
            case "UpdateDateAndTime" -> Optional.of(updateDateAndTime);
            case "InstrumentIdentificationCode" -> Optional.of(instrumentIdentificationCode);
            case "Side" -> Optional.of(side);
            case "MarketMaker" -> Optional.of(marketMaker);
            case "Price" -> Optional.of(price);
            case "PriceCurrency" -> Optional.of(priceCurrency);
            case "PriceNotation" -> Optional.of(priceNotation);
            case "Quantity" -> Optional.of(quantity);
            case "QuantityCurrency" -> Optional.of(quantityCurrency);
            case "AggregatedNumberOfOrdersAndQuotes" -> Optional.of(aggregatedNumberOfOrdersAndQuotes);
            case "Venue" -> Optional.of(venue);
            case "TradingSystemType" -> Optional.of(tradingSystemType);
            case "TradingPhase" -> Optional.of(tradingPhase);
            case "PublicationDateAndTime" -> Optional.of(publicationDateAndTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof Rts1PreTradeTransparencyMessage message)) {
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
        if (!(other instanceof Rts1PreTradeTransparencyMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
